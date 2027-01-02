/* A 3D viewer for a mod's entity models, with their textures, in plain WebGL (no dependency).
 *
 * <div class="model-viewer" data-models="models/" data-ids="south-bird cloud-fox ..."></div>
 * loads each <id>.json from data-models (made by the wiki tools' modelrender scripts: the model's faces in each
 * pose, and its texture variants) and shows one at a time, with buttons for the model, its variant and its pose.
 * hooks/model_viewers.py completes the element when the site is built: the list of its models (a small picture and a
 * name each: all a reader without JavaScript or without 3D gets, and the buttons of the others), data-player (the player
 * to compare with), data-scales (id: the model's size in the game over its size in its file; only those known show a
 * size in blocks and the player) and data-layers (texture: how the game draws it, see `render` below).
 * Nothing is loaded before the viewer comes near the screen.
 * An id may start with a sub-folder ("forms/kuma-kuma-walk-point"); a model's textures sit beside its file.
 * Drag to turn it (or the arrow keys), pinch, + and - to zoom, or the wheel once clicked (the page scrolls until then);
 * it turns slowly on its own until touched.
 *
 * A pose is either one list of faces (drawn with the chosen variant's texture) or `layers`, each {texture, size,
 * faces}: a partial form is the player's model and the form's own, each with its texture. A layer's texture may be
 * "$variant": the variant chosen (a boat's hull under its sail). A layer may have a `tint` [r, g, b] (0 to 1) that
 * multiplies its texture, as the game's vertex colour does (an Oni's horns, from the root's colour to the tip's).
 * A layer's `render` is "translucent" (its see-through texels are blended, the faces sorted from far to near) or "glow"
 * (its light is added to what is behind it); without it, a texel is drawn or it is not. "bright" is lit by itself.
 * It comes from the layer itself, or from data-layers.
 *
 * A model may have `choices`: rows of options, [{label, options: [{label, swatch?}]}], and each pose a `pick`, one
 * option index per row; the viewer then shows one row of buttons per choice in place of the poses' (a horn's shape,
 * its colour). A swatch is a CSS colour, or two for a gradient from the root to the tip; a pose's `swatches` (one
 * per row, null to keep the row's) gives the swatch its own option shows while it is picked with the other rows' picks.
 * A row whose options have a `gradient` [root, tip] (hex colours) picks no pose: it colours the layers that have an
 * `along` (0 at the root, 1 at the tip) as the game does, root + (tip - root) * along; its pick in a pose is null.
 *
 * A layer drawn towards the eye in the game (a phoenix's flames) has `views` in place of `faces`: its faces seen from
 * as many ways round, evenly, from behind the eye's own turn 0; the nearest one is shown.
 * A pose may be `like` another (its number): it wears that one's faces, then its own layers if it has any. Its `smoke`
 * {shape, sheet, m} is the awakening smoke AkumaLib draws, made by model-smoke.js, loaded with the first one shown: the
 * shape's name in assets/models/smoke/shapes.json, the picture beside it, and the pose it is drawn in (4 x 3 by
 * columns, in blocks, y up, the feet at 0). On a page with the Normal / Awakened switch (awakened.js), the viewer shows
 * the pose called "Awakened" with it, and back.
 *
 * A face is [ox, oy, oz, ux, uy, uz, vx, vy, vz, tu, tv, tw, th, nx, ny, nz] in Minecraft model space (y down, head
 * towards -z): corners O, O+U, O+U+V, O+V, texture rectangle (tu, tv, tw, th) in texels. A face that is
 * no parallelogram (a flame) is its four corners instead, [x, y, z, tu, tv] each, lit from above. The shading is the
 * game's own for entities.
 *
 * A list of many models (a page of clothes): data-list="1" hides the row of model buttons and loads each model only
 * when it is shown; any element of the page with data-model="<id>" (a link in a table) shows that model in the
 * viewer that has it, and scrolls to it. An inventory of their icons: <div class="mc-inventory"> of <button class="mc-slot"
 * data-model="<id>" aria-label="<name>"><img ...></button>, the one clicked marked `selected`.
 */
(function () {
  const here = document.currentScript ? document.currentScript.src.replace(/[^/]*$/, '') : '', SMOKE = here + '../models/smoke/';
  let smokes = null;
  // the smoke's own code and shapes, once for the page
  function smoke() {
    return smokes || (smokes = Promise.all([new Promise(function (done, lost) {
      const s = document.createElement('script');
      s.src = here + 'model-smoke.js';
      s.onload = done; s.onerror = lost;
      document.head.append(s);
    }), fetch(SMOKE + 'shapes.json').then(r => r.json())]).then(r => r[1]));
  }
  const awakenedPage = () => document.documentElement.classList.contains('awk-on');

  const VERTEX = `
    attribute vec3 position; attribute vec2 uv; attribute vec3 normal; attribute vec4 part;
    uniform mat4 view; uniform mat4 turn; uniform vec2 scale; uniform float depth; uniform float bright;
    varying vec2 vUv; varying vec4 vPart; varying float vShade;
    void main() {
      vec4 p = view * vec4(position, 1.0);
      // the game's own entity lighting: two lamps from above, front and back, 0.6 of light over 0.4 of ambient
      vec3 w = normalize((turn * vec4(normal, 0.0)).xyz);
      float lit = max(0.0, dot(w, normalize(vec3(0.2, 1.0, 0.7)))) + max(0.0, dot(w, normalize(vec3(-0.2, 1.0, -0.7))));
      vShade = mix(min(1.0, lit * 0.6 + 0.4), 1.0, bright);
      vUv = uv; vPart = part;
      // depth spans the model's own size: a 45-block dragon is not cut as it turns
      gl_Position = vec4(p.x * scale.x, p.y * scale.y, -p.z * depth, 1.0);
    }`;
  const FRAGMENT = `
    #ifdef GL_FRAGMENT_PRECISION_HIGH
    precision highp float;
    #else
    precision mediump float;
    #endif
    uniform sampler2D skin; uniform vec3 tint; uniform float alpha; uniform float blend; varying vec2 vUv; varying vec4 vPart; varying float vShade;
    void main() {
      // a smoothed edge reads a little past its face: kept to the face's own part of the texture
      vec4 c = texture2D(skin, clamp(vUv, vPart.xy, vPart.zw));
      if (c.a < 0.1) discard;
      float a = mix(1.0, c.a * alpha, blend);
      // blend 2: a glow adds its light to what is behind it
      if (blend > 1.5) { gl_FragColor = vec4(c.rgb * tint * c.a * alpha, 0.0); return; }
      gl_FragColor = vec4(c.rgb * tint * vShade * a, a);
    }`;

  function compile(gl, type, source) {
    const s = gl.createShader(type);
    gl.shaderSource(s, source);
    gl.compileShader(s);
    if (!gl.getShaderParameter(s, gl.COMPILE_STATUS)) throw new Error(gl.getShaderInfoLog(s));
    return s;
  }

  // view = pitch * yaw * flip, where flip is the game's scale(-1, -1, 1): y up, the head towards the viewer
  function viewMatrix(yaw, pitch, centre) {
    const cy = Math.cos(yaw), sy = Math.sin(yaw), cp = Math.cos(pitch), sp = Math.sin(pitch);
    const Ry = [[cy, 0, sy], [0, 1, 0], [-sy, 0, cy]];
    const Rx = [[1, 0, 0], [0, cp, -sp], [0, sp, cp]];
    const F = [[-1, 0, 0], [0, -1, 0], [0, 0, 1]];
    const mul = (A, B) => A.map((r, i) => B[0].map((_, j) => r.reduce((s, _, k) => s + A[i][k] * B[k][j], 0)));
    const M = mul(Rx, mul(Ry, F));
    const t = M.map(r => -(r[0] * centre[0] + r[1] * centre[1] + r[2] * centre[2]));
    // column-major 4x4
    return new Float32Array([M[0][0], M[1][0], M[2][0], 0, M[0][1], M[1][1], M[2][1], 0,
      M[0][2], M[1][2], M[2][2], 0, t[0], t[1], t[2], 1]);
  }

  const PX = 16, GROUND = 24;   // model units in a block; an entity's feet

  function buildMesh(faces, tex, scale) {
    const pos = [], uv = [], nor = [], part = [], idx = [], k = scale || 1;
    faces.forEach(function (f) {
      const base = pos.length / 3;
      if (f.length === 20) {
        const us = [3, 8, 13, 18].map(i => f[i] / tex[0]), vs = [4, 9, 14, 19].map(i => f[i] / tex[1]);
        for (let c = 0; c < 4; c++) {
          pos.push(f[c * 5] * k, GROUND + (f[c * 5 + 1] - GROUND) * k, f[c * 5 + 2] * k);
          uv.push(us[c], vs[c]);
          nor.push(0, -1, 0);
          part.push(Math.min(...us), Math.min(...vs), Math.max(...us), Math.max(...vs));
        }
        idx.push(base, base + 1, base + 2, base, base + 2, base + 3);
        return;
      }
      // scaled about the feet, as the game does
      const O = [f[0] * k, GROUND + (f[1] - GROUND) * k, f[2] * k], U = f.slice(3, 6).map(v => v * k), V = f.slice(6, 9).map(v => v * k);
      const [tu, tv, tw, th] = f.slice(9, 13), N = f.slice(13, 16);
      const within = (a, d, size) => { const e = Math.min(0.01, Math.abs(d) / 2); return [(Math.min(a, a + d) + e) / size, (Math.max(a, a + d) - e) / size]; };
      const [u0, u1] = within(tu, tw, tex[0]), [v0, v1] = within(tv, th, tex[1]);
      [[0, 0], [1, 0], [1, 1], [0, 1]].forEach(function ([a, b]) {
        pos.push(O[0] + a * U[0] + b * V[0], O[1] + a * U[1] + b * V[1], O[2] + a * U[2] + b * V[2]);
        uv.push((tu + a * tw) / tex[0], (tv + b * th) / tex[1]);
        nor.push(N[0], N[1], N[2]);
        part.push(u0, v0, u1, v1);
      });
      idx.push(base, base + 1, base + 2, base, base + 2, base + 3);
    });
    let lo = [Infinity, Infinity, Infinity], hi = [-Infinity, -Infinity, -Infinity];
    for (let i = 0; i < pos.length; i += 3) for (let k = 0; k < 3; k++) {
      lo[k] = Math.min(lo[k], pos[i + k]); hi[k] = Math.max(hi[k], pos[i + k]);
    }
    return { pos: new Float32Array(pos), uv: new Float32Array(uv), nor: new Float32Array(nor), part: new Float32Array(part),
      idx: new Uint16Array(idx), lo: lo, hi: hi };
  }

  // the cells of the ground, one block each, as lines
  function gridMesh(lo, hi) {
    const x0 = Math.floor(lo[0] / PX) - 1, x1 = Math.ceil(hi[0] / PX) + 1, z0 = Math.floor(lo[2] / PX) - 1, z1 = Math.ceil(hi[2] / PX) + 1;
    const pos = [];
    for (let x = x0; x <= x1; x++) pos.push(x * PX, GROUND, z0 * PX, x * PX, GROUND, z1 * PX);
    for (let z = z0; z <= z1; z++) pos.push(x0 * PX, GROUND, z * PX, x1 * PX, GROUND, z * PX);
    const n = pos.length / 3;
    return { pos: new Float32Array(pos), uv: new Float32Array(n * 2), part: new Float32Array(n * 4), nor: new Float32Array(pos.length).map((_, i) => i % 3 === 1 ? -1 : 0),
      idx: new Uint16Array([...Array(n).keys()]), lo: lo, hi: hi };
  }

  const ICONS = {
    player: 'M12 2a3 3 0 1 1 0 6 3 3 0 0 1 0-6M8 9h8v7h-2v6h-4v-6H8z',
    more: 'M11 5h2v6h6v2h-6v6h-2v-6H5v-2h6z',
    less: 'M5 11h14v2H5z',
    reset: 'M12 5V1L7 6l5 5V7a5 5 0 1 1-5 5H5a7 7 0 1 0 7-7',
    full: 'M5 5h5v2H7v3H5zm9 0h5v5h-2V7h-3zM5 14h2v3h3v2H5zm12 0h2v5h-5v-2h3z'
  };
  function tool(name, label, onClick) {
    const b = document.createElement('button');
    b.type = 'button';
    b.title = label;
    b.setAttribute('aria-label', label);
    b.innerHTML = '<svg viewBox="0 0 24 24" aria-hidden="true"><path fill="currentColor" d="' + ICONS[name] + '"/></svg>';
    b.addEventListener('click', onClick);
    return b;
  }

  function button(label, onClick) {
    const b = document.createElement('button');
    b.type = 'button';
    b.className = 'md-button';
    b.textContent = label;
    b.addEventListener('click', onClick);
    return b;
  }

  function setup(root) {
    const base = root.dataset.models, ids = root.dataset.ids.split(/\s+/);
    const scales = JSON.parse(root.dataset.scales || '{}'), drawn = JSON.parse(root.dataset.layers || '{}');
    // the still pictures and names the page was built with
    const still = root.querySelector('.model-list'), items = still ? [...still.children] : [];
    const picture = i => items[i] && items[i].querySelector('img'), nameOf = i => items[i] ? items[i].textContent.trim() : '';
    const canvas = document.createElement('canvas');
    const gl = canvas.getContext('webgl', { alpha: true, antialias: true, premultipliedAlpha: true });
    // no 3D here: the pictures stay, and follow the page's switch where a form has its awakened one (thumbs/<id>-awakened.webp)
    if (!gl) {
      items.forEach(function (_, i) {
        const img = picture(i);
        if (img) { img.dataset.normal = img.src; img.addEventListener('error', function () { if (img.src !== img.dataset.normal) img.src = img.dataset.normal; }); }
      });
      root.showAwakened = on => items.forEach(function (_, i) {
        const img = picture(i);
        if (img) img.src = on ? img.dataset.normal.replace(/\.webp$/, '-awakened.webp') : img.dataset.normal;
      });
      if (awakenedPage()) root.showAwakened(true);
      return;
    }
    canvas.tabIndex = 0;
    canvas.setAttribute('role', 'img');
    const bar = document.createElement('div'), variants = document.createElement('div'), poses = document.createElement('div');
    const choices = document.createElement('div');
    bar.className = variants.className = poses.className = 'model-viewer-buttons';
    const stage = document.createElement('div'), tools = document.createElement('div'), size = document.createElement('span');
    stage.className = 'model-stage'; tools.className = 'model-tools'; size.className = 'model-size';
    stage.append(canvas, tools, size);
    if (still) still.remove();
    root.append(stage, bar, variants, poses, choices);
    // the model's still picture until it is loaded
    const poster = i => { stage.style.setProperty('--poster', picture(i) ? 'url("' + picture(i).src + '")' : 'none'); };
    poster(0);
    const prog = gl.createProgram();
    gl.attachShader(prog, compile(gl, gl.VERTEX_SHADER, VERTEX));
    gl.attachShader(prog, compile(gl, gl.FRAGMENT_SHADER, FRAGMENT));
    gl.linkProgram(prog);
    gl.useProgram(prog);
    gl.enable(gl.DEPTH_TEST);
    // As the game draws entities: of two faces in one plane (a flat wing's two sides) the later one covers the other.
    gl.depthFunc(gl.LEQUAL);
    const attr = n => gl.getAttribLocation(prog, n);
    const textures = {}, waited = new Set();   // loaded once each; those on their way
    let player = null, beside = false, seen = false, last = 0;
    const HOLD = 4;   // seconds
    let rest = HOLD;
    const calm = window.matchMedia('(prefers-reduced-motion: reduce)').matches;
    const zoomBy = k => { zoom = Math.min(3, Math.max(0.4, zoom * k)); };
    // three quarters from the front, held a moment before it turns
    const front = function () { yaw = -2.5; pitch = 0.3; zoom = 1; spinning = !calm && !beside; rest = HOLD; if (beside) { yaw = -2.9; pitch = 0.2; } };
    const playerButton = tool('player', 'Next to a player', function () {
      beside = !beside;
      playerButton.setAttribute('aria-pressed', String(beside));
      // seen from the front, one beside the other: neither hides the other
      if (beside) { yaw = -2.9; pitch = 0.2; spinning = false; }
      if (!player) fetch(root.dataset.player).then(r => r.json()).then(function (p) {
        p.url = root.dataset.player.replace(/[^/]*$/, '') + p.texture;
        player = p;
        upload();
      });
      upload();
    });
    playerButton.setAttribute('aria-pressed', 'false');
    tools.append(playerButton, tool('more', 'Zoom in', () => zoomBy(1.25)), tool('less', 'Zoom out', () => zoomBy(0.8)), tool('reset', 'Start view', front));
    if (stage.requestFullscreen) {
      tools.append(tool('full', 'Full screen', function () { document.fullscreenElement ? document.exitFullscreen() : stage.requestFullscreen(); }));
    }
    // drawn only while it is on the screen
    new IntersectionObserver(function (e) {
      const now = e[e.length - 1].isIntersecting;
      if (now && !seen) { last = 0; requestAnimationFrame(draw); }
      seen = now;
    }).observe(canvas);

    let shapes = null, wanted = 0, models = ids.map(() => null), data = null, meshes = [], frame = null, animal = 0, variant = 0, pose = 0, picks = [];
    let yaw = -2.5, pitch = 0.3, zoom = 1, spinning = !calm;

    // a model's button: its still picture over its name
    function thumb(i) {
      const b = document.createElement('button'), name = document.createElement('span');
      b.type = 'button'; b.className = 'model-thumb';
      name.textContent = nameOf(i) || ids[i].replace(/.*\//, '').replace(/-/g, ' ');
      if (picture(i)) b.append(picture(i).cloneNode());
      b.append(name);
      b.addEventListener('click', function () { show(i); });
      return b;
    }

    function highlight(row, i) {
      [...row.children].forEach((b, k) => { b.classList.toggle('md-button--primary', k === i && b.classList.contains('md-button')); b.setAttribute('aria-pressed', String(k === i)); });
    }

    function white() {
      const t = gl.createTexture();
      gl.bindTexture(gl.TEXTURE_2D, t);
      gl.texImage2D(gl.TEXTURE_2D, 0, gl.RGBA, 1, 1, 0, gl.RGBA, gl.UNSIGNED_BYTE, new Uint8Array([255, 255, 255, 255]));
      return t;
    }

    // see-through faces are drawn from the farthest to the nearest, as the game sorts them
    function sortFaces(m, view) {
      const p = m.mesh.pos, n = p.length / 12, z = new Float32Array(n), order = [...Array(n).keys()];
      for (let f = 0; f < n; f++) for (let c = 0; c < 4; c++) {
        const k = f * 12 + c * 3;
        z[f] += view[2] * p[k] + view[6] * p[k + 1] + view[10] * p[k + 2];
      }
      order.sort((a, b) => z[a] - z[b]);
      const idx = new Uint16Array(n * 6);
      order.forEach((f, i) => idx.set([0, 1, 2, 0, 2, 3].map(v => f * 4 + v), i * 6));
      return idx;
    }

    const ready = function () { if (frame && !waited.size) stage.classList.add('ready'); };

    // One texture per image, loaded once; transparent until it arrives.
    function glTexture(url, smooth, soft) {
      if (textures[url]) return textures[url];
      const t = textures[url] = gl.createTexture();
      const params = function () {
        gl.texParameteri(gl.TEXTURE_2D, gl.TEXTURE_MIN_FILTER, soft ? gl.LINEAR : gl.NEAREST);
        gl.texParameteri(gl.TEXTURE_2D, gl.TEXTURE_MAG_FILTER, smooth ? gl.LINEAR : gl.NEAREST);
        gl.texParameteri(gl.TEXTURE_2D, gl.TEXTURE_WRAP_S, gl.CLAMP_TO_EDGE);
        gl.texParameteri(gl.TEXTURE_2D, gl.TEXTURE_WRAP_T, gl.CLAMP_TO_EDGE);
      };
      gl.bindTexture(gl.TEXTURE_2D, t);
      gl.texImage2D(gl.TEXTURE_2D, 0, gl.RGBA, 1, 1, 0, gl.RGBA, gl.UNSIGNED_BYTE, new Uint8Array(4));
      params();
      waited.add(url);
      const img = new Image();
      img.onload = function () {
        gl.bindTexture(gl.TEXTURE_2D, t);
        gl.texImage2D(gl.TEXTURE_2D, 0, gl.RGBA, gl.RGBA, gl.UNSIGNED_BYTE, img);
        params();
        waited.delete(url);
        ready();
      };
      img.onerror = function () { waited.delete(url); };
      img.src = url;
      return t;
    }

    // A pose is drawn in layers, each with its own texture (a partial form: the player, then the form over it).
    // Older files have one layer: the pose's faces, with the chosen variant's texture.
    function layers(p) {
      if (p.like !== undefined) return layers(data.poses[p.like]).concat(p.layers ? layers({ layers: p.layers }) : []);
      if (!p.layers) return [{ texture: data.variants[variant].texture, size: data.texture, faces: p.faces }];
      // a layer whose texture is "$variant" wears the chosen variant's (a boat: the hull chosen, then its sail)
      const g = gradient();
      return p.layers.map(function (l) {
        const out = l.texture === '$variant' ? Object.assign({}, l, { texture: data.variants[variant].texture }) : l;
        return l.along === undefined || !g ? out : Object.assign({}, out, { tint: [0, 1, 2].map(c => (g[0][c] + (g[1][c] - g[0][c]) * l.along) / 255) });
      });
    }

    const isColour = row => row.options.some(o => o.gradient);
    const rgb = hex => [0, 2, 4].map(k => parseInt(hex.replace('#', '').substr(k, 2), 16));

    // the picked colour row's root and tip, as [r, g, b] 0..255, or null
    function gradient() {
      const r = (data.choices || []).findIndex(isColour);
      return r < 0 ? null : data.choices[r].options[picks[r]].gradient.map(rgb);
    }

    function upload() {
      meshes.forEach(m => Object.values(m.buf).forEach(b => gl.deleteBuffer(b)));
      const scale = scales[ids[animal]];
      const built = layers(data.poses[pose]).flatMap(l => l.views ? l.views.map((f, i) => Object.assign({}, l, { faces: f, view: i, of: l.views.length })) : [l]).map(function (l) {
        // how the game draws this texture: "translucent", "translucent 0.7 bright", "glow"
        const how = (l.render || drawn[ids[animal].replace(/[^/]*$/, '') + l.texture] || '').split(' '), alpha = how.find(h => h > 0);
        return { view: l.view, of: l.of, mesh: buildMesh(l.faces, l.size, scale), url: data.folder + l.texture, tint: l.tint || [1, 1, 1],
          render: how[0], alpha: alpha ? Number(alpha) : 1, bright: how.includes('bright') || how[0] === 'glow' ? 1 : 0 };
      });
      const own = [0, 1].map(k => built.map(b => b.mesh[k ? 'hi' : 'lo']).reduce((a, b) => a.map((v, c) => Math[k ? 'max' : 'min'](v, b[c]))));
      // a pose says its height and length, in blocks, when its drawing is not its body's: a mane of black flames, wings held open
      const grounded = Math.abs(own[1][1] - GROUND) < 6, told = data.poses[pose].size, tall = told ? told[0] : ((grounded ? GROUND : own[1][1]) - own[0][1]) / PX;
      const long = told ? told[1] : Math.max(own[1][0] - own[0][0], own[1][2] - own[0][2]) / PX, most = Math.max(tall, long);
      const blocks = v => (v < 10 ? Number(v.toFixed(1)) : Math.round(v)) + (v.toFixed(1) === '1.0' ? ' block ' : ' blocks ');
      playerButton.hidden = !scale || !root.dataset.player;
      const compared = beside && player && !playerButton.hidden;
      size.textContent = !scale ? '' : (long > 2 * tall ? blocks(most) + 'long' : blocks(tall) + 'tall') + (compared ? ' · player: 1.9' : '');
      if (compared) {
        const at = own[0][0] - 20;
        const mesh = buildMesh(player.faces.map(f => [f[0] + at, ...f.slice(1)]), player.size);
        built.push({ mesh: mesh, url: player.url, tint: [1, 1, 1], alpha: 1, bright: 0 });
      }
      const worn = data.poses[pose].smoke;
      if (worn && !shapes) smoke().then(function (s) { shapes = s; if (data) upload(); }, function () {});
      else if (worn) built.push(smokeMesh(worn));
      const lo = [0, 1, 2].map(k => Math.min(...built.map(b => b.mesh.lo[k])));
      const hi = [0, 1, 2].map(k => Math.max(...built.map(b => b.mesh.hi[k])));
      if (compared) {
        const g = gridMesh(lo, hi);
        hi[1] = Math.max(hi[1], GROUND);
        built.push({ mesh: g, url: null, tint: [0.55, 0.55, 0.6], alpha: 0.55, bright: 1, render: 'grid' });
      }
      frame = { centre: lo.map((l, k) => (l + hi[k]) / 2), half: (hi[1] - lo[1]) / 2, round: Math.hypot(hi[0] - lo[0], hi[2] - lo[2]) / 2,
        radius: Math.hypot(hi[0] - lo[0], hi[1] - lo[1], hi[2] - lo[2]) / 2 };
      meshes = built.map(function ({ mesh, url, tint, render, alpha, bright, smoke, view, of }) {
        const buf = { pos: gl.createBuffer(), uv: gl.createBuffer(), nor: gl.createBuffer(), part: gl.createBuffer(), idx: gl.createBuffer() };
        ['pos', 'uv', 'nor', 'part'].forEach(function (k) {
          gl.bindBuffer(gl.ARRAY_BUFFER, buf[k]);
          gl.bufferData(gl.ARRAY_BUFFER, mesh[k], smoke ? gl.DYNAMIC_DRAW : gl.STATIC_DRAW);
        });
        gl.bindBuffer(gl.ELEMENT_ARRAY_BUFFER, buf.idx);
        gl.bufferData(gl.ELEMENT_ARRAY_BUFFER, mesh.idx, gl.STATIC_DRAW);
        return { buf: buf, mesh: mesh, count: mesh.idx.length, texture: url ? glTexture(url, smoke && smoke.smooth, smoke) : white(), tint: tint, render: render, alpha: alpha, bright: bright, smoke: smoke, view: view, of: of };
      });
      ready();
    }

    // the smoke as a mesh that is filled again for each picture; its box is where it may reach
    function smokeMesh(worn) {
      const look = shapes[worn.shape], made = window.modelSmoke(look, worn.m), n = made.quads * 4, box = made.box();
      const idx = new Uint16Array(made.quads * 6);
      for (let f = 0; f < made.quads; f++) idx.set([0, 1, 2, 0, 2, 3].map(v => f * 4 + v), f * 6);
      return { url: SMOKE + worn.sheet + '.webp', tint: [1, 1, 1], alpha: 1, bright: 1, smoke: { made: made, smooth: look.smooth },
        mesh: { pos: new Float32Array(n * 3), uv: new Float32Array(n * 2), nor: new Float32Array(n * 3).fill(-1), part: new Float32Array(n * 4).map((_, i) => i % 4 > 1 ? 1 : 0), idx: idx,
          lo: [-box.hi[0] * PX, GROUND - box.hi[1] * PX, box.lo[2] * PX], hi: [-box.lo[0] * PX, GROUND - box.lo[1] * PX, box.hi[2] * PX] } };
    }

    // turned to the eye, and moved on: the mod counts 20 ticks a second
    function drift(m, view, now) {
      const made = m.smoke.made, n = made.draw(calm ? 60 : now / 50, [-view[2], -view[6], view[10]], 5), p = m.mesh.pos;
      for (let i = 0; i < n * 3; i += 3) {
        p[i] = -PX * made.pos[i]; p[i + 1] = GROUND - PX * made.pos[i + 1]; p[i + 2] = PX * made.pos[i + 2];
      }
      m.mesh.uv.set(made.uv);
      m.count = n / 4 * 6;
      ['pos', 'uv'].forEach(function (k) {
        gl.bindBuffer(gl.ARRAY_BUFFER, m.buf[k]);
        gl.bufferSubData(gl.ARRAY_BUFFER, 0, m.mesh[k]);
      });
    }

    const awakened = () => data.poses.findIndex(p => p.label === 'Awakened');

    // the pose whose pick is `want`, or -1
    function poseOf(want) {
      return data.poses.findIndex(p => p.pick && p.pick.every((o, r) => isColour(data.choices[r]) || o === want[r]));
    }

    // a row per choice; a swatch shows its colour. An option of the first row that no pose has with the other rows'
    // picks takes that option's first pose (a mink kind with fewer colourings); in the other rows such an option is
    // left out (a kind's colourings only)
    function choiceRows() {
      choices.replaceChildren(...(data.choices || []).map(function (row, r) {
        const line = document.createElement('div');
        line.className = 'model-viewer-buttons';
        line.setAttribute('role', 'group');
        line.setAttribute('aria-label', row.label);
        row.options.forEach(function (o, i) {
          const want = picks.slice(); want[r] = i;
          let k = poseOf(want);
          if (k < 0 && r === 0 && !isColour(row)) {
            k = data.poses.findIndex(p => p.pick && p.pick[0] === i);
            if (k >= 0) want.splice(0, want.length, ...data.poses[k].pick.map((o, c) => o === null ? picks[c] : o));
          }
          if (k < 0) return;
          const own = data.poses[k].swatches ? data.poses[k].swatches[r] : null;
          const swatch = own || o.swatch || o.gradient;
          const b = button(swatch ? '' : o.label, function () { picks = want; pose = k; choiceRows(); upload(); });
          b.title = o.label;
          b.setAttribute('aria-label', row.label + ': ' + o.label);
          b.setAttribute('aria-pressed', String(picks[r] === i));
          if (swatch) {
            b.classList.add('model-viewer-swatch');
            b.style.background = Array.isArray(swatch) ? 'linear-gradient(to top, ' + swatch.join(', ') + ')' : swatch;
          }
          b.classList.toggle('md-button--primary', picks[r] === i);
          line.append(b);
        });
        return line;
      }));
    }

    function rows() {
      variants.replaceChildren(...(data.variants.length > 1 ? data.variants.map((v, i) =>
        button(v.label, function () { variant = i; highlight(variants, i); upload(); })) : []));
      poses.replaceChildren(...(data.poses.length > 1 && !data.choices ? data.poses.map((p, i) =>
        button(p.label, function () { pose = i; highlight(poses, i); front(); upload(); })) : []));
      highlight(variants, variant);
      highlight(poses, pose);
      choiceRows();
    }

    function show(i) {
      if (!models[i]) {
        // its still picture, alone, until it is there
        frame = null; stage.classList.remove('ready'); poster(i); highlight(bar, i);
        wanted = i;
        load(i).then(function () { if (wanted === i) show(i); });
        return;
      }
      animal = wanted = i; variant = 0;
      data = models[i];
      pose = awakenedPage() ? Math.max(0, awakened()) : 0;
      picks = models[i].poses[0].pick ? models[i].poses[0].pick.map(o => o === null ? 0 : o) : [];
      highlight(bar, i);
      // a list has no model buttons: its name says which piece is shown
      if (root.dataset.list) bar.textContent = data.name;
      canvas.setAttribute('aria-label', data.name + ', 3D model. Arrow keys turn it, plus and minus zoom.');
      rows(); front(); upload();
    }

    function draw(now) {
      if (!seen) return;
      const w = canvas.clientWidth, h = canvas.clientHeight, dpr = window.devicePixelRatio || 1;
      if (canvas.width !== Math.round(w * dpr) || canvas.height !== Math.round(h * dpr)) {
        canvas.width = Math.round(w * dpr); canvas.height = Math.round(h * dpr);
      }
      gl.viewport(0, 0, canvas.width, canvas.height);
      gl.clearColor(0, 0, 0, 0);
      gl.depthMask(true);
      gl.clear(gl.COLOR_BUFFER_BIT | gl.DEPTH_BUFFER_BIT);
      if (frame) {
        // the same pace on every screen
        if (spinning && last && !waited.size) {
          const gone = Math.min(0.1, (now - last) / 1000);
          if (rest > 0) rest -= gone; else yaw += 0.36 * gone;
        }
        last = now;
        // at the start view the whole model stays in the picture, all the way round
        const reach = Math.max((frame.half * Math.cos(0.3) + frame.round * Math.sin(0.3)) * Math.min(1, w / h), frame.round * Math.min(1, h / w));
        const s = 0.92 * zoom / reach, view = viewMatrix(yaw, pitch, frame.centre), u = n => gl.getUniformLocation(prog, n);
        gl.uniformMatrix4fv(u('view'), false, view);
        gl.uniformMatrix4fv(u('turn'), false, viewMatrix(yaw, 0, [0, 0, 0]));
        gl.uniform2f(u('scale'), s * Math.min(1, h / w), s * Math.min(1, w / h));
        gl.uniform1f(u('depth'), 1 / (frame.radius * 1.1));
        const pass = m => m.render === 'translucent' ? 1 : m.render === 'glow' ? 2 : m.render === 'grid' ? 0.5 : 0;
        meshes.forEach(function (m) { if (m.smoke) drift(m, view, now); });
        const round = m => ((Math.round(yaw / (2 * Math.PI) * m.of) % m.of) + m.of) % m.of;
        meshes.filter(m => m.of === undefined || m.view === round(m)).sort((a, b) => pass(a) - pass(b)).forEach(function (m) {
          [['pos', 3, 'position'], ['uv', 2, 'uv'], ['nor', 3, 'normal'], ['part', 4, 'part']].forEach(function ([k, n, name]) {
            gl.bindBuffer(gl.ARRAY_BUFFER, m.buf[k]);
            gl.enableVertexAttribArray(attr(name));
            gl.vertexAttribPointer(attr(name), n, gl.FLOAT, false, 0, 0);
          });
          gl.bindBuffer(gl.ELEMENT_ARRAY_BUFFER, m.buf.idx);
          const mode = pass(m);
          if (mode === 1) gl.bufferData(gl.ELEMENT_ARRAY_BUFFER, sortFaces(m, view), gl.DYNAMIC_DRAW);
          if (mode) { gl.enable(gl.BLEND); gl.blendFunc(gl.ONE, gl.ONE_MINUS_SRC_ALPHA); } else gl.disable(gl.BLEND);
          gl.depthMask(mode < 2);
          gl.bindTexture(gl.TEXTURE_2D, m.texture);
          gl.uniform3fv(u('tint'), m.tint);
          gl.uniform1f(u('alpha'), m.alpha);
          gl.uniform1f(u('bright'), m.bright);
          gl.uniform1f(u('blend'), mode === 2 ? 2 : mode ? 1 : 0);
          gl.drawElements(m.render === 'grid' ? gl.LINES : gl.TRIANGLES, m.count, gl.UNSIGNED_SHORT, 0);
        });
      }
      requestAnimationFrame(draw);
    }

    // turning and zooming, with a mouse, a pen or fingers
    const pointers = new Map();
    // the wheel zooms a viewer the reader has clicked, until the pointer leaves it: the page still scrolls over the others
    let held = false, pinch = 0;
    canvas.addEventListener('pointerleave', function () { held = false; });
    canvas.addEventListener('pointerdown', function (e) {
      spinning = false; held = true;
      canvas.setPointerCapture(e.pointerId);
      pointers.set(e.pointerId, [e.clientX, e.clientY]);
    });
    const KEYS = { ArrowLeft: [-0.2, 0], ArrowRight: [0.2, 0], ArrowUp: [0, -0.15], ArrowDown: [0, 0.15] };
    canvas.addEventListener('keydown', function (e) {
      if (e.ctrlKey || e.altKey || e.metaKey) return;
      if (KEYS[e.key]) turn(...KEYS[e.key]);
      else if (e.key === '+' || e.key === '=') zoomBy(1.15);
      else if (e.key === '-') zoomBy(0.87);
      else if (e.key === 'Home') front();
      else return;
      e.preventDefault();
    });
    function turn(dx, dy) {
      spinning = false;
      yaw += dx;
      pitch = Math.min(1.5, Math.max(-1.5, pitch + dy));
    }
    canvas.addEventListener('pointermove', function (e) {
      if (!pointers.has(e.pointerId)) return;
      const [x, y] = pointers.get(e.pointerId);
      pointers.set(e.pointerId, [e.clientX, e.clientY]);
      if (pointers.size === 2) {
        const [a, b] = [...pointers.values()], d = Math.hypot(a[0] - b[0], a[1] - b[1]);
        if (pinch) zoomBy(d / pinch);
        pinch = d;
        return;
      }
      turn((e.clientX - x) * 0.01, (e.clientY - y) * 0.01);
    });
    const up = function (e) { pointers.delete(e.pointerId); pinch = 0; };
    canvas.addEventListener('pointerup', up);
    canvas.addEventListener('pointercancel', up);
    canvas.addEventListener('wheel', function (e) {
      if (!held && !e.ctrlKey && !document.fullscreenElement) return;
      e.preventDefault();
      spinning = false;
      zoomBy(Math.exp(-e.deltaY * 0.001));
    }, { passive: false });

    // a model is a few kilobytes: loaded when it is shown
    // An id may name a sub-folder ("forms/kuma-kuma-walk-point"): a model's textures sit beside its file.
    function load(i) {
      return fetch(base + ids[i] + '.json').then(r => r.json()).then(function (m) {
        m.folder = base + ids[i].replace(/[^/]*$/, '');
        models[i] = m;
      });
    }
    root.showModel = function (id) {
      const i = ids.indexOf(id);
      if (i >= 0) show(i);
      return i >= 0;
    };
    // the page's switch: only a model that has an awakened pose follows it
    root.showAwakened = function (on) {
      const k = data ? awakened() : -1;
      if (k < 0 || (pose === k) === on) return;
      pose = on ? k : 0;
      highlight(poses, pose);
      front();
      upload();
    };
    if (root.dataset.list) bar.setAttribute('aria-live', 'polite');
    else if (ids.length > 1) bar.append(...ids.map((id, i) => thumb(i)));
    show(0);
  }

  document.addEventListener('inovactio-awakened', function (e) {
    document.querySelectorAll('.model-viewer').forEach(v => v.showAwakened && v.showAwakened(e.detail));
  });

  // a link with data-model="<id>": that model in the viewer of the page that has it
  document.addEventListener('click', function (e) {
    const link = e.target.closest && e.target.closest('[data-model]');
    if (!link) return;
    const viewer = [...document.querySelectorAll('.model-viewer')].find(v => v.dataset.ids.split(/\s+/).includes(link.dataset.model));
    if (!viewer) return;
    start(viewer);
    if (!viewer.showModel) return;
    e.preventDefault();
    // a slot of an inventory of clothes stays marked as the one shown
    link.parentElement.querySelectorAll('[data-model]').forEach(x => x.classList.toggle('selected', x === link));
    viewer.showModel(link.dataset.model);
    viewer.scrollIntoView({ behavior: 'smooth', block: 'nearest' });
  });

  // a viewer is set up when it comes near the screen
  const near = new IntersectionObserver(function (entries) {
    entries.filter(e => e.isIntersecting).forEach(function (e) { near.unobserve(e.target); start(e.target); });
  }, { rootMargin: '300px' });
  function start(root) {
    if (root.dataset.ready) return;
    root.dataset.ready = '1';
    setup(root);
  }
  function init() {
    document.querySelectorAll('.model-viewer').forEach(root => near.observe(root));
  }

  if (typeof document$ !== 'undefined') document$.subscribe(init);
  else document.addEventListener('DOMContentLoaded', init);
})();

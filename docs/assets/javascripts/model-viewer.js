/* A 3D viewer for a mod's entity models, with their textures, in plain WebGL (no dependency).
 *
 * <div class="model-viewer" data-models="models/" data-ids="south-bird cloud-fox ..."></div>
 * loads each <id>.json from data-models (made by the wiki tools' modelrender scripts: the model's faces in each
 * pose, and its texture variants) and shows one at a time, with buttons for the model, its variant and its pose.
 * An id may start with a sub-folder ("forms/kuma-kuma-walk-point"); a model's textures sit beside its file.
 * Drag to turn it, scroll or pinch to zoom; it turns slowly on its own until touched.
 *
 * A pose is either one list of faces (drawn with the chosen variant's texture) or `layers`, each {texture, size,
 * faces}: a partial form is the player's model and the form's own, each with its texture. A layer's texture may be
 * "$variant": the variant chosen (a boat's hull under its sail). A layer may have a `tint` [r, g, b] (0 to 1) that
 * multiplies its texture, as the game's vertex colour does (an Oni's horns, from the root's colour to the tip's).
 *
 * A model may have `choices`: rows of options, [{label, options: [{label, swatch?}]}], and each pose a `pick`, one
 * option index per row; the viewer then shows one row of buttons per choice in place of the poses' (a horn's shape,
 * its colour). A swatch is a CSS colour, or two for a gradient from the root to the tip; a pose's `swatches` (one
 * per row, null to keep the row's) gives the swatch its own option shows while it is picked with the other rows' picks.
 * A row whose options have a `gradient` [root, tip] (hex colours) picks no pose: it colours the layers that have an
 * `along` (0 at the root, 1 at the tip) as the game does, root + (tip - root) * along; its pick in a pose is null.
 *
 * A face is [ox, oy, oz, ux, uy, uz, vx, vy, vz, tu, tv, tw, th, nx, ny, nz] in Minecraft model space (y down, head
 * towards -z): corners O, O+U, O+U+V, O+V, texture rectangle (tu, tv, tw, th) in texels. The shading matches the
 * static pictures on the page: 0.55 + 0.45 * max(0, n.l).
 *
 * A list of many models (a page of clothes): data-list="1" hides the row of model buttons and loads each model only
 * when it is shown; any element of the page with data-model="<id>" (a link in a table) shows that model in the
 * viewer that has it, and scrolls to it. An inventory of their icons: <div class="mc-inventory"> of <button class="mc-slot"
 * data-model="<id>" aria-label="<name>"><img ...></button>, the one clicked marked `selected`.
 */
(function () {
  const VERTEX = `
    attribute vec3 position; attribute vec2 uv; attribute vec3 normal;
    uniform mat4 view; uniform vec2 scale; uniform float depth;
    varying vec2 vUv; varying float vShade;
    void main() {
      vec4 p = view * vec4(position, 1.0);
      vec3 n = normalize((view * vec4(normal, 0.0)).xyz);
      vShade = 0.55 + 0.45 * max(0.0, dot(n, normalize(vec3(0.35, 0.8, 0.5))));
      vUv = uv;
      // depth spans the model's own size: a 45-block dragon is not cut as it turns
      gl_Position = vec4(p.x * scale.x, p.y * scale.y, -p.z * depth, 1.0);
    }`;
  const FRAGMENT = `
    precision mediump float;
    uniform sampler2D skin; uniform vec3 tint; varying vec2 vUv; varying float vShade;
    void main() {
      vec4 c = texture2D(skin, vUv);
      if (c.a < 0.5) discard;
      gl_FragColor = vec4(c.rgb * tint * vShade, 1.0);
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

  function buildMesh(faces, tex) {
    const pos = [], uv = [], nor = [], idx = [];
    faces.forEach(function (f) {
      const O = f.slice(0, 3), U = f.slice(3, 6), V = f.slice(6, 9);
      const [tu, tv, tw, th] = f.slice(9, 13), N = f.slice(13, 16);
      const base = pos.length / 3;
      [[0, 0], [1, 0], [1, 1], [0, 1]].forEach(function ([a, b]) {
        pos.push(O[0] + a * U[0] + b * V[0], O[1] + a * U[1] + b * V[1], O[2] + a * U[2] + b * V[2]);
        uv.push((tu + a * tw) / tex[0], (tv + b * th) / tex[1]);
        nor.push(N[0], N[1], N[2]);
      });
      idx.push(base, base + 1, base + 2, base, base + 2, base + 3);
    });
    let lo = [Infinity, Infinity, Infinity], hi = [-Infinity, -Infinity, -Infinity];
    for (let i = 0; i < pos.length; i += 3) for (let k = 0; k < 3; k++) {
      lo[k] = Math.min(lo[k], pos[i + k]); hi[k] = Math.max(hi[k], pos[i + k]);
    }
    return { pos: new Float32Array(pos), uv: new Float32Array(uv), nor: new Float32Array(nor),
      idx: new Uint16Array(idx), lo: lo, hi: hi };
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
    const canvas = document.createElement('canvas');
    canvas.setAttribute('role', 'img');
    const bar = document.createElement('div'), variants = document.createElement('div'), poses = document.createElement('div');
    const choices = document.createElement('div');
    bar.className = variants.className = poses.className = 'model-viewer-buttons';
    root.append(bar, canvas, variants, poses, choices);
    const gl = canvas.getContext('webgl', { alpha: true, antialias: true, premultipliedAlpha: false });
    if (!gl) {
      root.textContent = 'This browser cannot show the 3D view (WebGL is off).';
      return;
    }
    const prog = gl.createProgram();
    gl.attachShader(prog, compile(gl, gl.VERTEX_SHADER, VERTEX));
    gl.attachShader(prog, compile(gl, gl.FRAGMENT_SHADER, FRAGMENT));
    gl.linkProgram(prog);
    gl.useProgram(prog);
    gl.enable(gl.DEPTH_TEST);
    // As the game draws entities: of two faces in one plane (a flat wing's two sides) the later one covers the other.
    gl.depthFunc(gl.LEQUAL);
    const attr = n => gl.getAttribLocation(prog, n);
    const textures = {};

    let models = [], data = null, meshes = [], frame = null, animal = 0, variant = 0, pose = 0, picks = [];
    let yaw = -2.5, pitch = 0.45, zoom = 1.4, spinning = true;

    function highlight(row, i) {
      [...row.children].forEach((b, k) => b.classList.toggle('md-button--primary', k === i));
    }

    // One texture per image, loaded once; transparent until it arrives.
    function glTexture(url) {
      if (textures[url]) return textures[url];
      const t = textures[url] = gl.createTexture();
      const params = function () {
        gl.texParameteri(gl.TEXTURE_2D, gl.TEXTURE_MIN_FILTER, gl.NEAREST);
        gl.texParameteri(gl.TEXTURE_2D, gl.TEXTURE_MAG_FILTER, gl.NEAREST);
        gl.texParameteri(gl.TEXTURE_2D, gl.TEXTURE_WRAP_S, gl.CLAMP_TO_EDGE);
        gl.texParameteri(gl.TEXTURE_2D, gl.TEXTURE_WRAP_T, gl.CLAMP_TO_EDGE);
      };
      gl.bindTexture(gl.TEXTURE_2D, t);
      gl.texImage2D(gl.TEXTURE_2D, 0, gl.RGBA, 1, 1, 0, gl.RGBA, gl.UNSIGNED_BYTE, new Uint8Array(4));
      params();
      const img = new Image();
      img.onload = function () {
        gl.bindTexture(gl.TEXTURE_2D, t);
        gl.texImage2D(gl.TEXTURE_2D, 0, gl.RGBA, gl.RGBA, gl.UNSIGNED_BYTE, img);
        params();
      };
      img.src = url;
      return t;
    }

    // A pose is drawn in layers, each with its own texture (a partial form: the player, then the form over it).
    // Older files have one layer: the pose's faces, with the chosen variant's texture.
    function layers() {
      const p = data.poses[pose];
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
      const built = layers().map(l => ({ mesh: buildMesh(l.faces, l.size), url: data.folder + l.texture, tint: l.tint || [1, 1, 1] }));
      const lo = [0, 1, 2].map(k => Math.min(...built.map(b => b.mesh.lo[k])));
      const hi = [0, 1, 2].map(k => Math.max(...built.map(b => b.mesh.hi[k])));
      frame = { centre: lo.map((l, k) => (l + hi[k]) / 2),
        radius: Math.hypot(hi[0] - lo[0], hi[1] - lo[1], hi[2] - lo[2]) / 2 };
      meshes = built.map(function ({ mesh, url, tint }) {
        const buf = { pos: gl.createBuffer(), uv: gl.createBuffer(), nor: gl.createBuffer(), idx: gl.createBuffer() };
        ['pos', 'uv', 'nor'].forEach(function (k) {
          gl.bindBuffer(gl.ARRAY_BUFFER, buf[k]);
          gl.bufferData(gl.ARRAY_BUFFER, mesh[k], gl.STATIC_DRAW);
        });
        gl.bindBuffer(gl.ELEMENT_ARRAY_BUFFER, buf.idx);
        gl.bufferData(gl.ELEMENT_ARRAY_BUFFER, mesh.idx, gl.STATIC_DRAW);
        return { buf: buf, count: mesh.idx.length, texture: glTexture(url), tint: tint };
      });
    }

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
        button(p.label, function () { pose = i; highlight(poses, i); upload(); })) : []));
      highlight(variants, variant);
      highlight(poses, pose);
      choiceRows();
    }

    function show(i) {
      if (!models[i]) {
        load(i).then(function () { show(i); });
        return;
      }
      animal = i; variant = 0; pose = 0;
      picks = models[i].poses[0].pick ? models[i].poses[0].pick.map(o => o === null ? 0 : o) : [];
      highlight(bar, i);
      data = models[i];
      // a list has no model buttons: its name says which piece is shown
      if (root.dataset.list) bar.textContent = data.name;
      canvas.setAttribute('aria-label', data.name + ', a 3D model you can turn');
      rows(); upload();
    }

    function draw() {
      const w = canvas.clientWidth, h = canvas.clientHeight, dpr = window.devicePixelRatio || 1;
      if (canvas.width !== Math.round(w * dpr) || canvas.height !== Math.round(h * dpr)) {
        canvas.width = Math.round(w * dpr); canvas.height = Math.round(h * dpr);
      }
      gl.viewport(0, 0, canvas.width, canvas.height);
      gl.clearColor(0, 0, 0, 0);
      gl.clear(gl.COLOR_BUFFER_BIT | gl.DEPTH_BUFFER_BIT);
      if (frame) {
        if (spinning) yaw += 0.006;
        const s = zoom / (frame.radius * 1.05);
        gl.uniformMatrix4fv(gl.getUniformLocation(prog, 'view'), false, viewMatrix(yaw, pitch, frame.centre));
        gl.uniform2f(gl.getUniformLocation(prog, 'scale'), s * Math.min(1, h / w), s * Math.min(1, w / h));
        gl.uniform1f(gl.getUniformLocation(prog, 'depth'), 1 / (frame.radius * 1.1));
        meshes.forEach(function (m) {
          [['pos', 3, 'position'], ['uv', 2, 'uv'], ['nor', 3, 'normal']].forEach(function ([k, n, name]) {
            gl.bindBuffer(gl.ARRAY_BUFFER, m.buf[k]);
            gl.enableVertexAttribArray(attr(name));
            gl.vertexAttribPointer(attr(name), n, gl.FLOAT, false, 0, 0);
          });
          gl.bindBuffer(gl.ELEMENT_ARRAY_BUFFER, m.buf.idx);
          gl.bindTexture(gl.TEXTURE_2D, m.texture);
          gl.uniform3fv(gl.getUniformLocation(prog, 'tint'), m.tint);
          gl.drawElements(gl.TRIANGLES, m.count, gl.UNSIGNED_SHORT, 0);
        });
      }
      requestAnimationFrame(draw);
    }

    // turning and zooming, with a mouse, a pen or fingers
    const pointers = new Map();
    let pinch = 0;
    canvas.addEventListener('pointerdown', function (e) {
      spinning = false;
      canvas.setPointerCapture(e.pointerId);
      pointers.set(e.pointerId, [e.clientX, e.clientY]);
    });
    canvas.addEventListener('pointermove', function (e) {
      if (!pointers.has(e.pointerId)) return;
      const [x, y] = pointers.get(e.pointerId);
      pointers.set(e.pointerId, [e.clientX, e.clientY]);
      if (pointers.size === 2) {
        const [a, b] = [...pointers.values()], d = Math.hypot(a[0] - b[0], a[1] - b[1]);
        if (pinch) zoom = Math.min(3, Math.max(0.4, zoom * d / pinch));
        pinch = d;
        return;
      }
      yaw += (e.clientX - x) * 0.01;
      pitch = Math.min(1.5, Math.max(-1.5, pitch + (e.clientY - y) * 0.01));
    });
    const up = function (e) { pointers.delete(e.pointerId); pinch = 0; };
    canvas.addEventListener('pointerup', up);
    canvas.addEventListener('pointercancel', up);
    canvas.addEventListener('wheel', function (e) {
      e.preventDefault();
      spinning = false;
      zoom = Math.min(3, Math.max(0.4, zoom * Math.exp(-e.deltaY * 0.001)));
    }, { passive: false });

    // the models are small (a few kilobytes each): load them all, then name the buttons after them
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
    if (root.dataset.list) {
      models = ids.map(() => null);
      show(0);
      requestAnimationFrame(draw);
      return;
    }
    Promise.all(ids.map((id, i) => load(i))).then(function () {
      models.forEach(function (m, i) { bar.append(button(m.name, function () { show(i); })); });
      show(0);
      requestAnimationFrame(draw);
    });
  }

  // a link with data-model="<id>": that model in the viewer of the page that has it
  document.addEventListener('click', function (e) {
    const link = e.target.closest && e.target.closest('[data-model]');
    if (!link) return;
    const viewer = [...document.querySelectorAll('.model-viewer')].find(v => v.showModel && v.dataset.ids.split(/\s+/).includes(link.dataset.model));
    if (!viewer) return;
    e.preventDefault();
    // a slot of an inventory of clothes stays marked as the one shown
    link.parentElement.querySelectorAll('[data-model]').forEach(x => x.classList.toggle('selected', x === link));
    viewer.showModel(link.dataset.model);
    viewer.scrollIntoView({ behavior: 'smooth', block: 'nearest' });
  });

  function init() {
    document.querySelectorAll('.model-viewer').forEach(function (root) {
      if (root.dataset.ready) return;
      root.dataset.ready = '1';
      setup(root);
    });
  }

  if (typeof document$ !== 'undefined') document$.subscribe(init);
  else document.addEventListener('DOMContentLoaded', init);
})();

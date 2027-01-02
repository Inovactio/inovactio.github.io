/* The awakening smoke of AkumaLib's Zoan forms, for model-viewer.js, which loads this file only when a pose has a `smoke`.
 * Written from the mod's SmokeScarf: ribbons laid along a line and turned to the eye, so they are made again as the
 * model turns. Their shapes are ../models/smoke/shapes.json (made from the mod by the wiki tools); their sheets, in the
 * form's own colour, are beside it. Here the eye is far away (no perspective), there is no wind, and nobody rides. */
window.modelSmoke = function (look, m) {
  'use strict';
  // m: the pose the mod draws the smoke in, 4 x 3 by columns, in blocks, y up, the feet at 0
  const TEXELS = 5.16, BODY = 0.36, THIN = 0.5, GROUND = 0.03;
  const length = (x, y, z) => Math.sqrt(x * x + y * y + z * z);
  const unit = (x, y, z) => { const l = length(x, y, z); return l < 1e-4 ? 0 : 1 / l; };
  const clamp = (v, a, b) => Math.min(b, Math.max(a, v));
  const mod = (a, b) => ((a % b) + b) % b;
  const [m00, m01, m02, m10, m11, m12, m20, m21, m22, m30, m31, m32] = m;
  const blocks = length(m00, m01, m02);
  const most = look.ribbons.reduce((n, r) => Math.max(n, r.x.length), 0);
  const line = () => ({ x: new Float64Array(most), y: new Float64Array(most), z: new Float64Array(most) });
  const list = () => new Float64Array(most);
  const rest = line(), run = line(), across = line();
  const full = list(), step = list(), open = list(), along = list(), low = list();
  const half = [list(), list()], tight = [list(), list()], turned = new Uint8Array(most), held = new Int32Array(2 * most);
  const set = (l, i, x, y, z) => { l.x[i] = x; l.y[i] = y; l.z[i] = z; };
  // at most three quads a joint, on both sides
  const quads = look.ribbons.reduce((n, r) => n + (r.twin ? 2 : 1) * (r.x.length - 1) * (r.rows ? 2 : 3), 0);
  const pos = new Float32Array(quads * 12), uv = new Float32Array(quads * 8);
  let at = 0, see = [0, 0, 1], now = 0;

  function hash(seed) {
    let h = (Math.imul(seed, 0x9E3779B9) + Math.imul(9, 0x85EBCA6B)) | 0;
    h ^= h >>> 15;
    h = Math.imul(h, 0x2C1B3C6D);
    h ^= h >>> 12;
    return (h & 0xFFFF) / 65535;
  }

  function corner(i, aside, u, v) {
    pos[at * 3] = run.x[i] + across.x[i] * aside;
    pos[at * 3 + 1] = run.y[i] + across.y[i] * aside;
    pos[at * 3 + 2] = run.z[i] + across.z[i] * aside;
    uv[at * 2] = u / look.size[0];
    uv[at * 2 + 1] = v / look.size[1];
    at++;
  }

  // where the ribbon is now: its rest, a breath, and never under the ground
  function hang(r, side, seed) {
    const leftX = m00 / blocks, leftY = m01 / blocks, leftZ = m02 / blocks, deep = length(m20, m21, m22);
    const backX = m20 / deep, backY = m21 / deep, backZ = m22 / deep;
    const thick = 0.32 * (r.span > 0 ? Math.min(r.high, 40) : r.high) / TEXELS / 16 * blocks, bend = 0.07 * blocks;
    for (let i = 0; i < r.x.length; i++) {
      const x = r.x[i] * side, y = r.y[i], z = r.z[i];
      let atX = m00 * x + m10 * y + m20 * z + m30, atY = m01 * x + m11 * y + m21 * z + m31, atZ = m02 * x + m12 * y + m22 * z + m32;
      set(rest, i, atX, atY, atZ);
      const sway = r.sway[i] * blocks, out = r.out[i] * side, t = now * 0.16 + r.late[i] + seed + (r.rows ? 0.3 * out : 0);
      let first = Math.sin(t) * sway;
      const second = Math.sin(t * 0.9 + 0.5 * Math.PI) * sway;
      if (r.rows) {
        first *= out;
        atX += leftX * first + backX * second;
        atY += leftY * first + backY * second;
        atZ += leftZ * first + backZ * second;
      } else {
        atX += first;
        atZ += second;
      }
      atY += Math.sin(t * 0.7 + 1) * 0.6 * sway;
      const least = GROUND + thick * r.girth[i];
      if (atY < least + 6 * bend) atY = least + bend * Math.log1p(Math.exp((atY - least) / bend));
      set(run, i, atX, atY, atZ);
    }
  }

  // wide across the eye; returns whether the whole ribbon shows its other side
  function turn(r, side, wide) {
    const last = r.x.length - 1, drawn = !!r.rows, [seeX, seeY, seeZ] = see, tall = length(m10, m11, m12);
    const upX = -m10 / tall, upY = -m11 / tall, upZ = -m12 / tall;
    const neckX = -0.25 * m10 + 0.125 * m20 + m30, neckY = -0.25 * m11 + 0.125 * m21 + m31, neckZ = -0.25 * m12 + 0.125 * m22 + m32;
    let sum = 0, bx = 0, by = 0, bz = 0;
    for (let i = 0; i <= last; i++) {
      const a = Math.max(i - 1, 0), b = Math.min(i + 1, last);
      let wx = rest.x[b] - rest.x[a], wy = rest.y[b] - rest.y[a], wz = rest.z[b] - rest.z[a], ox, oy, oz, one;
      if (drawn) {
        // a whole drawing knows its own side, the one seen from the front
        ox = wy * -m22 - wz * -m21; oy = wz * -m20 - wx * -m22; oz = wx * -m21 - wy * -m20;
        one = unit(ox, oy, oz) * side;
      } else {
        ox = rest.x[i] - neckX; oy = rest.y[i] - neckY; oz = rest.z[i] - neckZ;
        one = unit(ox, oy, oz);
        ox = ox * one + 0.5 * upX; oy = oy * one + 0.5 * upY; oz = oz * one + 0.5 * upZ;
        one = unit(ox, oy, oz);
      }
      ox *= one; oy *= one; oz *= one;
      let ax = wy * seeZ - wz * seeY, ay = wz * seeX - wx * seeZ, az = wx * seeY - wy * seeX;
      turned[i] = i > 0 && (turned[i - 1] === 1) !== (ax * bx + ay * by + az * bz < 0) ? 1 : 0;
      bx = ax; by = ay; bz = az;
      const seen = ax * ox + ay * oy + az * oz;
      sum += (turned[i] ? -seen : seen) * Math.abs(seen) * r.girth[i];
      wx = run.x[b] - run.x[a]; wy = run.y[b] - run.y[a]; wz = run.z[b] - run.z[a];
      one = unit(wx, wy, wz);
      wx *= one; wy *= one; wz *= one;
      ax = wy * seeZ - wz * seeY; ay = wz * seeX - wx * seeZ; az = wx * seeY - wy * seeX;
      const sharp = length(ax, ay, az), plain = Math.min(1, sharp / 0.75);
      let flat = 1;
      if (!drawn) {
        const px = wy * oz - wz * oy, py = wz * ox - wx * oz, pz = wx * oy - wy * ox, plane = length(px, py, pz);
        if (plane >= 0.2) flat = Math.min(1, Math.abs(px * seeX + py * seeY + pz * seeZ) / plane * 1.6);
      }
      open[i] = sharp;
      step[i] = i === 0 ? 0 : length(run.x[i] - run.x[i - 1], run.y[i] - run.y[i - 1], run.z[i] - run.z[i - 1]);
      full[i] = wide * r.girth[i] * (0.62 + 0.38 * flat) * (0.16 + 0.84 * plain * plain * (3 - 2 * plain));
      if (sharp < 1e-5) set(across, i, ox, oy, oz);
      else set(across, i, ax / sharp, ay / sharp, az / sharp);
    }
    return sum < 0;
  }

  function points(last) {
    for (let i = 1; i <= last; i++) full[i] = Math.min(full[i], full[i - 1] + step[i] * (open[i - 1] + open[i]));
    for (let i = last; i > 0; i--) full[i - 1] = Math.min(full[i - 1], full[i] + step[i] * (open[i - 1] + open[i]));
  }

  // which column of the sheet each joint wears
  function lay(r, wide) {
    const n = r.x.length;
    along[0] = 0;
    for (let i = 1; i < n; i++) {
      const way = r.rows ? length(rest.x[i] - rest.x[i - 1], rest.y[i] - rest.y[i - 1], rest.z[i] - rest.z[i - 1]) : step[i];
      along[i] = along[i - 1] + Math.min(1, way * r.high / (wide * 0.5 * (r.girth[i - 1] + r.girth[i]) * look.period));
    }
    const whole = along[n - 1];
    if (r.span > 0 && whole > 0) for (let i = 0; i < n; i++) along[i] *= r.span / look.period / whole;
  }

  // no fold inside a sharp bend
  function halves(r) {
    const last = r.x.length - 1;
    for (let s = 0; s < 2; s++) for (let i = 0; i <= last; i++) { half[s][i] = full[i] * r.rows[s][i] / r.high; tight[s][i] = 1; }
    let any = false;
    for (let i = 1; i <= last; i++) {
      let gx = run.x[i] - run.x[i - 1], gy = run.y[i] - run.y[i - 1], gz = run.z[i] - run.z[i - 1];
      const deep = gx * see[0] + gy * see[1] + gz * see[2];
      gx -= see[0] * deep; gy -= see[1] * deep; gz -= see[2] * deep;
      const gone = Math.max(1e-9, length(gx, gy, gz));
      const bends = (across.x[i] - across.x[i - 1]) * gx + (across.y[i] - across.y[i - 1]) * gy + (across.z[i] - across.z[i - 1]) * gz;
      const circle = 0.01 * gone / Math.max(1e-9, Math.abs(bends / gone)), s = bends < 0 ? 0 : 1;
      for (let j = i - 1; j <= i; j++) {
        const room = r.rows[2][j] * circle;
        if (half[s][j] > room) { tight[s][j] = Math.min(tight[s][j], room / half[s][j]); any = true; }
      }
    }
    for (let s = 0; s < 2 && any; s++) {
      ease(tight[s], last);
      for (let i = 0; i <= last; i++) half[s][i] *= tight[s][i];
    }
  }

  function ease(side, last) {
    const near = Math.max(1, (last + 1) >> 3);
    let head = 0, tail = 0;
    for (let j = 0; j <= last + near; j++) {
      if (j <= last) {
        while (tail > head && side[held[tail - 1]] >= side[j]) tail--;
        held[tail++] = j;
      }
      if (j >= near) {
        while (held[head] < j - 2 * near) head++;
        low[j - near] = side[held[head]];
      }
    }
    let sum = (near + 1) * low[0];
    for (let j = 1; j <= near; j++) sum += low[Math.min(j, last)];
    for (let i = 0; i <= last; i++) {
      side[i] = sum / (2 * near + 1);
      sum += low[Math.min(i + near + 1, last)] - low[Math.max(i - near, 0)];
    }
  }

  // one whole drawing, cut to its own rows
  function drawing(r, left) {
    halves(r);
    const middle = r.top + 0.5 * r.high;
    for (let i = 1; i < r.x.length; i++) {
      const u0 = left + along[i - 1] * look.period, u1 = left + along[i] * look.period;
      for (let s = 0; s < 2; s++) {
        const one = r.rows[s][i - 1], next = r.rows[s][i], way = s === 0 ? 1 : -1;
        if (one + next > 0) {
          corner(i - 1, 0, u0, middle);
          corner(i, 0, u1, middle);
          corner(i, way * half[s][i], u1, middle - way * next);
          corner(i - 1, way * half[s][i - 1], u0, middle - way * one);
        }
      }
    }
  }

  function face(i, a0, a1, b0, b1, u0, u1, v0, v1) {
    corner(i - 1, a0, u0, v0);
    corner(i, b0, u1, v0);
    corner(i, b1, u1, v1);
    corner(i - 1, a1, u0, v1);
  }

  const bodyOf = (i, wide) => 0.5 * (full[i] >= THIN * wide ? full[i] * BODY : Math.min(full[i], wide * THIN * BODY));

  // a strip that flows along its way
  function strip(r, image, from, wide) {
    const flow = now / 20 * r.flow, period = look.period, left = (image % 2) * 2 * period, body = 0.5 * BODY * r.high;
    const top = r.top + (image >> 1) * r.high, middle = top + 0.5 * r.high;
    for (let i = 1; i < r.x.length; i++) {
      const shift = Math.floor(from + along[i - 1] - flow);
      const u0 = left + (from + along[i - 1] - flow - shift) * period, u1 = left + (from + along[i] - flow - shift) * period;
      const a = wide * r.girth[i - 1], b = wide * r.girth[i], edgeA = 0.5 * full[i - 1], edgeB = 0.5 * full[i];
      if (full[i - 1] >= THIN * a && full[i] >= THIN * b) {
        face(i, edgeA, -edgeA, edgeB, -edgeB, u0, u1, top, top + r.high);
        continue;
      }
      const bodyA = bodyOf(i - 1, a), bodyB = bodyOf(i, b);
      face(i, bodyA, -bodyA, bodyB, -bodyB, u0, u1, middle - body, middle + body);
      if (edgeA > bodyA || edgeB > bodyB) {
        face(i, edgeA, bodyA, edgeB, bodyB, u0, u1, top, middle - body);
        face(i, -bodyA, -edgeA, -bodyB, -edgeB, u0, u1, middle + body, top + r.high);
      }
    }
  }

  /* Draws it for the time `ticks` (20 a second) seen from `eye` (the way to the eye, of length 1, in blocks with y up);
   * returns how many corners of pos (x, y, z) and uv are filled, four a face. */
  function draw(ticks, eye, seed) {
    now = ticks; see = eye; at = 0;
    look.ribbons.forEach(function (r, n) {
      const wide = r.high / TEXELS / 16 * blocks, over = 0.025 * n * blocks, last = r.x.length - 1;
      for (let side = 1; side >= (r.twin ? -1 : 1); side -= 2) {
        const index = side === 1 ? n : n + 7;
        hang(r, side, seed);
        const back = turn(r, side, wide);
        points(last);
        for (let i = 0; i <= last; i++) {
          if ((turned[i] === 1) !== back) set(across, i, -across.x[i], -across.y[i], -across.z[i]);
          run.x[i] += see[0] * over; run.y[i] += see[1] * over; run.z[i] += see[2] * over;
        }
        lay(r, wide);
        const image = mod(Math.trunc(now / 4) + index + seed, 4);
        if (r.rows) drawing(r, image * look.period);
        else strip(r, image, 0.37 * index + hash(seed), wide);
      }
    });
    return at;
  }

  // the box that holds it whichever way it is seen: its lines at rest, half its width around them
  function box() {
    const lo = [Infinity, Infinity, Infinity], hi = [-Infinity, -Infinity, -Infinity];
    look.ribbons.forEach(function (r) {
      for (let side = 1; side >= (r.twin ? -1 : 1); side -= 2) for (let i = 0; i < r.x.length; i++) {
        const x = r.x[i] * side, y = r.y[i], z = r.z[i];
        const w = (0.5 * r.high * (r.rows ? Math.max(r.rows[0][i], r.rows[1][i]) * 2 / r.high : 1) / TEXELS / 16 * r.girth[i] + r.sway[i]) * blocks;
        [m00 * x + m10 * y + m20 * z + m30, Math.max(0, m01 * x + m11 * y + m21 * z + m31), m02 * x + m12 * y + m22 * z + m32].forEach(function (v, k) {
          lo[k] = Math.min(lo[k], v - w); hi[k] = Math.max(hi[k], v + w);
        });
      }
    });
    lo[1] = Math.max(0, lo[1]);
    return { lo: lo, hi: hi };
  }

  return { quads: quads, pos: pos, uv: uv, draw: draw, box: box };
};

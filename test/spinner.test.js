const assert = require('node:assert');
const fs = require('node:fs');
const path = require('node:path');
const test = require('node:test');

const calls = [];
const module_ = {};
const source = fs.readFileSync(path.join(__dirname, '../www/spinner.js'), 'utf8');
new Function('require', 'module', source)(() => (...args) => calls.push(args), module_);

function show(...args) {
    module_.exports.show(...args);
    const [callback, , service, action, params] = calls.pop();
    assert.deepStrictEqual([service, action], ['SpinnerDialog', 'show']);
    return { callback, params };
}

test('defaults', () => {
    assert.deepStrictEqual(show(), { callback: null, params: [undefined, undefined, false, 0.35, 1, 1, 1] });
    assert.deepStrictEqual(show('t', 'm', false, null).params, ['t', 'm', false, 0.35, 1, 1, 1]);
});

test('options keep zero and fill in what is missing', () => {
    assert.deepStrictEqual(show(null, 'm', true, { overlayOpacity: 0, textColorGreen: 0 }).params, [null, 'm', true, 0, 1, 0, 1]);
});

test('true makes the spinner fixed without a callback', () => {
    const onTap = () => {};
    assert.deepStrictEqual([show(null, 'm', true).callback, show(null, 'm', true).params[2]], [null, true]);
    assert.deepStrictEqual([show(null, 'm', onTap).callback, show(null, 'm', onTap).params[2]], [onTap, true]);
});

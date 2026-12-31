var exec = require('cordova/exec');

module.exports = {

    show: function (title, message, cancelCallback, iosOptions) {
        var options = iosOptions || {};
        function option(name, defaultValue) {
            return options[name] == null ? defaultValue : options[name];
        }
        exec(typeof cancelCallback === 'function' ? cancelCallback : null, null, 'SpinnerDialog', 'show', [
            title,
            message,
            !!cancelCallback,
            option('overlayOpacity', 0.35),
            option('textColorRed', 1),
            option('textColorGreen', 1),
            option('textColorBlue', 1)
        ]);
    },

    hide: function (success, fail) {
        exec(success, fail, 'SpinnerDialog', 'hide', []);
    }

};

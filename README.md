# SpinnerDialog

Cordova plugin that shows a native waiting spinner over your app, with or without a message. For Android and iOS.

```sh
cordova plugin add cordova-plugin-spinner-dialog
```

Tested with cordova-android 15.1 and cordova-ios 8.2. Needs iOS 13 or later.

> [!NOTE]
> This plugin is finished. 1.4.0 makes it work on current Cordova versions, and no new features will follow. For Windows, look at the fork [cordova-plugin-native-spinner](https://github.com/greybax/cordova-plugin-native-spinner). It uses the JavaScript name `SpinnerDialog`, and its version on npm is from 2022, before cordova-ios 8.

## Usage

Call it after `deviceready`. The plugin is not available before that.

```js
document.addEventListener('deviceready', async function () {
    const spinner = window.plugins.spinnerDialog;
    spinner.show(null, 'Loading…', true);
    try {
        await loadData(); // your own code
    } finally {
        spinner.hide();
    }
});
```

### `show(title, message, cancelCallback, iosOptions)`

All parameters are optional.

| Parameter | Description |
| --- | --- |
| `title` | Title, on Android only. iOS shows it when there is no message. |
| `message` | Text next to the spinner on Android, below it on iOS. |
| `cancelCallback` | Without it, a tap closes the spinner. On Android, so does the Back button, and the tap has to be outside the box. With `true`, the spinner stays until you call `hide`. With a function, it also stays, and the function runs on each tap and each press of Back. |
| `iosOptions` | Colors on iOS, each value from 0 to 1. |

These are the defaults for `iosOptions`:

```js
{ overlayOpacity: 0.35, textColorRed: 1, textColorGreen: 1, textColorBlue: 1 }
```

The wheel is always white, so keep some opacity on a light page.

### `hide(success, fail)`

Closes the spinner and calls `success`.

On Android, each `show` opens another spinner, and each `hide` closes the newest one. So two calls of `show` need two calls of `hide`. If the user closes a spinner, all open spinners close. On iOS there is one spinner, and a second `show` replaces its text and colors.

On iOS the spinner covers the Cordova view. It does not cover other native screens, such as InAppBrowser.

## Changes in 1.4.0

- iOS: the spinner is visible again on cordova-ios 8, and stays in the middle when the device rotates.
- iOS: `iosOptions` works from npm too, on iPads as well, and accepts `0`.
- Android: a spinner without text no longer has a box around it.
- Android: closing the app while the spinner is open no longer leaks its window.
- iOS: a second `show` replaces the first, and the spinner covers only the Cordova view.
- `hide` calls its `success` callback.
- Windows Phone 8 is no longer supported.

Thanks to the authors of the forks whose fixes showed the way, above all [Emadello](https://github.com/Emadello/SpinnerDialog) and [greybax](https://github.com/greybax/cordova-plugin-native-spinner).

## License

MIT

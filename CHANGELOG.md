# Changelog

## 1.0.0 - 2026-11-29

- Requires `nativephp/mobile` ^4.9. Actions now boot and run PHP through NativePHP's own `runArtisan()` for work without a screen, on both platforms, instead of the plugin's copy of that boot.
- iOS: an action runs straight away on a fresh install that has never been opened, after an over-the-air update and in a debug build, instead of being queued until the app opens.
- Android: opening the app within about half a second of tapping an action on a cold start no longer loses it. Android never creates the shortcut's activity then, so the app takes the tap over as its first screen mounts and runs the action there, without a toast. A route shortcut tapped that way lands on the start screen.
- Android: the spinner a shortcut shows while notifications are off is white on a dark rounded card, so it shows over a light wallpaper and the open shortcut menu. It was a pale ring with no background.

## 1.0.0-alpha1 - 2026-11-16

- Shortcuts from `config/app-shortcuts.php`: App Intents and Siri phrases, Spotlight and Shortcuts-app actions, and Home Screen quick actions on iOS; static launcher shortcuts on Android. Each opens a named route.
- `AppShortcuts::push()`, `remove()` and `clear()` for long-press shortcuts added while the app runs.
- Action shortcuts: an `action` class instead of a `route` runs PHP without opening the app, booting PHP in the background when the app is closed. Siri or a toast says the string the class returns, or the configured `reply`. If the app opens meanwhile it waits for that boot, and an action used while the app starts waits for the app's. An action PHP can't run then is queued for the next launch. Each runs once, followed by an `ActionRan` event.
- Android: declares `POST_NOTIFICATIONS` and asks for it on the first action, because Android 13 and later hide toasts from an app with no window unless it may post notifications. While notifications are off, the shortcut shows a spinner until the reply is ready, so the toast still shows.

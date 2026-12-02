# Floating Auto Draw – starter Android project

## Build
Push this folder to a GitHub repository. The included workflow builds a debug APK and uploads it as an artifact.

## Current functionality
- ON/OFF floating shortcut
- Movable floating icon
- Gallery image selection
- Accessibility-service declaration and gesture bridge

## Important limitation
This is a **starter build**, not the finished auto-tracing app. It does not yet implement square-area selection, image contour extraction, stroke ordering, coordinate calibration, or automatic drawing. Those features need to be implemented and tested against the target drawing app. Android will require the user to enable the overlay and accessibility service manually. Use gesture automation only in apps and contexts where it is permitted.

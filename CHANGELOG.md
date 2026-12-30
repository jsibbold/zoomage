## 1.4.0-SNAPSHOT (unreleased fork)

- Build the library and demo with Android SDK 37 and Gradle 9.9.3.
- Replace Bintray publishing with a local Maven publication.
- Observe relative scale and double taps, including animated resets.
- Allow outward drags at restricted edges to reach a scrolling parent.
- Support ordinary click listeners alongside zoom gestures.

# Zoomage Change Log

## 1.3.1 (2020-03-27)
- Added more granular handling for disallowing parent touch interception
- Add protected methods for allowing zoom and translation
- Added fix for gesture detection sometimes locking up interaction
- Gradle updates

## 1.3.0 (2019-07-12)
- Updated to use AndroidX support libs
- Fix for zooming and translating not working correctly in most scrollable views
- Gradle updates

## 1.2.0 (2018-09-13)
- Add new double tap to zoom
- Add convenience method getCurrentScaleFactor
- Fix some minor issues

## 1.1.0 (2017-04-21)
- Remove double-tap zoom functionality
- Added zoomage_ prefix to xml variables to avoid potential conflicts
- Some few minor fixes and cleanup

## 1.0.0 (2016-04-01)
- Initial release

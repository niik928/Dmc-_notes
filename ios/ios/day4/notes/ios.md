# iOS development

## project structure

- AppDelegate
  - implementation of UIAppDelegate Protocol (interface)
  - this is used to handle the application lifecycle methods
  - the application starts with application(didFinishLaunchingWithOptions) method
- Assets
  - collection of assets used in the application
  - assets: images
  - by default the Assets contains AppIcon (which is the application icon on home screen)
- Info.plist
  - application configuration
  - similar to AndroidManifest.xml file in android application
- LaunchScreen.storyboard
  - file which contains the splash screen of the application
  - is it an xml file which contains the user interface for splash screen
- Main.storyboard
  - is it an xml file which contains the user interface for the whole application
- SceneDelegate
  - the delete class to implement the scene lifecycle
- ViewController
  - the first screen which will be launched
  - similar to MainActivity in Android

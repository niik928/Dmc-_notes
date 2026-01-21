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

## view hierarchy

- unarchiving the storyboard file
  - loads the storyboard file (finding the name of main storyboard from Info.plist)
  - starts loading all the views created in the storyboard file
  - creates an object of the class which is connected to the view controller
  - connects all the properties where @IBOutlet is declared
- IB (Interface Builder)
  - part of the Xcode which is used to design the user interface
  - earlier (before Xcode 4.0), the interface builder was separate tool
  - in Xcode 4.0, the interface builder got merged in Xcode
- @IBOutlet
  - marker which is used to expose the class property to interface builder
  - this is used to connect the class property to the actual view created from storyboard
- @IBAction
  - marker which is used to connect a method to one of the events of selected control
  - it used to handle one of the events

## view controller lifecycle

- onCreate()
  - gets called only for the first time the activity starts
  - in iOS: viewDidLoad()
- onStart()
  - the activity is about to start loading the view
  - the view is not yet visible to the user
  - may get called multiple times
  - in iOS: viewWillAppear()
- onResume()
  - the activity is completely loaded on the screen
  - the view is completely visible to the user
  - may get called multiple times
  - in iOS: viewDidAppear()
- onPause()
  - the activity is about to go to the background
  - the view is completely visible to the user
  - may get called multiple times
  - in iOS: viewWillDisappear()
- onStop()
  - the activity is completely stopped
  - the view is not visible to the user
  - may get called multiple times
  - in iOS: viewDidDisappear()
- onRestart()
  - the activity is about to restart
  - may get called multiple times
  - in iOS: not supported
- onDestroy()
  - the activity object will be destroyed
  - in iOS: not supported now (earlier there was a method: viewDidUnload())

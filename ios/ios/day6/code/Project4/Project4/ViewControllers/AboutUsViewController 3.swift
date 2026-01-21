
//
//  LoginViewController.swift
//  Project4
//
//  Created by Amit Kulkarni on 06/01/25.
//

import UIKit

class AboutUsViewController: BaseViewController {

    override func viewDidLoad() {
        super.viewDidLoad()
    }
    
    @IBAction func onLogout(_ sender: Any) {
        let alert = UIAlertController(title: "Confirmation", message: "Are you sure you want to logout from our application", preferredStyle: .alert)

        alert.addAction(UIAlertAction(title: "No", style: .cancel))
        alert.addAction(UIAlertAction(title: "Yes", style: .default, handler: { action in
            
            // clear the user defaults
            let userDefults = UserDefaults.standard
            userDefults.removeObject(forKey: "token")
            userDefults.removeObject(forKey: "firstName")
            userDefults.removeObject(forKey: "lastName")
            userDefults.removeObject(forKey: "phoneNumber")
            userDefults.removeObject(forKey: "email")
            userDefults.synchronize()
            
            // logout
            // start the home workflow
            let sceneDelegate = UIApplication.shared
                .connectedScenes.first?.delegate as? SceneDelegate
            sceneDelegate?.startLoginWorkflow()
            
        }))
        present(alert, animated: true, completion: nil)
        
    }
}

//
//  LoginViewController.swift
//  Project4
//
//  Created by Amit Kulkarni on 06/01/25.
//

import UIKit
import Alamofire

class LoginViewController: BaseViewController {

    @IBOutlet weak var editEmail: UITextField!
    @IBOutlet weak var editPasword: UITextField!
    
    override func viewDidLoad() {
        super.viewDidLoad()
    }
    
    @IBAction func onLogin(_ sender: Any) {
        if editEmail.text!.isEmpty {
            showMessage("Please enter email")
        } else if editPasword.text!.isEmpty {
            showMessage("Please enter password")
        } else {
            
            // create url
            let url = createUrl(path: "user/login")
                    
            // create body
            let body = [
                "email": editEmail.text!,
                 "password": editPasword.text!
            ]
            
            // send request and get response
            AF.request(url, method: .post, parameters: body, encoding: JSONEncoding.default).response { response in
                
                switch response.result {
                    case .success(let data):
                    
                    if let data = data {
                        let result = try! JSONSerialization.jsonObject(with: data, options: []) as! [String: Any ]
                        
                        let status = result["status"] as! String
                        if status == "success" {
                            let resultData = result["data"] as! [String: Any ]
                            let token = resultData["token"] as! String
                            let firstName = resultData["firstName"] as! String
                            let lastName = resultData["lastName"] as! String
                            let phoneNumber = resultData["phone"] as! String
                            
                            // store the data to UserDefaults (SharedPreferences)
                            let userDefaults = UserDefaults.standard
                            userDefaults.set(token, forKey: "token")
                            userDefaults.set(firstName, forKey: "firstName")
                            userDefaults.set(lastName, forKey: "lastName")
                            userDefaults.set(phoneNumber, forKey: "phoneNumber")
                            userDefaults.set(true, forKey: "isLoggedIn")
                            userDefaults.synchronize()
                            
                            // start the home workflow
                            let sceneDelegate = UIApplication.shared
                                .connectedScenes.first?.delegate as? SceneDelegate
                            sceneDelegate?.startHomeWorkflow()
                            
                        } else {
                            self.showMessage("user does not exist")
                        }
                    }
                    
                   
                case .failure(let error):
                    self.showMessage("Error while login")
                }
            }
            
        }
    }
}

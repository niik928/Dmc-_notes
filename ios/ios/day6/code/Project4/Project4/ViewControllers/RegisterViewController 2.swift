
//
//  LoginViewController.swift
//  Project4
//
//  Created by Amit Kulkarni on 06/01/25.
//

import UIKit
import Alamofire

class RegisterViewController: BaseViewController {

    @IBOutlet weak var editConfirmPassword: UITextField!
    @IBOutlet weak var editPassword: UITextField!
    @IBOutlet weak var editPhone: UITextField!
    @IBOutlet weak var editEmail: UITextField!
    @IBOutlet weak var editLastName: UITextField!
    @IBOutlet weak var editFirstName: UITextField!
    
    override func viewDidLoad() {
        super.viewDidLoad()
    }
    
    @IBAction func onRegister(_ sender: Any) {
        if editFirstName.text!.isEmpty {
            showMessage("please enter first name")
        } else if editLastName.text!.isEmpty {
            showMessage("please enter last name")
        } else if editEmail.text!.isEmpty {
            showMessage("please enter email")
        } else  if editPhone.text!.isEmpty {
            showMessage("please enter phone")
        } else if editPassword.text!.isEmpty {
            showMessage("please enter password")
        } else if editConfirmPassword.text!.isEmpty {
            showMessage("please confirm password")
        } else if editPassword.text != editConfirmPassword.text {
            showMessage("password does not match")
        } else {
            
            // create the url
            let url = createUrl(path: "user/register")
            
            // create the body
            let body: [String: String] = [
                "firstName": editFirstName.text!,
                "lastName": editLastName.text!,
                "email": editEmail.text!,
                "phone": editPhone.text!,
                "password": editPassword.text!
            ]
            
            // create and send request and get the response
            AF.request(url, method: .post, parameters: body, encoding: JSONEncoding.default).response { response in
             
                switch response.result {
                case .success(let value):
                    if let value = value {
                        let result = try! JSONSerialization.jsonObject(with: value) as! [String: Any]
                        if result["status"] as! String == "success" {
                            self.showMessage("registration successful", titile: "Success")
                            self.navigationController?.popViewController(animated: true)
                        } else {
                            self.showMessage("Error whlie regitration")
                        }
                    }
                    
                case .failure(let error):
                    print(error)
                }
            }
        }
    }
}

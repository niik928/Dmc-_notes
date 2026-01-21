
//
//  LoginViewController.swift
//  Project4
//
//  Created by Amit Kulkarni on 06/01/25.
//

import UIKit
import Alamofire

class AddItemViewController: BaseViewController {
    
    @IBOutlet weak var editTitle: UITextField!
    @IBOutlet weak var labelDetails: UITextField!
    
    override func viewDidLoad() {
        super.viewDidLoad()
    }
    
    @IBAction func onClear(_ sender: Any) {
        editTitle.text = ""
        labelDetails.text = ""
    }
    
    @IBAction func onAdd(_ sender: Any) {
        if editTitle.text!.isEmpty {
            showMessage("Please enter title")
        } else if labelDetails.text!.isEmpty {
            showMessage("Please enter details")
        } else {
            let url = createUrl(path: "todo/")
            let body = [
                "title": editTitle.text!,
                "details": labelDetails.text!
            ]
            
            // get the token
            let token = UserDefaults.standard.string(forKey: "token")!
            
            // create headers
            let headers: HTTPHeaders = [
                "token": token
            ]
            
            AF.request(url, method: .post, parameters: body, encoding: JSONEncoding.default, headers: headers).response { response in
            
                switch response.result {
                case .success(let value):
                    if let value = value {
                        let result = try! JSONSerialization.jsonObject(with: value, options: []) as! [String: Any]
                        if result["status"] as! String == "success" {
                            self.showMessage("Successfully added item", titile: "Success")
                        } else {
                            self.showMessage("Error adding item")
                        }
                    }
                case .failure:
                    self.showMessage("Error adding item")
                }
                
            }
        }
    }
}

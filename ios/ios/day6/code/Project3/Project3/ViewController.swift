//
//  ViewController.swift
//  Project3
//
//  Created by Amit Kulkarni on 06/01/25.
//

import UIKit

// import alamofire framework
import Alamofire

class ViewController: UIViewController {

    @IBOutlet weak var editAddress: UITextField!
    @IBOutlet weak var editName: UITextField!
    
    override func viewDidLoad() {
        super.viewDidLoad()
    }
    
    @IBAction func onPost(_ sender: Any) {
        // create a request body
        let body = [
            "name": editName.text!,
            "address": editAddress.text!
        ]
        
        // create the url
        let url = URL(string: "http://localhost:4000/")!
    
        // send the request and get the response
        AF.request(url, method: .post, parameters: body, encoding: JSONEncoding.default).response { response in
            switch response.result {
            case .success(let value):
                if let data = value {
                    let result = try! JSONSerialization.jsonObject(with: data, options: []) as! [String: String]
                    print(result)
                }
            case .failure(let error):
                print(error)
            }
        }
    }
    
    @IBAction func onGet(_ sender: Any) {
        // create the url
        let url = URL(string: "http://localhost:4000/")!
        
        // call the api and get the response
        // (response) => {
        // .....
        // }
        
        // send the request and get the response
        AF.request(url, method: .get).response { response in
            // check if the response type
            switch response.result {
            case .success(let value):
                if let data = value {
                    // convert the raw data into JSON format
                    let result = try! JSONSerialization.jsonObject(with: data, options: []) as! [String: String]
                    print(result)
                    let status = result["status"]
                    let resultData = result["data"]
                    print("status = \(status), resultData = \(resultData)")
                }
            case .failure(let error):
                print(error)
            }
        }
        
    }
    
    


}


//
//  InputViewController.swift
//  Project7
//
//  Created by Amit Kulkarni on 03/01/25.
//

import UIKit

class InputViewController: UIViewController {
    
    @IBOutlet weak var editFirstName: UITextField!
    @IBOutlet weak var editLastName: UITextField!
    
    override func viewDidLoad() {
        super.viewDidLoad()
    }
    
    func showMessage(_ message: String) {
        let alert = UIAlertController(title: "Alert", message: message, preferredStyle: .alert)
        alert.addAction(UIAlertAction(title: "OK", style: .default, handler: nil))
        present(alert, animated: true, completion: nil)
    }
    
    @IBAction func onSave(_ sender: Any) {
        if editFirstName.text!.isEmpty {
            showMessage("Enter first name")
        } else if editLastName.text!.isEmpty {
            showMessage("Enter last name")
        } else {
            let storyboard = UIStoryboard(name: "Main", bundle: nil)
            let vc = storyboard.instantiateViewController(withIdentifier: "DetailsViewController") as! DetailsViewController
            
            // send the data to the details view controller
            vc.firstName = editFirstName.text!
            vc.lastName = editLastName.text!
            present(vc, animated: true, completion: nil)
        }
    }
    
}

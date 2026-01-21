//
//  InputViewController.swift
//  Project2
//
//  Created by Amit Kulkarni on 06/01/25.
//

import UIKit

class InputViewController: UIViewController {

    @IBOutlet weak var editTitle: UITextField!
    var delegate: GetDataDelegate?
    
    override func viewDidLoad() {
        super.viewDidLoad()
    }
    

    @IBAction func onSave(_ sender: Any) {
        // call the method and send the data
        delegate?.didGetData(data: editTitle.text!)
        navigationController?.popViewController(animated: true)
    }
    
    @IBAction func cancel(_ sender: Any) {
        navigationController?.popViewController(animated: true)
    }
    
}

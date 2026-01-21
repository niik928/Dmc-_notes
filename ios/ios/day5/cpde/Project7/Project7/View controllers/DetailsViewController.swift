//
//  DetailsViewController.swift
//  Project7
//
//  Created by Amit Kulkarni on 03/01/25.
//

import UIKit

class DetailsViewController: UIViewController {
    
    @IBOutlet weak var labelFirstName: UILabel!
    @IBOutlet weak var labelLastName: UILabel!
    
    // properties to get the input from InputViewController
    var firstName: String?
    var lastName: String?
    
    override func viewDidLoad() {
        super.viewDidLoad()
        
        // render the data to the UI
        labelFirstName.text = firstName
        labelLastName.text = lastName
    }
    
    @IBAction func onBack(_ sender: Any) {
        dismiss(animated: true)
    }
}

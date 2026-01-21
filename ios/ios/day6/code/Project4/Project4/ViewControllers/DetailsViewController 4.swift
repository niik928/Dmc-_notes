
//
//  LoginViewController.swift
//  Project4
//
//  Created by Amit Kulkarni on 06/01/25.
//

import UIKit

class DetailsViewController: BaseViewController {
    
    @IBOutlet weak var labelDetails: UILabel!
    @IBOutlet weak var labelTitle: UILabel!
    
    var selectedItem: TodoItem?

    override func viewDidLoad() {
        super.viewDidLoad()
        
        labelTitle.text = selectedItem?.title
        labelDetails.text = selectedItem?.details
    }
    
}

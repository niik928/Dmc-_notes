//
//  DetailsViewController.swift
//  Project1
//
//  Created by Amit Kulkarni on 06/01/25.
//

import UIKit

class DetailsViewController: UIViewController {

    @IBOutlet weak var labelItem: UILabel!
    
    var item:String?

    override func viewDidLoad() {
        super.viewDidLoad()
        navigationItem.title = "Details"
        labelItem.text = item
    }
    
}

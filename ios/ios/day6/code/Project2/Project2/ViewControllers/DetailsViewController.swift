//
//  DetailsViewController.swift
//  Project2
//
//  Created by Amit Kulkarni on 06/01/25.
//

import UIKit

class DetailsViewController: UIViewController {

    var itemTitle: String?
    
    @IBOutlet weak var labelTitle: UILabel!
    
    override func viewDidLoad() {
        super.viewDidLoad()
        
        navigationItem.title = "Details"
        labelTitle.text = itemTitle
    }
    

    /*
    // MARK: - Navigation

    // In a storyboard-based application, you will often want to do a little preparation before navigation
    override func prepare(for segue: UIStoryboardSegue, sender: Any?) {
        // Get the new view controller using segue.destination.
        // Pass the selected object to the new view controller.
    }
    */

}

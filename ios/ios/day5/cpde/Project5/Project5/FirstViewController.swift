//
//  FirstViewController.swift
//  Project5
//
//  Created by Amit Kulkarni on 03/01/25.
//

import UIKit

class FirstViewController: UIViewController {

    override func viewDidLoad() {
        super.viewDidLoad()
    }
    
    @IBAction func onLogin(_ sender: Any) {
        let storyboard = UIStoryboard(name: "Main", bundle: nil)
        let vc = storyboard.instantiateViewController(withIdentifier: "SecondViewController")
        navigationController?.pushViewController(vc, animated: true)
    }
    
}

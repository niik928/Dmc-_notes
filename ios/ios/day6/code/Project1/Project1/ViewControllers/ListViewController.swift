//
//  ListViewController.swift
//  Project1
//
//  Created by Amit Kulkarni on 06/01/25.
//

import UIKit

class ListViewController: UIViewController, UITableViewDelegate, UITableViewDataSource {
    
    @IBOutlet weak var tableView: UITableView!
    
    let items = [
        "item1", "item2", "item3", "item4", "item5", "item6", "item7", "item8", "item9", "item10"
    ]

    override func viewDidLoad() {
        super.viewDidLoad()
        
        // set the datasource and delete to self
        tableView.dataSource = self
        tableView.delegate = self
    }
    
    func tableView(_ tableView: UITableView, numberOfRowsInSection section: Int) -> Int {
        return items.count
    }
    
    func tableView(_ tableView: UITableView, cellForRowAt indexPath: IndexPath) -> UITableViewCell {
        // create an object of UITableViewCell
        let cell = UITableViewCell(style: .default, reuseIdentifier: nil)
        
        // get the data at the index path
        let item = items[indexPath.row]
        
        // set the data into the cell label
        cell.textLabel?.text = item
        
        return cell
    }
    
    func tableView(_ tableView: UITableView, didSelectRowAt indexPath: IndexPath) {
     
        // deselect the selection for the cell
        tableView.deselectRow(at: indexPath, animated: true)
        
        // get the data from the indexth position
        let item = items[indexPath.row]
        print("seleceted item index = \(indexPath.row), item = \(item)")
        
        // launch deatils view controller and pass the data
        let storyboard = UIStoryboard(name: "Main", bundle: nil)
        let vc = storyboard.instantiateViewController(withIdentifier: "DetailsViewController") as! DetailsViewController
        vc.item = item
        navigationController?.pushViewController(vc, animated: true)
    }

}

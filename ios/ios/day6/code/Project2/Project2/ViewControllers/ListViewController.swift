//
//  ListViewController.swift
//  Project2
//
//  Created by Amit Kulkarni on 06/01/25.
//

import UIKit

class ListViewController: UIViewController, UITableViewDataSource, UITableViewDelegate, GetDataDelegate {
    
    @IBOutlet weak var tableView: UITableView!
    
    var items = [
        "Item 1",
        "Item 2",
        "Item 3",
    ]
    
    override func viewDidLoad() {
        super.viewDidLoad()
        
        // set the datasource and delegate
        tableView.dataSource = self
        tableView.delegate = self
        
        // add the plus button on the right top corner
        navigationItem.rightBarButtonItem = UIBarButtonItem(barButtonSystemItem: .add, target: self, action: #selector(addItem))
    }
   
    @objc func addItem() {
        // navigate to InputViewController
        let storyboard = UIStoryboard(name: "Main", bundle: nil)
        let vc = storyboard.instantiateViewController(withIdentifier: "InputViewController") as! InputViewController
        vc.delegate = self
        navigationController?.pushViewController(vc, animated: true)
    }
    
    func tableView(_ tableView: UITableView, numberOfRowsInSection section: Int) -> Int {
        return items.count
    }
    
    func tableView(_ tableView: UITableView, cellForRowAt indexPath: IndexPath) -> UITableViewCell {
        // create a cell
        let cell = UITableViewCell(style: .default, reuseIdentifier: nil)
        
        // render the todo item in the cell label
        let item = items[indexPath.row]
        cell.textLabel?.text = item
        
        // set the access view
        cell.accessoryType = .disclosureIndicator
        
        return cell
    }
    
    func tableView(_ tableView: UITableView, didSelectRowAt indexPath: IndexPath) {
        tableView.deselectRow(at: indexPath, animated: true)
        
        // create details view controller
        let storyboard = UIStoryboard(name: "Main", bundle: nil)
        let detailsVC = storyboard.instantiateViewController(withIdentifier: "DetailsViewController") as! DetailsViewController
        
        // set the title
        detailsVC.itemTitle = items[indexPath.row]
        
        // navigate to the view controller
        navigationController?.pushViewController(detailsVC, animated: true)
    }
    
    func tableView(_ tableView: UITableView, canEditRowAt indexPath: IndexPath) -> Bool {
        return true
    }
    
    func tableView(_ tableView: UITableView, commit editingStyle: UITableViewCell.EditingStyle, forRowAt indexPath: IndexPath) {
        
        // remove the item from items array
        items.remove(at: indexPath.row)
        
        // refresh the tableView
        tableView.reloadData()
    }
    
    func didGetData(data: String) {
        // append to the list of values
        items.append(data)
        
        // refresh the table
        tableView.reloadData()
    }
}

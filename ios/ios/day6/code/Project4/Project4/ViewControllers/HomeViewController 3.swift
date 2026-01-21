
//
//  LoginViewController.swift
//  Project4
//
//  Created by Amit Kulkarni on 06/01/25.
//

import UIKit
import Alamofire

class HomeViewController: BaseViewController, UITableViewDataSource, UITableViewDelegate {
    
    var items: [TodoItem] = []
    
    @IBOutlet weak var tableView: UITableView!
    
    override func viewDidLoad() {
        super.viewDidLoad()
        
        tableView.dataSource = self
        tableView.delegate = self
    }
    
    override func viewDidAppear(_ animated: Bool) {
        super.viewDidAppear(animated)
        
        loadItems()
    }
    
    func loadItems() {
        let url = createUrl(path: "todo/my")
       
        // get the token
        let token = UserDefaults.standard.string(forKey: "token")!
        
        // create headers
        let headers: HTTPHeaders = [
            "token": token
        ]
        
        AF.request(url, method: .get, encoding: JSONEncoding.default, headers: headers).response { response in
        
            switch response.result {
            case .success(let value):
                if let value = value {
                    let result = try! JSONSerialization.jsonObject(with: value, options: []) as! [String: Any]
                    if result["status"] as! String == "success" {
                        self.items.removeAll()
                        
                        // array of dictionaries
                        let tempItems = result["data"] as! [[String: Any]]
                        for item in tempItems {
                            let todoItem = TodoItem()
                            todoItem.title = item["title"] as? String
                            todoItem.details = item["details"] as? String
                            self.items.append(todoItem)
                        }
                        
                        // reload the tableView
                        self.tableView.reloadData()
                        
                    } else {
                        self.showMessage("Error adding item")
                    }
                }
            case .failure:
                self.showMessage("Error adding item")
            }
            
        }
    }
    
    func tableView(_ tableView: UITableView, numberOfRowsInSection section: Int) -> Int {
        return items.count
    }
    
    func tableView(_ tableView: UITableView, cellForRowAt indexPath: IndexPath) -> UITableViewCell {
        let cell = UITableViewCell(style: .subtitle, reuseIdentifier: nil)
        let item = items[indexPath.row]
        cell.textLabel?.text = item.title
        cell.detailTextLabel?.text = item.details
        cell.accessoryType = .disclosureIndicator
        return cell
    }
    
    func tableView(_ tableView: UITableView, didSelectRowAt indexPath: IndexPath) {
        tableView.deselectRow(at: indexPath, animated: true)
        let item = items[indexPath.row]
        let storyboard = UIStoryboard(name: "Main", bundle: nil)
        let vc = storyboard.instantiateViewController(withIdentifier: "DetailsViewController") as! DetailsViewController
        vc.selectedItem = item
        navigationController?.pushViewController(vc, animated: true)
    }
}

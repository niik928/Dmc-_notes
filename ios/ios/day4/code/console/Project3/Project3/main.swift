//
//  main.swift
//  Project3
//
//  Created by Amit Kulkarni on 02/01/25.
//

import Foundation

// mutlit-level inheritance

class Person {
    var name: String?
    var address: String?
    
    init(name: String, address: String) {
        self.name = name
        self.address = address
    }
}

class Employee: Person {
    var id: Int?
    var salary: Double?
    
    init(id: Int, salary: Double, name: String, address: String) {
        // initialize the Person class object
        super.init(name: name, address: address)
        self.id = id
        self.salary = salary
    }
}

class Manager: Employee {
    var department: String?
    
    init(id: Int, salary: Double, name: String, address: String, department: String) {
        // call Employee class initializer
        super.init(id: id, salary: salary, name: name, address: address)
        self.department = department
    }
}

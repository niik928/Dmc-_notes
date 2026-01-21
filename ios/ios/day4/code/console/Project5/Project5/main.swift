//
//  main.swift
//  Project5
//
//  Created by Amit Kulkarni on 02/01/25.
//

import Foundation


// hybrid
// - combinning multiple types of inheritances together
// - e.g.
//   - Person -> Student, Employee
//   - Employee -> manager

class Person {
    var name: String
    var age: Int
    
    init(name: String, age: Int) {
        self.name = name
        self.age = age
    }
}

class Student: Person {
    var course: String
    
    init(name: String, age: Int, course: String) {
        self.course = course
        super.init(name: name, age: age)
    }
}

class Employee: Person {
    var salary: Double
    
    init(name: String, age: Int, salary: Double) {
        self.salary = salary
        super.init(name: name, age: age)
    }
}

class Manager: Employee {
    var department: String
    
    init(name: String, age: Int, salary: Double, department: String) {
        self.department = department
        super.init(name: name, age: age, salary: salary)
    }
}

//
//  main.swift
//  Project1
//
//  Created by Amit Kulkarni on 02/01/25.
//

import Foundation

// properties
// - data members of a class
// - known as fields in Java
// - do not use () to get the property value
// - types
//   - stored properties
//     - members used to store some data
//     - e.g. name of a Person class
//   - computed properties
//      - not used to store the data
//      - used to compute a value when a property is used
//      - can be declared with two blocks
//         - get block
//            - used to return the value of the property
//            - e.g. get { return something }
//         - set block
//            - used to get a value for a propery
//            - to get the value use newValue variable
//            - newValue is a hidden variable exposed only in the set block of computed property
//            - e.g. set { ... }
//       - types
//         - read only propeties (set block is not required)
//         - read-write properties (both set and get blocks are implemented)


class Person {
    
    // stored properties
    var firstName: String?
    var lastName: String?
    var address: String?
    var age: Int?
    
    // computed properties
    var fullName: String {
        get {
            // used to return the value of property
            return "\(firstName!) \(lastName!)"
        }
        
        set {
            // used to set the value of the property
            // print("value = \(newValue)")
            let parts = newValue.split(separator: " ")
            print("parts = \(parts)")
            
            // get the values and store them in stored properties
            self.firstName = String(parts[0])
            self.lastName = String(parts[1])
        }
    }

    // initiailizer
    init(firstName: String, lastName: String, address: String, age: Int) {
        self.firstName = firstName
        self.lastName = lastName
        self.address = address
        self.age = age
    }
    
    /*
    func fullName() -> String {
        return "\(firstName!) \(lastName!)"
    }
    */
}

let person1 = Person(firstName: "steve", lastName: "jobs", address: "usa", age: 58)

// using property to get the data
//print("first name = \(person1.firstName!)")
//print("last name = \(person1.lastName!)")
//print("address = \(person1.address!)")
//print("age = \(person1.age!)")

// this will call the get block of fullName computed property
print("full name = \(person1.fullName)")

// will invoke the get block of fullName computed property
person1.fullName = "john doe"
print("full name = \(person1.fullName)")


// create a struct named as Square with side as stored property and area as computed property
struct Square {
    // stored property
    var side: Int
    
    // computed property
    var area: Int {
        get { return side * side }
    }
}

//let square = Square(side: 5)
//print("side = \(square.side), area = \(square.area)")

class Circle {
    // stored property
    var radius: Int?
    
    // computed property
    var area: Float {
        get { return 3.14 * Float((radius! * radius!)) }
    }
    
    // initializer
    init(radius: Int) {
        self.radius = radius
    }
}

//let cirlce = Circle(radius: 5)
//print("radius = \(cirlce.radius!), area = \(cirlce.area)")



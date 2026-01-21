//
//  main.swift
//  Project2
//
//  Created by Amit Kulkarni on 02/01/25.
//

import Foundation

// inheritance
// - also known as is-a relationship
// - a (parent) class shares the properties and methods with another (child) class
// - types
//   - single inheritance
//     - there is one parent and one child class
//   - multilevel inheritance
//   - hiearchical inheritance
//   - hybrid inheritance
//   - multiple inheritance: is not supported in Swift

// single
// - a Student is-a Person

// parent class
// - also known as super class or base class
class Person {
    var name: String?
    var age: Int?
}

// child class
// - also known as subclass or derived class
// class Student is derived from Person class
class Student: Person {
    var rollNumber: Int?
}


// object of Person
//let person = Person()
//person.name = "person1"
//person.age = 20
//print("name = \(person.name!), age = \(person.age!)")

// object of Student class
//let student = Student()
//student.name = "student1"
//student.age = 25
//student.rollNumber = 1234
//print("name = \(student.name!), age = \(student.age!), rollNumber = \(student.rollNumber!)")


class Animal {
    var sound: String?
    var noOfLegs: Int?
    
    init(sound: String, noOfLegs: Int) {
        self.noOfLegs = noOfLegs
        self.sound = sound
    }
}

class Cat: Animal {
    var name: String?
    
    init(name: String) {
        // calling super class (Animal) initializer
        // Java: super("meow", 4);
        super.init(sound: "meow", noOfLegs: 4)
        self.name = name
    }
}

//let cat = Cat(name: "cat1")
//print("name = \(cat.name!), sound = \(cat.sound!), noOfLegs = \(cat.noOfLegs!)")

class Vehicle {
    var color: String?
    var noOfWheels: Int?
    
    init(color: String, noOfWheels: Int) {
        self.color = color
        self.noOfWheels = noOfWheels
    }
}

class Car: Vehicle {
    var model: String?
    var company: String?
    
    init(model: String, company: String, color: String) {
        // call the super class (Vehicle) init method
        super.init(color: color, noOfWheels: 4)
        
        // set the rest of the properties to the Car class
        self.model = model
        self.company = company
    }
    
    func printDetails() {
        print("model = \(model!), company = \(company!), color = \(color!), noOfWheels = \(noOfWheels!)")
    }
}

let car = Car(model: "x5", company: "BMW", color: "white")
car.printDetails( )

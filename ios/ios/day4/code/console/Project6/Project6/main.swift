//
//  main.swift
//  Project6
//
//  Created by Amit Kulkarni on 02/01/25.
//

import Foundation

// polymorphism
// - one entity having mulitple forms
// - types
//   - static
//     - also known as compile time polymorphism
//     - function or method overloading
//     - multiple functions having same name with
//       - different number of parameters
//       - different type of parameters
//       - different sequence of parameters
//   - dynamic
//     - also known as runtime polymorphism
//      - method overriding
//      - use keyword "override" while overriding the method
//      - the child class will declare the method with same siguature as that of the parent class with override keyword


// multiple functions having same name with
// different sequence of parameters
func function1(param1: Int, param2: String) {}
func function1(param1: String, param2: Int) {}

// multiple functions having same name with
// different type of parameters
func function2(param1: Int, param2: Int) {}
func function2(param1: String, param2: String) {}

// multiple functions having same name with
// different no of parameters
func function3(param1: Int) {}
func function3(param1: Int, parm2: Int) {}


// method overriding

class Shape {
    var name: String?
    
    init(name: String) {
        self.name = name
    }
    
    // empty method
    func calculateArea() {}
}

class Circle: Shape {
    var radius: Double?
    
    init(radius: Double) {
        self.radius = radius
        super.init(name: "Circle")
    }
    
    override func calculateArea() {
        print("Area of Circle: \(3.14 * radius! * radius!)")
    }
}


class Rectangle: Shape {
    var length: Double?
    var width: Double?
    
    init(length: Double, width: Double) {
        super.init(name: "Rectangle")
        self.length = length
        self.length = width
    }
    
    override func calculateArea() {
        print("Area of Rectanlge: \(length! * width!)")
    }
}


let shape = Shape(name: "test")

// the method will get called from Shape class
shape.calculateArea()


let circle = Circle(radius: 10)

// the method gets called from Circle
circle.calculateArea()


let rectangle = Rectangle(length: 10, width: 20)

// the method gets called from Rectangle class
rectangle.calculateArea()

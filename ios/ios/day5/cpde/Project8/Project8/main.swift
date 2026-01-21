//
//  main.swift
//  Project8
//
//  Created by Amit Kulkarni on 03/01/25.
//

import Foundation

// protocol
// - similar to the interface in Java
// - collection of function declarations
// - set of rules
// - terminology
//   - in Java, interface is implemented
//   - in swift, protocol is conformed

protocol Shape {
    func draw()
    func erase()
}

// Circle is conforming to the Shape protocol
class Circle: Shape {
    func draw() {
        print("Circle drawn")
    }
    
    func erase() {
        print("Circle erased")
    }
    
    func move() {
        print("Circle moved")
    }
}

// create an object of circle using protocol reference
let circle: Shape = Circle()
circle.draw()
circle.erase()

// since the reference is of type Shape which does not have move() method
// move() method can not be called on circle reference
//circle.move()

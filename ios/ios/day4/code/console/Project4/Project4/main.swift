//
//  main.swift
//  Project4
//
//  Created by Amit Kulkarni on 02/01/25.
//

import Foundation

// hiearchical inheritance
// - one parent having multiple child classes
// - e.g. Person -> Student, Player, Employee
// - e.g. Shape -> Square, Rectangle, Circle
// - e.g. Vehicle -> Car, Bike

class Shape {
    var name: String?
    
    init(name: String) {
        self.name = name
    }
}

class Square: Shape {
    var side: Double?
    
    init(side: Double) {
        super.init(name: "Square")
        self.side = side
    }
}

class Rectangle: Shape {
    var length: Double?
    var width: Double?
    
    init(length: Double, width: Double) {
        super.init(name: "Rectangle")
        self.length = length
        self.width = width
    }
}

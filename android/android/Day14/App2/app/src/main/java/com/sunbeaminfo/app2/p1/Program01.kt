package com.sunbeaminfo.app2.p1

import kotlin.math.E

class Employee(
    // properties
    var id:Int,
    var name:String,
    var salary:Double
){
    fun displayEmployee(){
        println("id - $id")
        println("name - $name")
        println("salary - $salary")
    }
}

fun main() {
    val e1 = Employee(1,"Anil",10000.0);
    e1.displayEmployee()

    e1.salary = 15000.0
    println("Changed salary of e1 = ${e1.salary}")

    var e2 = Employee(2,"Mukesh",20000.0)
    e2.displayEmployee()

    //e1 = Employee(3,"Ramesh",30000.0)
    e2 = Employee(3,"Ramesh",30000.0)
    e2.displayEmployee()
}
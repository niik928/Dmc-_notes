package com.sunbeaminfo.app2.p2

class Employee(var id:Int,var name:String,var salary:Double) // primary constructors
{
    // secondary constructors
    constructor():this(1,"",0.0){}

    fun displayEmployee(){
        println("id - $id")
        println("name - $name")
        println("salary - $salary")
    }

    override fun toString(): String = "$id - $name - $salary"

}

fun main() {
    val e1 = Employee(1,"Anil",10000.0)
    val e2 = Employee()

    println("e1 = $e1")
    println("e2 = $e2")

}
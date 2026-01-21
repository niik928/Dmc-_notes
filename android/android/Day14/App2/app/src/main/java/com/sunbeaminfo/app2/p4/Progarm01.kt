package com.sunbeaminfo.app2.p4

class Employee
{
    var id:Int = 0
    var name:String=""
    var salary:Double=0.0

    constructor(id:Int,name:String,salary:Double){
        this.id =id
        this.name = name
        this.salary=salary
    }

    constructor()

    override fun toString(): String = "$id - $name - $salary"

}

fun main() {
    val e1 = Employee(1,"Anil",10000.0)
    val e2 = Employee()
    println("e1 = $e1")
    println("e2 = $e2")
}
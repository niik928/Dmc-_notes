package com.sunbeaminfo.app2.p3

class Employee(id:Int,name:String,salary:Double)
{
    var id:Int = id
    var name:String = name

    var salary:Double=salary
        set(value) {
            println("Salary Setter called")
            field=value
        }
        get() {
            println("Salary Getter called")
            return field
        }

    constructor():this(0,"",0.0)

    override fun toString(): String = "$id - $name - $salary"

}

fun main() {
    val e1 = Employee(1,"Anil",10000.0)
    val e2 = Employee()
    println("e1 = $e1")
    println("e2 = $e2")

    e1.salary = 15000.0
    println("e1.salary = ${e1.salary}")



}
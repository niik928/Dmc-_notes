package com.sunbeaminfo.app2.p5

data class Employee(var id:Int,var name:String,var salary:Double)

fun main() {
    val e1 = Employee(1,"Anil",10000.0)
    val e2 = Employee(2,"Mukesh",20000.0)
    val (id,name,salary) = e1
    println("e1 = ${e1.id} - ${e1.name} - ${e1.salary}")
    println("e1 = $id - $name - $salary")

    val(eid,ename) = e2
    println("e2 = $eid - $ename")
}
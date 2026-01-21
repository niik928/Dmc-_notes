package com.sunbeaminfo.app2.p6

open class Person{
    var name:String=""

    open fun display(){
        println("name = $name")
    }
}
class Employee : Person() {
    var id:Int = 0
    var salary:Double = 0.0

    override fun display(){
        println("id = $id")
        super.display()
        println("salary = $salary")
    }

}

fun main() {


}
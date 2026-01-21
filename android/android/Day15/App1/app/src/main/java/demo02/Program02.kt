package demo02

// Properties
// Primary Constructor
class Employee(var empid:Int, var name:String?, var salary:Double){
    // secondary constructor
    constructor():this(0,null,0.0)

    override fun toString(): String = "$empid - $name - $salary"
}

fun main() {
    var e1 = Employee(1,"Anil",10000.0)
    println("e1 = $e1")
    var e2 = Employee(2,"Mukesh",20000.0)
    println("e2 = $e2")

    var e3 = Employee()
    println("e3 = $e3")


}
package demo03

class Employee(empid:Int, name:String, salary:Double){
    var empid:Int = empid
    var name:String = name
    var salary:Double = salary

    constructor():this(0,"",0.0)

    override fun toString(): String {
        return "$empid - $name - $salary"
    }
}

fun main() {
   var e1 = Employee(1, "Anil",10000.0)
    println("e1 = $e1")

    var e2 = Employee()
    println("e2 = $e2")

}
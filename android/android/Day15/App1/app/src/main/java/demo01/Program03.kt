package demo01

fun greatestNumber(n1:Int,n2:Int){
    // TO-DO
}

fun checkEligibility(age:Int){
    //if(age>18) println("Can Vote") else println("Cannot Vote")
    val result = if(age>18) "Can Vote" else "Cannot Vote"
    println("Result = $result")
}

fun main() {
    checkEligibility(20)
}
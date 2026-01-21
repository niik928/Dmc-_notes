package demo01

// paramaters
// parameters of fun are of val type i.e we cannot  change the value
// of the parameter
fun add(n1:Int,n2:Int){
    //n1 = 100// NOt OK
    println("n1 = $n1")
    println("n2 = $n2")
}

fun div(n:Int,d:Int){
    println("Division = ${n/d}")
}

fun main() {
    add(10,20)
    div(d=2,n=10) // Named Arguments
}

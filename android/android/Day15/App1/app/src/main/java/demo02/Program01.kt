package demo02

fun main() {
    var n1:Int = 0
    println("n1 = $n1")

    // Nullable String reference
    var s1:String? = null
    //s1 = "sunbeam"
    println("s1 = $s1")
    println("S1 = ${s1?.uppercase()}")
    println("S1 = ${s1!!.uppercase()}")

}
package demo01

fun main() {
    for(i in 5 downTo 1 step 2)
        print("$i , ")
}

fun main2() {
    // range
    println("using range -> ")
    for(i in 1..10 step 2)
        print("$i , ")

    //until
    println()
    println("using until -> ")
    for(i in 1 until 10 step 3)
        print("$i , ")
}

fun main1() {
    // range
    println("using range -> ")
    for(i in 1..5)
        print("$i , ")

    //until
    println()
    println("using until -> ")
    for(i in 1 until 5)
        print("$i , ")
}
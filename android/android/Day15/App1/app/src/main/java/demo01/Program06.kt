package demo01

fun main() {
    val choice = 2
    when(choice){
        in 1..3 -> println("one two three")
        4-> println("four")
    }
}

fun main3() {
    val choice = 2
    val result = when(choice){
        1 -> "One"
        2-> "Two"
        3-> "Three"
        else -> "Choice not available"
    }
    println("Result = $result")
}
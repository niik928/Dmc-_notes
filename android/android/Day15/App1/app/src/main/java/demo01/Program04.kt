package demo01

fun square(n:Int):Int{
    val result = n * n
    return result
}

// Inline Functions
fun cube(n:Int) = n*n*n

fun main() {
    val sqr = square(5);
    println("Square = $sqr")

    val cub = cube(5);
    println("Cube = $cub")
}
package com.sunbeaminfo.app1

fun printHello(){
    println("Hello world")
}

fun add(n1:Int,n2:Int){
    println("$n1 + $n2 = ${n1 + n2}")
}

fun sub(n1:Int, n2:Int):Int{
    val result = n1-n2
    return result
}

fun mul(n1:Int, n2:Int):Int = n1*n2

fun printValues(v1:Int,v2:Double,v3:String){
    println("v1 - $v1")
    println("v2 - $v2")
    println("v3 - $v3")
}

fun main(){
    printValues(1,2.5,"sunbeam")
    printValues(v3="sunbeam",v1=2,v2=3.5) // named parameters
}

fun main1() {
    printHello()
    add(10,20)
    println("substraction = ${sub(20,10)}")
    println("multiplication = ${mul(5,7)}")
}
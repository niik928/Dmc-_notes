package com.sunbeaminfo.app1

fun main(){
   var age = 20

    var result = if(age>=18) "Person is Eligible for voting" else  "Person is NOT Eligible for voting"

    println("result = $result")

    var n1 = 10
    var n2 = 20

    var result2 = if(n1>n2)
        "n1 is greater than n2"
    else if(n2>n1)
        "n2 is greater than n1"
    else
        "n1 and n2 are equal"

    println("result2 = $result2")
}
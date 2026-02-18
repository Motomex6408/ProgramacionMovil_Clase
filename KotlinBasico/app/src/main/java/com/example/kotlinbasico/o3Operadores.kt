package com.example.kotlinbasico

fun main(){
    println("Operadores Elvis")

    var version: Int?=3
    println("La version de Android es: $version")
    version = null
    println("La version de Android es: $version")
    println("La version de Android es: ${version?:-1}")

    println("Operadores Aritmeticos")
    print("Ingresa el primer numero: ")
    val num=readln().toInt()
    print("Ingresa el segundo numero")
    var num2=readln().toInt()
    println("La suma es: ${num+num2}")

//    println("Operadores de incremento")
//    var x:Int = 10
//    var xmas =--x
//    var xmenos =x--
//    println(xmas)
    //println(xmenos)

    println("Operadores Booleanos")


    println("Operadores Logicos")
    var valor0=(1==1 || 1==5)
    println("or :$valor0")

    var valorY=(1==1 && 1==5)
    println("and: $valorY")

    val valorMenorIgualque=(1<=2)
    println("menor que: $valorMenorIgualque")





}//main
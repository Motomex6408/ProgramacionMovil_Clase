package com.example.kotlinbasico

fun main(){
    println("Bucles o Ciclos")
    println("Ciclo For:")
    for (i in 1..5)
        println(i)

    val nombre="Jose"
    for(i in 0..<nombre.length-1)
        println(nombre[i])

    for(letra in nombre)
        print(letra)
}//main
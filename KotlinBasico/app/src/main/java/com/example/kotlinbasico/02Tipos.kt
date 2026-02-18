package com.example.kotlinbasico

fun main(){

    //booleanas
    val soyPatepluma = true
    println("Soy patepluma? $soyPatepluma")

    println("Numeros enteros")
    var entero: Int = 120
    println("El valor de entero es $entero")

    val milisegundos: Long = 21_474_836_471L
    println("El valor de milisegundos es $milisegundos")

    println("Numeros Decimales")
    val pi:  Float=3.1416F
    println("El valor de pi es $pi")

    println("Cadena de caracteres")
    val nombre: String = "Carlos"
    println("El valor de nombre es $nombre")
    val casosEspaciales: String = "Hola, soy \\n\" Cralos"
    println(": $casosEspaciales")

    println("Concatenacion")
    print("Ingresa tu nombre: ")
    val nombreCompleto=readln()
    println("Hola $nombreCompleto")
    println("Hola "+nombreCompleto)

    println("NULABILIDAD")
    var sobreNombre: String?= null
    sobreNombre="Macaco"
    println("La longitud de la variable sobreNombre es ${sobreNombre!!.length}")
    sobreNombre=null
    println("La longitud de la variable sobreNombre es ${sobreNombre?.length}")



    //val noSoyPatepluma = false


}//main
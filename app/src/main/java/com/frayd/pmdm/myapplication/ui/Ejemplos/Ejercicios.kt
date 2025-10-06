package com.frayd.pmdm.myapplication.ui.Ejemplos

import androidx.compose.ui.text.toUpperCase

fun main(){
    //ejercicio1
    val lista :List<Int> = listOf(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,7,18,19,20)
    val pares = lista.filter { it % 2 == 0 } //lamda para filtrar pares
    println("numeros pares:  $pares")
    println("numeros: $lista")
    //ejercicio1b

    val nombres :List<String> = listOf("hugo","javier","pablo","hector","ruben")
    val edades :List<Int> = listOf(18,15,19,10,20)


    if (edades.isNotEmpty() || edades.isNotEmpty()){
        edades.count(){it >=18}
        println(nombres + edades)
    }

    //ejercicio2

    val nombres2 :List<String> = listOf("hugo","javier","pablo","hector","ruben")

        .map {it.toUpperCase()};
    println("modificada" + nombres2)
    //Ejercicio3


    val areaRectagulo: (Int,Int) -> Int ={base, altura -> base *altura}

    val areaCirculo:(Double,Int) -> Int ={pi,radio -> (pi *radio).toInt() }
    val areaCuadrado: (Int,Int) ->Int ={lado ,lado2 -> lado*lado2}



}

fun circulo(r: Double, lambda:(Double) -> Double): Double{
    val area: Double = 3.14*(r*r)
    return lambda(area)}
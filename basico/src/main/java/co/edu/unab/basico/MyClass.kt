package co.edu.unab.basico

import kotlin.compareTo
import kotlin.random.Random

fun main() {

        println("** KOTLIN ***")
        //var name: String? = null
        //name = "Fabian"
        val age  = Random.nextInt(10,55)
        val name = "Fabian Suarez"
        val height = 1.86;
        val isLogin = Random.nextBoolean();
        var message = "Soy $name y tengo $age años";
        if (age >= 18){
            message += " y soy mayor de edad"
        }else{
            message += " y soy menor de edad"
        }
        println(message)
        //listas
        val productName = listOf("Pc", "Teclado")
        var productPrice = listOf(1000000, 50000)
        //mapas
        var userInfo = mutableMapOf<String, Any>(
            "name" to "Fabian",
            "age" to 23,
            "heigth" to 1.86,
            "isLogin" to true
        )
        println(printUserInfo(
            name = userInfo["name"] as String,
            age = userInfo["age"] as Int,
            heigth = userInfo["heigth"] as Double,
            isLogin = userInfo["isLogin"] as Boolean
        ))
        var habbies = mutableListOf("Programar", "Leer", "Jugar")


    }
fun heigthDescription(heigth: Double): String {
    when {
        heigth < 1.5 -> return " es bajo"
        heigth < 1.5 -> return " es bajo"
        else -> " soy alto"
    }
    return " "
}
fun printUserInfo(name: String, age: Int, heigth: Double, isLogin: Boolean): String {
    var message = "Soy $name y tengo $age años";
    if (age >= 18){
        message += " y soy mayor de edad"
    }else{
        message += " y soy menor de edad"
    }
    return message + heigthDescription(1.5)
    //return message
}


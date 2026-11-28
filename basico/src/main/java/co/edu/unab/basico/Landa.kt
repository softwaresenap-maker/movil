package co.edu.unab.basico

fun main(){
    val myLanda : ()-> Unit = {
        println("Codigo 1")
        println("Codigo 2")
        println("Codigo 3")
        println("Codigo 4")
    }
    //myLanda()
    val mylambitaSuma: (Int, Int)->Int = {a,b -> a+b}
    println(mylambitaSuma(5,7))
}

/*fun operarNumeros(a:Int, b:Int, lambda: (Int, Int)->Int): Int{
    //return lambda(a+b)
}*/

fun myCode(){
    println("Codigo 1")
    println("Codigo 2")
    println("Codigo 3")
    println("Codigo 4")
}

fun suma(a:Int, b:Int):Int{
    return a+b
}
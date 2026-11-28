package co.edu.unab.basico

fun main(){
    Button(content = {
        Column(content = {
            Text(text = "Guardar")
            Text(text = "Hola Mundo")
        })
    })
    Text(text = "Guardar")
}

fun Text(text: String){
    println("text: $text")
}

fun Column(content: ()->Unit){
    println("Inicio Boton")
    content()
    println("Fin Boton")
}

fun Button(content: ()->Unit){
    println("Inicio Boton")
    content()
    println("Fin Boton")
}
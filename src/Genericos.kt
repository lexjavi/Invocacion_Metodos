fun <T> nombreFuncion(dato1:T,dato2:T) = println("$dato1 $dato2")
fun <T> retornarPura(dato:T):T{
    return dato
}
fun <T> obtenerPrimerElemento(lista: List<T>):T? = lista.firstOrNull() // especificas que vas a volver un dato cualesquiera
// Especificar la operación que se va a realizar
//Identificar que tipos de datos van a usarse

//funcion para intercambiar dos valores de una lista
fun <T> intercambiarElementos(lista: MutableList<T>,posicion1:Int,posicion2:Int){
    val temporal = lista[posicion1]
    lista[posicion1] = lista[posicion2]
    lista[posicion2] = temporal
}
fun <T> compararElemento(valor1:T,valor2:T):Boolean{
    return valor1 == valor2
}
//comparaciones sin importar el tipo de dato
fun <T: Comparable<T>>  obtenerMayor(dato1:T,dato2:T):T{
    return if(dato1.compareTo(dato2)>0) dato1 else dato2
}
//generico exclusivo para numkeros
fun <T:Number> obtenerMayorNumeros(dato1:T,dato2:T):T{
    return dato1*dato2
}
fun main(){
    nombreFuncion(2,3)
    nombreFuncion("Hola","Mundo")
    val numero = retornarPura<Int>(10)
    val palabra = retornarPura("Hola")
    val numeros = listOf(1,2,3,4,5)
    val numeros1 = mutableListOf(1,2,3,4,5)
    val palabras = listOf("perro","gato","vaaca")
    println(obtenerPrimerElemento(numeros))
    println(obtenerPrimerElemento(palabras))
    println(numeros1)
    intercambiarElementos(numeros1,2,3)
    println(numeros1)
    println(compararElemento("gato","Gato"))
    println(obtenerMayor(4,7))
    println(obtenerMayor("pro","gato"))

}
class Caja<T>(val contenido: T){
    fun obtener():T{
        return contenido
    }
}
fun <T> describir(caja: Caja<T>):String{
    return "Contenido: ${caja.obtener()}"
}

//Clase genérica
class Contenedor<T>(val elementos: List<T>){
    //tradicional
    fun calcularCantidad():Int = elementos.size
    //tradicional que retorna generico
    fun obtenerPrimero():T? = elementos.firstOrNull()
    //
    fun obtenerUltimo():T? = elementos.lastOrNull()
    //tradicional
    fun determinarVacio():Boolean = elementos.isEmpty()
}
//funcion generica que reciba un elemento y una función de transformación (Orden superior), convertir elementos
fun <T,R> convertirElementos(valor: T,operacion:(T)->R): R{
    return operacion(valor)
}  //retorna un generico

//crear una clase generica repositorio que permita almacenar y recopilar elementos de cualquier tipo
//Generar 4 funciones,
//Devolver todos los elementos almacenados en la coleccion
//Reciba una condicion y devuelva los elementos que la cumplen
//Contar los elementos que cumplan una condicion
//Devuelve una nueva instancia del repositorio con el nuevo añadido, sin modificar la colección original
class Repositorio<T>(val elementos:List<T>){
    fun devolverTodos():List<T> = elementos
    fun devolverCondicion(condicion:(T)->Boolean): List<T> = elementos.filter(condicion)
    fun contarCondicion(condicion:(T)->Boolean):Int = elementos.filter(condicion).count()
    fun añadirNuevo(elemento:T): Repositorio<T> = Repositorio(elementos + elemento)

}
fun main(){
    val caja1 = Caja(38)
    val caja2 = Caja("Hola mundo")
    val caja3 = Caja(true)
    println(describir(caja1))
    println(describir(caja2))
    println(describir(caja3))
    val numeros = Contenedor(listOf(1,2,3,4,5))

    val vocales = Contenedor(listOf('a','b','c','d','e'))
    println(numeros.calcularCantidad())
    println(numeros.obtenerPrimero())
    println(numeros.obtenerUltimo())
    println(numeros.determinarVacio())
    println(vocales.calcularCantidad())
    println(vocales.determinarVacio())
    println(vocales.obtenerPrimero())
    println(vocales.obtenerUltimo())
    val resultado = convertirElementos(25){it.toString()}
    println(resultado)
    //de cadaeno
    val resultado1 = convertirElementos("Hola Mundo"){it.length}
    println(resultado1)
    //de entero a decimal
    val resultado3 = convertirElementos(25){it.toDouble()}
    println(resultado3)
    val resultado4 = convertirElementos("Bienvenidos estudiantes"){"Hola $it"}
    println(resultado4)
    val algo = Repositorio(mutableListOf(1,2,3,4,5))

}
//colecciones
//estructuras que permiten almacenar y administar elementos dentro de una misma variable
//list Lista ordenada- listOf()
//set lista que no acepta duplicados setOf()
//map almacena pares (clave,valor) mapOf("clave" to valor )
//val numeros = listOf(1,2,3,4,5)
//val resultado = numeros.map{it*2}
//println(resultado)
//1 Filtrar y transformar: Dado una lista de numeros obtener los cuadrados de los numeros pares mayores a 5
//Ejemplo 2 Procesamiento de objetos
//Una universidad dispone de una lista de estudiantes. Se necesita:
//1. Seleccionar estduiantes mayores de edad
//2. Obtener sus nombres en mayusculas
//3. Odenarlos alfabeticamente
//Ejemplo 3 agrupamiento y procesamiento
//Lista de empleados de la cual se necesita aguparlos por departamento y obtener la cantidad de empleados de cada departamento.
data class Estudiante1(
    val nombre: String,
    val edad: Int,
    val carrera: String
)
data class Empleado(
    val nombre: String,
    val departamento: String,
    val salario: Double
)
fun main(){
    val numeros = listOf(20,43,15,17,18,90,73,11,10,23,67,41)
    val resultado = numeros.filter{it > 5}.filter {it % 2 ==0}.map{it * it}
    println(resultado)

    val estudiantes = listOf(
        Estudiante1("Carlos",20, "Computacion"),
        Estudiante1("Ana",17, "Sistemas"),
        Estudiante1("Pedro",22, "Computacion"),
        Estudiante1("María",19, "Mecánica"),
        Estudiante1("Jose",16, "Sistemas")

    )
    val resumen = estudiantes.filter{it.edad > 18}.map{it.nombre.uppercase()}.sorted()
    println(resumen)

    val empleados = listOf(
        Empleado("Alex","Ventas",475.00),
        Empleado("Ana","TI",1200.50),
        Empleado("Pedro","Ventas",570.00),
        Empleado("Maria","Ti",1250.00),
        Empleado("Jose","Ventas",570.45)
    )
    val empleadosPorDepartamento = empleados.groupBy { it.departamento }.mapValues {(_,lista)->lista.size  } //mapear
    println(empleadosPorDepartamento)
}
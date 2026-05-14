fun main() {
    // 1. Números (Arreglo con valores iniciales)
    val numeros = arrayOf(1, 2, 3, 4, 5)
    println("Primer número: ${numeros[0]}")

    // 2. Cadenas
    // Corregido: se cambió 'nombre' por 'nombres' para que coincida con el println
    val nombres = arrayOf("Ana", "Carlos", "Luis")
    println("Segundo nombre: ${nombres[1]}")

    // 3. Recorrer Arreglos
    val frutas = arrayOf("Manzana", "Pera", "Uva")
    println("\nLista de frutas:")
    for (fruta in frutas) {
        println("- $fruta")
    }

    // 4. Arreglo vacío o inicializado
    // CORRECCIÓN: Cambiamos el nombre a 'misNumerosVacios' para evitar el conflicto
    val misNumerosVacios = Array(5) { 0 }
    println("\nArreglo de ceros creado correctamente.")

    // 5. Matriz
    val matriz = arrayOf(
        arrayOf(1, 2),
        arrayOf(3, 4)
    )

    println("Elemento en matriz[1][0]: ${matriz[1][0]}")
}
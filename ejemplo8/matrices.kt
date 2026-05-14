import java.util.Scanner

fun main() {
    println("--- Suma de Matrices 3x3 ---")
    
    // Inicializamos las matrices de 3x3 con ceros
    val matriz1 = Array(3) { IntArray(3) }
    val matriz2 = Array(3) { IntArray(3) }

    // Llamada a las funciones
    leerMatriz(matriz1, 1)
    leerMatriz(matriz2, 2)
    
    val resultado = sumarMatrices(matriz1, matriz2)
    
    mostrarResultado(resultado)
}

// Función para leer los datos por teclado
fun leerMatriz(matriz: Array<IntArray>, numero: Int) {
    val sc = Scanner(System.`in`)
    println("\nIngrese los valores para la Matriz $numero:")
    for (i in 0..2) {
        for (j in 0..2) {
            print("Posición [$i][$j]: ")
            matriz[i][j] = sc.nextInt()
        }
    }
}

// Función para realizar el cálculo de la suma
fun sumarMatrices(m1: Array<IntArray>, m2: Array<IntArray>): Array<IntArray> {
    val suma = Array(3) { IntArray(3) }
    for (i in 0..2) {
        for (j in 0..2) {
            suma[i][j] = m1[i][j] + m2[i][j]
        }
    }
    return suma
}

// Función para imprimir la matriz resultante
fun mostrarResultado(matriz: Array<IntArray>) {
    println("\nLa matriz resultante de la suma es:")
    for (fila in matriz) {
        for (valor in fila) {
            print("$valor\t") // \t añade un espacio de tabulación
        }
        println() // Salto de línea al terminar la fila
    }
}
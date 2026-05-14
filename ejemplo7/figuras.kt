import kotlin.math.PI

// Nuevas funciones de cálculo
fun areaCirculo(radio: Double): Double {
    return PI * radio * radio
}

fun areaTrapecio(baseMayor: Double, baseMenor: Double, altura: Double): Double {
    return ((baseMayor + baseMenor) * altura) / 2
}

fun areaRombo(diagonalMayor: Double, diagonalMenor: Double): Double {
    return (diagonalMayor * diagonalMenor) / 2
}

fun areaCuadrado(lado: Double): Double {
    return lado * lado
}

fun main() {
    var opcion: Int

    do {
        println("\n----- MENÚ DE GEOMETRÍA -----")
        println("1. Área del círculo")
        println("2. Área del trapecio")
        println("3. Área del rombo")
        println("4. Área del cuadrado")
        println("5. Salir")
        print("Elige una opción: ")
        
        // Manejo básico de errores para evitar que el programa truene si no se ingresa un número
        opcion = readln().toIntOrNull() ?: 0

        when (opcion) {
            1 -> {
                print("Ingresa el radio del círculo: ")
                val radio = readln().toDouble()
                println("El área del círculo es: ${areaCirculo(radio)}")
            }

            2 -> {
                print("Ingresa la base mayor: ")
                val bMayor = readln().toDouble()
                print("Ingresa la base menor: ")
                val bMenor = readln().toDouble()
                print("Ingresa la altura: ")
                val altura = readln().toDouble()
                println("El área del trapecio es: ${areaTrapecio(bMayor, bMenor, altura)}")
            }

            3 -> {
                print("Ingresa la diagonal mayor: ")
                val dMayor = readln().toDouble()
                print("Ingresa la diagonal menor: ")
                val dMenor = readln().toDouble()
                println("El área del rombo es: ${areaRombo(dMayor, dMenor)}")
            }

            4 -> {
                print("Ingresa el lado del cuadrado: ")
                val lado = readln().toDouble()
                println("El área del cuadrado es: ${areaCuadrado(lado)}")
            }

            5 -> {
                println("Saliendo del sistema...")
            }

            else -> {
                println("Opción no válida, intenta de nuevo.")
            }
        }

    } while (opcion != 5)
}
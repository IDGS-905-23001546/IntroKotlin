fun main(parametro: Array<String>){
    print("Ingresa cooredenada x del punto:")
    val x = readln().toInt()
    print("Ingresa cooredenada y del punto:")
    val y = readln().toInt()
    when{
        x > 0 && y > 0 -> println("Primer cuadrante")
        x < 0 && y > 0 -> println("Segundo Cuadrante")
        x < 0 && y < 0 -> println("Tercer Cuadrante")
        x > 0 && y < 0 -> println("Cuarto Cuadrante")
        else -> println("El punto se encuentra en un eje")
    }
}
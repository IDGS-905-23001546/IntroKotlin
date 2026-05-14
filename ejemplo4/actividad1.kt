fun main(){
    var diametro:Double

    do{
        print("Ingresa el diametroen la tuberia:")
        diametro = readLine()!!.toDouble()

        if (diametro <= 0){
            println("Valor invalido, no se permiten valores negativos o 0.")
        }
    } while (diametro <= 0 )

    println("Diametro valido Ingresado: $diametro")

}
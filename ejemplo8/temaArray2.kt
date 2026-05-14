fun main(parametro: Array<String>){
    val alturas = FloatArray(5)
    var suma = 0f
    for(i in 0..alturas.size-1){
        print("Ingresa la altura:")
        alturas[i] = readln().toFloat()
        suma += alturas [1]
    }

    val promedio = suma / alturas.size
    println("Altura promedio: $promedio")
    var altos = 0
    var bajos = 0
    for(i in 0..alturas.size-1)
        if(alturas[i] > promedio)
            altos++
        else
            bajos++
    println("Cantidad de personas mas alta que el promedio: $altos")
    println("Cantidad de personas mas bajas que el promedio: $bajos")

}
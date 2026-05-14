fun main(){
    val llaveCorrecta = "1234"
    var intentos = 0 
    var acceso = false

    while(intentos < 3 ){
        print("Ingresa la clave de seguridad:")
        val clave = readLine()!!

        if (clave == llaveCorrecta){
            acceso = true
            break
        } else {
            intentos ++
            println("Clave incorrecta. Intentos fallidos: $intentos")
        }
    }
    if(acceso){
        println("Acceso concedido.")

    }else {
        println("Intentaste mas de 3 veces, el sistema se ha bloqueado.")
    }
}
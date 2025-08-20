
/*Este programa informa a los usuarios sobre la próxima oferta promocional de un artículo en particular. Tiene
una plantilla de cadenas, que se basa en la variable discountPercentage para el
porcentaje de descuento y la variable item para el artículo en oferta. Sin embargo,
existen errores de compilación en el código.
*/
fun main (){
    val DescuentoPorcentaje: Int = 0
    offer
    val item = "televisor"
    DescuentoPorcentaje = 20
    println ("la oferta que salio ahora es: $item y tiene un descuento de DescuentoPorcentaje%")
}



//4.plantillas de cadenas

fun main() {
    var discountPercentage = 20
    var offer: String = ""
    val item = "Google Chromecast"
    offer = "Sale - Up to $discountPercentage% discount on $item! Hurry up!"

    println("el total es: $offer")
}
//5.concatenacion de cadenas
//Este programa muestra una cantidad total de personas en una fiesta.
// Entre ellas, hay adultos y niños. La variable numberOfAdults
// contiene la cantidad de adultos en el grupo, y la variable numberOfKids, la cantidad de niños.

fun main () {
    var PersoAdultas = 20
    var PersonNiños = 10
    val total = PersoAdultas + PersonNiños
    println("el total de personas en la fiesta es:$total")
}
//6. formato de mensajes
//Este programa muestra el salario total que recibe un empleado este mes.
// El salario total se divide en dos partes: la variable baseSalary,
// que es lo que el empleado recibe todos los meses, y la variable bonusAmount,
// que es una bonificación adicional otorgada al empleado.

fun main (){
    var SalarioMensual = 800000
    var Bono = 50000
    val TotalSalario = 0
    println("el total del sario con el bono es:$TotalSalario")
}

//7.implemetacion de operaciones matematicas

fun main (){
    var Num1 = 7
    var Num2 = 6
    var Num3 = 9

    val Resul = suma (Num1 , Num3)
    val SegundResul = suma (Num2 , Num3)

    println("$Num1 + $Num3 = $Resul")
    println("$Num2 + $Num3 = $SegundResul")
}
fun suma (Num1 : Int, Num2 : Int,):Int {
    return Num1 + Num2
}
//8.parametros prederteminados

fun main() {
    val firstUserEmailId = "user_one@gmail.com"

    // The following line of code assumes that you named your parameter as emailId.
    // If you named it differently, feel free to update the name.
    println(displayAlertMessage(emailId = firstUserEmailId))
    println()

    val secondUserOperatingSystem = "Windows"
    val secondUserEmailId = "user_two@gmail.com"

    println(displayAlertMessage(secondUserOperatingSystem, secondUserEmailId))
    println()

    val thirdUserOperatingSystem = "Mac OS"
    val thirdUserEmailId = "user_three@gmail.com"

    println(displayAlertMessage(thirdUserOperatingSystem, thirdUserEmailId))
    println()
}

//9.podometro

fun main (){
    val pasos = 4000
    val CaloriQuemadas = Cuestonario (pasos)
    println("los $pasos, quemaron en calorias $CaloriQuemadas")
}
fun Cuestonario (NumPasos: Int ): Double {
    val CaloriasQuemadasPorPaso = 0.04
    val TotalCariasQuemadas = NumPasos * CaloriasQuemadasPorPaso
    return TotalCariasQuemadas
}

//boleano
fun main() {
    println("Have I spent more time using my phone today: ${compareTime(300, 250)}")
    println("Have I spent more time using my phone today: ${compareTime(300, 300)}")
    println("Have I spent more time using my phone today: ${compareTime(200, 220)}")
}

fun compareTime(timeSpentToday: Int, timeSpentYesterday: Int): Boolean {
    return timeSpentToday > timeSpentYesterday
}

//11. movimiento del codigo duplicado a una funcion

fun Datos (city : String,BajaTemperatura : Int, AltaTemperatura : Int, PosibilidadLluvia : Int ){
    println ("city: $city")
    println ("BajaTemperatura: $BajaTemperatura")
    println ("AltaTemperatura: $AltaTemperatura")
    println("posibilidad al llover: $PosibilidadLluvia%")
}
fun main (){
    Datos("ankara", 21, 30,20)
    Datos("tokio", 24, 28,10)
    Datos("cape town",20,26,5)
    Datos("guatemala",20,38,1)
}



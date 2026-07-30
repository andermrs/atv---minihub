//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    var valor:Int
    println("digite um valor de 0 a 7!!")
    valor = readLine()!!.toInt()



    when(valor){
        1 -> println("Domingo")
        2 -> println("Segunda-Feira")
        3 -> println("Terça-Feira")
        4 -> println("Quarta-Feira")
        5 -> println("Quinta-Feira")
        6 -> println("Sexta-Feira")
        7 -> println("Domingo")
        else -> println("Você é burrão mané")
    }


    var letra:String
    println("digite uma letra!!")
    letra = readLine()!!.toString()

    when(letra){
        "a" -> println("vogal")
        "e" -> println("vogal")
        "i" -> println("vogal")
        "o" -> println("vogal")
        "u" -> println("vogal")
        else -> println("consoante")
    }

    var nota1:Float
    println("Digite sua nota 1")
    nota1 = readLine()!!.toFloat()




}
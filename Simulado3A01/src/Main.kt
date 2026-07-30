//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Cafeteria(
    var marca: String,
    private var nivelAgua: Int = 0,
    var limiteAgua: Int = 1000
){
    fun abastecerAgua(){
        println("escolha a quantidade")
        var quantidade = readln().toInt()

        if (nivelAgua <= 1000)
        {
             println("Cafeteira cheia (1000ml)")
        }else{
            nivelAgua += quantidade
             println("Abastecimento realizado. Nível atual: $nivelAgua ml")
        }
    }

    fun fazerCafe(tamanho: Int){

       if (tamanho == 1 && nivelAgua >= 50 ){
           nivelAgua -= 50
           println ("Café pronto! seu nivel de água atual: $nivelAgua")
        }
       else if (tamanho == 2 && nivelAgua >= 100){
           nivelAgua -= 100
           println ("Café pronto! seu nivel de água atual: $nivelAgua")
       }
       else{
           nivelAgua += tamanho
            println("Água insuficiente ou opção inválida")
       }

    }
}


fun main() {
    val cafeteria1 = Cafeteria("Starbucks", 1000)

    do {
        println("Escolha uma opção \n1- Abastecer água \n2- Fazer café pequeno \n3- Fazer café grande \n4- Desligar")
        var opcao = readln().toInt()

        when (opcao) {
            1 -> cafeteria1.abastecerAgua()
            2 -> cafeteria1.fazerCafe(1)
            3 -> cafeteria1.fazerCafe(2)
            4 -> break
        }
    } while (opcao != 4)
}
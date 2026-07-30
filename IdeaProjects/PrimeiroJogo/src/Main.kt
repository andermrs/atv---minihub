//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

fun regras(tamanho: Int, tentativas: Int, exemplo:String):String {
    println("O jogo consiste em escrever uma palavra de $tamanho letras voce terá $tentativas, por exemplo voce terá que adivinhar uma palavra como $exemplo")

}

fun gerarSegredo(): String {
    return "ABCD"
}



fun respostaSegura():String = readlnOrNull() ?: error("Sua resposta é inapropriada")


fun acertou(segredo: String, chute: String):Boolean {
    if (chute == segredo){}
    return true
}



fun play(segredo: String, maxTentativas: Int, tamanhoDaPalavra: Int){
    do{
        println("Insira seu chute por favor, ele deve ter no minimo $tamanhoDaPalavra letras")
        var chute:String = respostaSegura()
    }while (!acertou(segredo, chute))
}


fun main() {
    val tamanhoDaPalavra: Int = 4
    val numeroTentativas: Int = 5
    val exemploSegredo: String = "VACA"
    regras(tamanhoDaPalavra, numeroTentativas, exemploSegredo)
    play(gerarSegredo(),numeroTentativas, tamanhoDaPalavra)
}
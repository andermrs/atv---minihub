//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//Implemetar depois a saudacao e as regras
fun saudacaoRegras(tamanho:Int, max:Int, exemplo:String):String = TODO()

//gerar aleatoriamente o segredo depois
fun gerarSegredo():String{
    return "ABCD"
}

fun respostaSegura():String = readlnOrNull() ?: error("Sua resposta é inapropriada")

fun acertou(segredo:String, chute:String):Boolean {
    if(chute == segredo){
        return true
    }
    else{
        return false
    }
}

fun playGames(segredo:String, max:Int, tamanho:Int){
    do{
        println("Por favor, insira seu chute. Ele deve ter $tamanho letras e tem no maximo $max tentativas")
        var chute:String = respostaSegura()
    }while(! acertou(segredo,chute))
}

fun parcialAcerto(segredo:String, chute:String):Int{
    val acertos = minOf(
        segredo.filter { it in chute }.length,
        chute.filter {it in segredo}.length
    )
    return acertos - exatoAcertos(segredo, chute)
}

fun exatoAcertos(segredo:String, chute:String):Int{
    return chute.filterIndexed{ indice, letra -> letra == segredo[indice]}.length
}

fun voceVenceu(tentativas: Int, maxTentativas: Int ): Boolean {
    if (maxTentativas < tentativas )
        return true
    else{
        return false
    }
}

fun vocePerdeu(tentativas: Int, maxTentativas: Int ): Boolean {
    if (maxTentativas > tentativas )
        return false
    else{
        return true
    }
}



/*
* Atividade para hoje
* Função estaAcerto() //Semana passada
* Função voceVenceu, retorna verdadeiro se maximoTentativas for menor que tentativas, e recebe estaAcerto(), tentativas:Inteiro, maximoDeTentativas:Inteiro
* Função vocePerdeu retorna falso se maximoTentativas for maior que tentativas, e recebe estaAcerto(), tentativas:Inteiro, maximoDeTentativas:Inteiro
* Função Mostrar Resultados, mostra quantos acerto parciais e de posição em texto legal
* Demais funções completas e comentadas
* */




fun main(){
    val tamanhoPalavra: Int = 4
    val maxTentativas:Int = 5
    val exemploSegredo:String = "VACA"
    saudacaoRegras(tamanhoPalavra,maxTentativas, exemploSegredo)
    playGames(gerarSegredo(),maxTentativas,tamanhoPalavra)
}
/*
 Projeto: Bulls and Cows (Mastermind)
 Objetivo: jogo de adivinhar a palavra oculta gerada pelo computador.
 O jogador tem um número limitado de tentativas para acertar.
*/


// Lê uma linha do console; se for nula, lança erro.
// Papel: garantir que sempre teremos uma String válida vinda do usuário.
fun lerLinhaSeguro(): String {

    // Dica: se for nulo, use error("...")
    return readlnOrNull() ?: error("Entrada inválida")
}


// Gera o texto com as regras do jogo.
// Papel: explicar ao usuário como o jogo funciona, usando parâmetros de configuração.
fun apresentarJogoRegras(tamanhoPalavra: Int, maximoTentativas: Int, exemploSegredo: String) {
    println(
        "  Bem-vindo ao Bulls and Cows!  \n Você deve adivinhar uma palavra secreta de $tamanhoPalavra letras. Você tem no máximo $maximoTentativas tentativas.  Bulls = letra certa na posição certa. Cows = letra certa na posição errada.   Exemplo de segredo: $exemploSegredo")



}

// Conta quantos acertos parciais existem (letras certas em posições erradas).
// Papel: dado o segredo e o chute, informar quantas letras existem em comum,
// descontando os acertos exatos.
fun contaAcertosParciais(segredo: String, palpite: String): Int {
    var comuns = 0
    for (c in palpite) {
        if (segredo.contains(c)) {
            comuns++
        }
    }
    return comuns - contaAcertosExatos(segredo, palpite)
}

// Conta quantos acertos completos existem (letra certa na posição certa).
// Papel: dado o segredo e o chute, retornar a quantidade de posições idênticas.
fun contaAcertosExatos(segredo: String, palpite: String): Int {
    var conta = 0
    for (i in segredo.indices) {
        if (segredo[i] == palpite[i]) {
            conta++
        }
    }
    return conta
}

// Gera uma palavra secreta aleatória com base no tamanho e no alfabeto.
// Papel: criar a combinação que o jogador tentará adivinhar.
fun gerarSegredo(tamanhoPalavra: Int, alfabeto: String): String {
    var palavra = ""
    repeat(tamanhoPalavra) {
        palavra += alfabeto.random()
    }
    return palavra
}

// Verifica se o jogador acertou completamente a palavra.
// Papel: determinar se o chute é igual ao segredo.
fun verificaJogada(segredo: String, palpite: String): Boolean = segredo == palpite

// Verifica se a entrada do usuário é válida (tamanho correto e letras do alfabeto).
// Papel: evitar erros no jogo e orientar o usuário a digitar corretamente.
fun entradaCorreta(entrada: String, tamanhoPalavra: Int, alfabeto: String): Boolean {
    if (entrada.length != tamanhoPalavra) {
        println("O tamanho do palpite deve ser $tamanhoPalavra caracteres! Tente novamente!")
        return false
    }
    if (!entrada.all { it in alfabeto }) {
        println("Todos os caracteres do palpite devem fazer parte do alfabeto $alfabeto! Tente novamente!")
        return false
    }
    return true
}

// Lê a entrada do usuário repetidamente até que seja válida.
// Papel: encapsular o laço de leitura + validação, retornando um chute válido.
fun entradaSegura(tamanhoPalavra: Int, alfabeto: String): String {
    var entrada: String
    do {
        println("Digite um palpite com $tamanhoPalavra letras usando apenas $alfabeto")
        entrada = lerLinhaSeguro()
    } while (!entradaCorreta(entrada, tamanhoPalavra, alfabeto))
    return entrada
}

// Imprime o resultado de uma rodada: acertos completos e parciais.
// Papel: dar feedback claro ao jogador após cada tentativa.
fun mostrarResultados(segredo: String, palpite: String) {
    val acertosExatos = contaAcertosExatos(segredo, palpite)
    val acertosParciais = contaAcertosParciais(segredo, palpite)
    println("Bulls: $acertosExatos | Cows: $acertosParciais")
}

// Verifica se o jogador ganhou (acertou dentro do limite de tentativas).
// Papel: encapsular a regra de vitória.
fun venceu(jogada: Boolean, tentativas: Int, maximoTentativas: Int): Boolean =
    jogada && tentativas <= maximoTentativas

// Verifica se o jogador perdeu (não acertou e excedeu o limite de tentativas).
// Papel: encapsular a regra de derrota.
fun perdeu(jogada: Boolean, tentativas: Int, maximoTentativas: Int): Boolean =
    !jogada && tentativas >= maximoTentativas

// Loop principal do jogo.
// Papel: controlar o fluxo de tentativas, ler chutes, exibir resultados e encerrar por vitória ou derrota.
fun playGame(secret: String, tamanhoPalavra: Int, maximoTentativas: Int, alfabeto: String) {
    var tentativas = 0
    var jogada: Boolean
    var palpite: String
    val segredo = secret

    do {
        println("Digite seu palpite de $tamanhoPalavra letras.")
        palpite = entradaSegura(tamanhoPalavra, alfabeto)
        mostrarResultados(segredo, palpite)
        jogada = verificaJogada(segredo, palpite)
        tentativas++

        if (perdeu(jogada, tentativas, maximoTentativas)) {
            println("Você perdeu! O segredo era $segredo")
            break
        } else if (venceu(jogada, tentativas, maximoTentativas)) {
            println("Parabéns! Você venceu!")
        }
    } while (!jogada)
}

// Função principal.
// Papel: configurar parâmetros do jogo, exibir regras e iniciar a partida.
fun main() {
    val tamanhoPalavra = 4
    val maximoTentativas = 3
    val exemploSegredo = "ACEB"
    val alfabeto = "ABCDEFGH"

    println(apresentarJogoRegras(tamanhoPalavra, maximoTentativas, exemploSegredo))
    playGame(gerarSegredo(tamanhoPalavra, alfabeto), tamanhoPalavra, maximoTentativas, alfabeto)
}
open class Post4(val autor: String, var visualizacoes: Int) {
    // TODO: Crie um método 'calcularRelevancia()' que retorna um Int
    // No post comum, a relevância é igual ao número de visualizações.
    open fun calcularRelevancia(): Int = visualizacoes
}

class PostPatrocinado(autor: String, visualizacoes: Int, val investimento: Int) : Post4(autor, visualizacoes) {
    override fun calcularRelevancia() {
        val relevancia = visualizacoes + (investimento * 2)
    }
    // A relevância do patrocinado é: visualizacoes + (investimento * 2)
}

fun main() {
    val p1 = Post4("User1", 100)
    val p2 = PostPatrocinado("EmpresaX", 100, 50)

    println("Relevância P1: ${p1.calcularRelevancia()}") // Esperado: 100
    println("Relevância P2: ${p2.calcularRelevancia()}") // Esperado: 200
}

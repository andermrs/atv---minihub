// QUESTÃO 1 ---------------------------
open class Post(val autor: String) {
    // TODO: Torne a variável 'curtidas' privada para escrita, mas pública para leitura
    // TODO: Crie uma função 'curtir()' que adicione 1 ao total
    var curtidas: Int = 0
        private set
    open fun curtir(){
        curtidas++
    }
}

fun main() {
    val meuPost = Post("Professor_Kotlin")
    meuPost.curtir()
    // meuPost.curtidas = -10 // Isso não deve ser possível compilar!
    println("Post de ${meuPost.autor} tem ${meuPost.curtidas} curtidas.")
}


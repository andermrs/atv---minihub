open class Post(val autor: String) {
    open fun formatarParaFeed(): String {
        return "Post genérico de $autor"
    }
}

class PostTexto(autor: String, val mensagem: String) : Post(autor) {
    override fun formatarParaFeed(): String{
        return "Texto $mensagem de $autor"
    }
}

class PostFoto(autor: String, val filtro: String) : Post(autor) {
    override fun formatarParaFeed(): String{
        return "foto com $filtro - por $autor"
    }
}

fun main() {
    val listaFeed: List<Post> = listOf(
        PostTexto("João", "Olá mundo!"),
        PostFoto("Maria", "Sépia")
    )

    for (p in listaFeed) {
        println(p.formatarParaFeed())
    }
}

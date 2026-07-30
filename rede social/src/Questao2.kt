

open class Post2(val autor: String, val timestamp: Long){

}



class PostVideo(autor: String, idVideo: Int, val urlVideo: String, val duracaoSegundos:Int): Post2(autor, System.currentTimeMillis()){

}

fun main() {
    val video = PostVideo("Dev_Mobile", 1672531200, "[https://video.mp4](https://video.mp4)", 60)
    println("Vídeo postado por: ${video.autor}")
}

class Produto(
    var nome: String,
    var preco: Double
)


class ItemPedido(
    val produto:Produto,
    var qtdInicial:Int
){

    fun adicionarUnidades(){
        qtdInicial++
    }

}

class Pedido(
    val itens:ItemPedido,
    var adicionarItem:ItemPedido
){
    fun totalBruto(): Double {
        var total = Ite

        return total
    }
}


fun main() {


    val _produto = Produto("pizza", 80.00)

    val _itemPedido = ItemPedido(_produto, 1)
    _itemPedido.adicionarUnidades()

}
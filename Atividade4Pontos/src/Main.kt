import kotlin.random.Random

abstract class RoboBase(val id: String) {
    private var nivelDesgaste: Double = 0.0
    private val limiteSeguro = 0.7

    abstract fun prepararPedido(item: String): String

    protected fun incrementarDesgaste(valor: Double) {
        nivelDesgaste += valor
        if (nivelDesgaste > 1.0) nivelDesgaste = 1.0
    }

    fun realizarManutencao() {
        println("Robô $id em manutenção... (consumindo tempo do restaurante)")
        Thread.sleep(500)
        nivelDesgaste = 0.0
        println("Robô $id pronto novamente!")
    }

    protected fun calcularRiscoFalha(): Boolean {
        val chance = if (nivelDesgaste <= limiteSeguro) {
            nivelDesgaste
        } else {
            nivelDesgaste * nivelDesgaste
        }
        return Random.nextDouble() < chance
    }

    fun getStatus() = "Robô $id | Desgaste: ${"%.2f".format(nivelDesgaste * 100)}%"
}

class RoboFritadeira(id: String) : RoboBase(id) {
    override fun prepararPedido(item: String): String {
        incrementarDesgaste(0.25)

        return if (calcularRiscoFalha()) {
            if (Random.nextBoolean()) {
                "Falha Parcial ao fritar $item"
            } else {
                "Erro Crítico ao fritar $item"
            }
        } else {
            "Sucesso ao fritar $item"
        }
    }
}

class RoboMontagem(id: String) : RoboBase(id) {
    override fun prepararPedido(item: String): String {
        incrementarDesgaste(0.1)

        return if (calcularRiscoFalha()) {
            "Falha Parcial ao montar $item"
        } else {
            "Sucesso ao montar $item"
        }
    }
}

fun main() {
    val robo1 = RoboFritadeira("F1")
    val robo2 = RoboMontagem("M1")

    val pedidos = listOf("Batata", "Hamburguer", "Nuggets", "Combo")

    for (pedido in pedidos) {
        println(robo1.prepararPedido(pedido))
        println(robo1.getStatus())

        println(robo2.prepararPedido(pedido))
        println(robo2.getStatus())

        println("----------------------")

        if (Random.nextDouble() > 0.6) {
            robo1.realizarManutencao()
            robo2.realizarManutencao()
        }
    }
}
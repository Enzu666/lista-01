import model.ContaBancaria
import model.Gerente
import kotlin.reflect.typeOf

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //batataQuente();
    println(newListaImpare(listOf(1, 2, 3, 4, 5, 6, 7, 8, 9)))
    println(somaPreco(listOf(20, 20, 20, 7)))
    println(mediaIdade(listOf(1, 18, 20, 22, 2, 55)))
    objetoPessoa(mapOf("nome" to "Maria", "idade" to "25", "cidade" to "São Paulo"))
    println(acharProdutoCaro())
    val contaBancaria = ContaBancaria()
    contaBancaria.depositar(1000.0)
    contaBancaria.saca(100.0)
    println(contaBancaria.visualizar())

    val funcionarioGerente = Gerente()
    print(funcionarioGerente.salario)

}

fun batataQuente() {
    val listaNumeros = (1..100).toList()

    for (item in listaNumeros) {
        println("----------------------------------")
        println(item)
        if (item % 3 == 0 && item % 5 == 0) {
            println("BatataQuente")
        } else if (item % 5 == 0) {
            println("Quente")
        } else if (item % 3 == 0) {
            println("Batata")
        }
    }
}

fun newListaImpare(lista: List<Int>): List<Int> {
    return lista.filter { it % 2 == 1 }
}

fun somaPreco(precos: List<Int>): Int {
    return precos.reduce { soma, preco -> soma + preco }
}

fun mediaIdade(idades: List<Int>): Int {
    var somaIdades = 0
    var contadorMaiores = 0
    for (idade in idades) {
        if (idade >= 18) {
            somaIdades += idade
            contadorMaiores++
        }
    }
    return if (contadorMaiores > 0) somaIdades / contadorMaiores else 0
}

fun objetoPessoa(dadosPessoa: Map<String, String>) {
    val nome = dadosPessoa["nome"]
    val idade = dadosPessoa["idade"]
    val cidade = dadosPessoa["cidade"]

    println("$nome tem $idade anos e mora em $cidade")
}

fun acharProdutoCaro(): Int {
    val listaProdutos = listOf(
        mapOf("nome" to "Marreta", "preco" to 25),
        mapOf("nome" to "mouse", "preco" to 100),
        mapOf("nome" to "teclado", "preco" to 125),
        mapOf("nome" to "faca", "preco" to 15),
    )

    var valorMaximo = 0

    for (produto in listaProdutos) {
        val preco = produto["preco"] as Int
        if (preco > valorMaximo) {
            valorMaximo = preco
        }
    }

    return valorMaximo
}

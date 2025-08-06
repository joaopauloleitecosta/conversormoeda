package org.example

import java.util.*

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val scanner = Scanner(System.`in`)

    println("=== Conversor de Moeda ===")
    println("Digite o valor em Reais (BRL):")
    val valorBRL = scanner.nextDouble()

    println("Escolha a moeda para conversão:")
    println("1 - Dólar (USR)")
    println("2 - Euro (EUR)")
    println("3 - Libra Estelina (GBP)")
    print("Opção: ")
    val opcao = scanner.nextInt()

    val resultado = when (opcao) {
        1 -> converter(valorBRL, 5.10, "USD")
        2 -> converter(valorBRL, 5.60, "EUR")
        3 -> converter(valorBRL, 6.50, "GBP")
        else -> {
            println("opção inválida")
            return
        }
    }

    println(resultado)
}

fun converter(valorBRL: Double, taxa: Double, moedaDestino: String): String {
    val convertido = valorBRL / taxa
    return "R$ %.2f equivale a %.2f %s".format(valorBRL, convertido, moedaDestino)
}
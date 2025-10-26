package br.com.alura.orgs.model

import java.math.BigDecimal

/* "data" em "data class Product" trás alguns métodos já definidos como ToString() e Equals().
 * Isso baseado nas propriedades da classe.
 */
data class Product(
    val name: String,
    val description: String,
    val price: BigDecimal
)

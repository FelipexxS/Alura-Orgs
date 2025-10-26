package br.com.alura.orgs.ui.activity

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import br.com.alura.orgs.R
import br.com.alura.orgs.dao.ProductDao
import br.com.alura.orgs.databinding.ActivityProductListBinding
import br.com.alura.orgs.databinding.ProductFormActivityBinding
import br.com.alura.orgs.model.Product
import java.math.BigDecimal

class ProductFormActivity : AppCompatActivity(R.layout.product_form_activity) {
    private lateinit var productFormBinding: ProductFormActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        productFormBinding = ProductFormActivityBinding.inflate(layoutInflater)
        val view = productFormBinding.root
        setContentView(view)
        handleSaveBtnClicked()
    }
    private fun handleSaveBtnClicked() {
        val saveProductBtn = productFormBinding.formSaveProduct
        val productDao = ProductDao()
        saveProductBtn.setOnClickListener {
            val newProduct = createProduct()
            productDao.addProduct(newProduct)
            // Finaliza o ciclo de vida da activity do formulário de produtos e volta para a activity anterior
            finish()
        }
    }

    private fun createProduct(): Product {
        val productNameField = productFormBinding.formProductName
        val productName = productNameField.text.toString()
        val productDescriptionField = productFormBinding.formProductDescription
        val productDescription = productDescriptionField.text.toString()
        val productPriceField = productFormBinding.formProductPrice
        val productPriceInString = productPriceField.text.toString()
        val productPrice = if (productPriceInString.isBlank()) {
            BigDecimal.ZERO
        } else {
            BigDecimal(productPriceInString)
        }

        return Product(
            name = productName,
            description = productDescription,
            price = productPrice
        )
    }
}


package br.com.alura.orgs.ui.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import br.com.alura.orgs.R
import br.com.alura.orgs.dao.ProductDao
import br.com.alura.orgs.databinding.ActivityProductListBinding
import br.com.alura.orgs.ui.recyclerview.adapter.ListOfProductsAdapter

/* Na Activity devemos manter código que seja apenas sua responsabilidade! Outros códigos devem ser extraidos para outros locais.
*  De acordo com especialistas do Android, qualquer layout deve conter seu próprio arquivo.
*  O ideal é que arquivos layout sejam utilizado apenas para entender o que queremos mostrar na tela.
*  O conteúdo da tela em si, utilizamos o código fonte por meio de "binding".
* */
class ProductsListActivity : AppCompatActivity(R.layout.activity_product_list) {
    private lateinit var productListBinding: ActivityProductListBinding
    private val productDao = ProductDao()
    private val productsAdapter = ListOfProductsAdapter(
        this, productDao.listAll()
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        productListBinding = ActivityProductListBinding.inflate(layoutInflater)
        val view = productListBinding.root
        setContentView(view)
        recyclerViewConfig()
    }

    override fun onResume() {
        super.onResume()
        productsAdapter.update(productDao.listAll())
        fabConfig()
    }

    private fun fabConfig() {
        val fab = productListBinding.productListFab
        fab.setOnClickListener {
            goToProductForm()
        }
    }

    private fun goToProductForm() {
        // Acessar outra activity
        Log.i("ProductsListActivity", "goToProductForm: Activated!")
        val intent = Intent(this, ProductFormActivity::class.java)
        startActivity(intent)
    }

    private fun recyclerViewConfig() {
        val listOfItems = productListBinding.productListRecyclerView
        //      Ao invés de criar aqui a implementação da personalização, utilizamos uma classe em outro arquivo
        listOfItems.adapter = productsAdapter
    }
}
package br.com.alura.orgs.ui.recyclerview.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.com.alura.orgs.R
import br.com.alura.orgs.databinding.ProductItemBinding
import br.com.alura.orgs.model.Product
import java.text.NumberFormat
import java.util.Locale

class ListOfProductsAdapter(
    private val context: Context,
    products: List<Product>
): RecyclerView.Adapter<ListOfProductsAdapter.ViewHolder>() {
    private val dataset = products.toMutableList()

    class ViewHolder(private val binding: ProductItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(product: Product) {
            binding.productItemName.text = product.name
            binding.productItemDescription.text = product.description

            val currencyFormatter = NumberFormat.getCurrencyInstance(Locale("pt", "br"))
            val formattedPrice = currencyFormatter.format(product.price)
            binding.productItemPrice.text = formattedPrice
        }
    }

    /* Responsavél por criar a referência que é responsável por pegar a view e fazer um binding
     * É necessário criar um view holder
     */
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ProductItemBinding.inflate(
            LayoutInflater.from(context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    /* Responsavél por fazer a configuração que vai pegar cada uma das views e colocar o valor esperado
     * Vai percorrer a lista e vai mandar para o view holder fazer o binding
     */
    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val product = dataset[position]
        holder.bind(product)
    }

    override fun getItemCount(): Int = dataset.size
    fun update(products: List<Product>) {
        this.dataset.clear()
        this.dataset.addAll(products)
        notifyDataSetChanged()
    }

}

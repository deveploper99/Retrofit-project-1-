package com.example.rasselhassan

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.rasselhassan.databinding.DesignListBinding
import com.google.android.material.imageview.ShapeableImageView
import com.squareup.picasso.Picasso

class ProductAdapter(private var productList: List<ProductModel>): RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductAdapter.ProductViewHolder {
        val binding = DesignListBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ProductViewHolder(binding.root)
    }

    override fun onBindViewHolder(holder: ProductAdapter.ProductViewHolder, position: Int) {
        holder.bind(productList[position])
    }

    override fun getItemCount(): Int = productList.size

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newList: List<ProductModel>){

        productList = newList
        notifyDataSetChanged()

    }
    inner class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val productImage: ShapeableImageView = itemView.findViewById(R.id.productImage)
        private val productName: TextView = itemView.findViewById(R.id.nametxt)
        private val productPrice: TextView = itemView.findViewById(R.id.pricetxt)

        @SuppressLint("SetTextI18n")
        fun bind(product: ProductModel) {
            Glide.with(itemView)
                .load(product.images[0])
                .into(productImage)
            productName.text = product.title
            productPrice.text = "$${product.price}"
        }
    }
}
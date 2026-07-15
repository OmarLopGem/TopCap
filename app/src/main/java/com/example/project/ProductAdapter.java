package com.example.project;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.MyViewHolder>{
    private final List<Product> productList;
    private final List<Integer> quantities;
    private OnCartUpdatedListener listener;

    public interface OnCartUpdatedListener {
        void onCartUpdated();
    }


    public ProductAdapter(List<Product> products, OnCartUpdatedListener listener) {
        this.productList = products;
        this.listener = listener;
        quantities = new ArrayList<>();
    }

    public void resetQuantities(int size) {
        quantities.clear();
        for (int i = 0; i < size; i++) {
            quantities.add(1);
        }
    }

    @NonNull
    @Override
    public ProductAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        return new MyViewHolder(layoutInflater, parent);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ProductAdapter.MyViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.product_name.setText(product.getProductName());
        holder.product_description.setText(product.getShortDescription());
        holder.product_price.setText("$" + product.getProductPrice() + " CAD");


        List<String> images = product.getImages();

        if (images != null && !images.isEmpty()) {
            String imageUrl = images.get(0);
            Glide.with(holder.itemView.getContext())
                    .load(imageUrl)
                    .placeholder(R.drawable.placeholder_image)
                    .into(holder.product_image);
        } else {
            Log.i("e", "Image list is empty. Displaying placeholder image instead.");
            Glide.with(holder.itemView.getContext())
                    .load(R.drawable.placeholder_image)
                    .into(holder.product_image);
        }

        holder.product_card.setOnClickListener(
                v -> {
            Intent i = new Intent(v.getContext(), ProductDetails.class);

            i.putExtra("ID", product.getId());
            i.putExtra("NAME", product.getProductName());
            i.putExtra("SHORT_DESCRIPTION", product.getShortDescription());
            i.putExtra("LONG_DESCRIPTION", product.getLongDescription());
            i.putExtra("PRICE", product.getProductPrice());
            ArrayList<String> imagesForIntent = images == null ? new ArrayList<>() : new ArrayList<>(images);
            i.putStringArrayListExtra("IMAGES", imagesForIntent);

            v.getContext().startActivity(i);
        });

        holder.product_quantity.setText(String.valueOf(quantities.get(position)));

        holder.less_button.setOnClickListener(v -> {
            if (quantities.get(position) > 1) {
                quantities.set(position, quantities.get(position) - 1);
                holder.product_quantity.setText(String.valueOf(quantities.get(position)));
            }
        });

        holder.more_button.setOnClickListener(v -> {
            quantities.set(position, quantities.get(position) + 1);
            holder.product_quantity.setText(String.valueOf(quantities.get(position)));
        });

        holder.add_cart.setOnClickListener(v -> {
            int qty = quantities.get(position);

            if (qty > 0) {
                CartManager.getCartInstance().addItemCart(product, qty);

                if (listener != null) {
                    listener.onCartUpdated();
                }

                Toast.makeText(v.getContext(), "Item added to cart", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    static class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView product_image;
        TextView product_name, product_description, product_price, product_quantity;
        MaterialCardView product_card;
        Button less_button, more_button, add_cart;

        MyViewHolder(LayoutInflater inflater, ViewGroup parent) {
            super(inflater.inflate(R.layout.grid_product_layout, parent, false));
            product_image = itemView.findViewById(R.id.product_image);
            product_name = itemView.findViewById(R.id.product_name);
            product_description = itemView.findViewById(R.id.product_description);
            product_price = itemView.findViewById(R.id.product_price);
            product_card = itemView.findViewById(R.id.product_card);
            less_button = itemView.findViewById(R.id.less_button);
            more_button = itemView.findViewById(R.id.more_button);
            product_quantity = itemView.findViewById(R.id.product_quantity);
            add_cart = itemView.findViewById(R.id.add_cart);
        }
    }
}

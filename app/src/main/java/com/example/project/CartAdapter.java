package com.example.project;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;


import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.MyViewHolder> {
    List<CartItem> items;
    private final OnCartChangeListener listener;

    public interface OnCartChangeListener {
        void onCartUpdated(double total);
    }

    public CartAdapter(List<CartItem> items, OnCartChangeListener listener){
        this.items = items;
        this.listener = listener;
    }

    private void notifyTotalChanged() {
        double total = 0;
        for (CartItem item: items) {
            total += item.getTotal();
        }
        if (listener != null) listener.onCartUpdated(total);
    }

    @NonNull
    @Override
    public CartAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        return new MyViewHolder(layoutInflater, parent);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull CartAdapter.MyViewHolder holder, int position) {
        CartItem item = items.get(position);
        holder.product_name.setText(item.getProduct().getProductName());
        holder.product_price.setText("$" + item.getProduct().getProductPrice() + " CAD");
        holder.product_quantity.setText(String.valueOf(item.getQuantity()));
        if (item.getProduct().getImages() != null && !item.getProduct().getImages().isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(item.getProduct().getImages().get(0))
                    .placeholder(R.drawable.placeholder_image)
                    .error(R.drawable.placeholder_image)
                    .into(holder.product_image);
        } else {
            Glide.with(holder.itemView.getContext())
                    .load(R.drawable.placeholder_image)
                    .into(holder.product_image);
        }
        notifyTotalChanged();

        holder.less_button.setOnClickListener(v -> {
            int adapterPosition = holder.getBindingAdapterPosition();
            if (adapterPosition == RecyclerView.NO_POSITION) {
                return;
            }

            CartItem currentItem = items.get(adapterPosition);
            if (currentItem.getQuantity() > 1) {
                currentItem.setQuantity(currentItem.getQuantity() - 1);
                holder.product_quantity.setText(String.valueOf(currentItem.getQuantity()));
                notifyItemChanged(adapterPosition);
            } else {
                items.remove(adapterPosition);
                notifyItemRemoved(adapterPosition);
                notifyItemRangeChanged(adapterPosition, items.size() - adapterPosition);
            }
            notifyTotalChanged();
        });

        holder.more_button.setOnClickListener(v -> {
            int adapterPosition = holder.getBindingAdapterPosition();
            if (adapterPosition == RecyclerView.NO_POSITION) {
                return;
            }

            CartItem currentItem = items.get(adapterPosition);
            currentItem.setQuantity(currentItem.getQuantity() + 1);
            holder.product_quantity.setText(String.valueOf(currentItem.getQuantity()));
            notifyItemChanged(adapterPosition);
            notifyTotalChanged();
        });

        holder.delete_button.setOnClickListener(v -> {
            int adapterPosition = holder.getBindingAdapterPosition();
            if (adapterPosition == RecyclerView.NO_POSITION) {
                return;
            }

            items.remove(adapterPosition);
            notifyItemRemoved(adapterPosition);
            notifyItemRangeChanged(adapterPosition, items.size() - adapterPosition);
            notifyTotalChanged();
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView product_image, delete_button;
        TextView product_name, product_price, product_quantity;
        Button less_button, more_button;

        MyViewHolder(LayoutInflater inflater, ViewGroup parent) {
            super(inflater.inflate(R.layout.cart_item_layout, parent, false));
            product_name = itemView.findViewById(R.id.product_name);
            product_price = itemView.findViewById(R.id.product_price);
            product_quantity = itemView.findViewById(R.id.product_quantity);
            product_image = itemView.findViewById(R.id.product_image);
            less_button = itemView.findViewById(R.id.less_button);
            more_button = itemView.findViewById(R.id.more_button);
            delete_button = itemView.findViewById(R.id.delete_button);
        }
    }
}

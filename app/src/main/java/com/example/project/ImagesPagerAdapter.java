package com.example.project;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

public class ImagesPagerAdapter extends RecyclerView.Adapter<ImagesPagerAdapter.MyViewHolder> {
    private final List<String> images;

    public ImagesPagerAdapter(List<String> images) {
        this.images = images == null ? new ArrayList<>() : images;
    }


    @NonNull
    @Override
    public ImagesPagerAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        return new MyViewHolder(inflater, parent);
    }

    @Override
    public void onBindViewHolder(@NonNull ImagesPagerAdapter.MyViewHolder holder, int position) {
        String imageUrl = images.get(position);

        Glide.with(holder.itemView.getContext())
                .load(imageUrl)
                .placeholder(R.drawable.placeholder_image)
                .error(R.drawable.placeholder_image)
                .into(holder.image_template);
    }

    @Override
    public int getItemCount() {
        return images.size();
    }

    static class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView image_template;

        MyViewHolder(LayoutInflater inflater, ViewGroup parent) {
            super(inflater.inflate(R.layout.item_product_image, parent, false));
            image_template = itemView.findViewById(R.id.image_template);
        }


    }
}

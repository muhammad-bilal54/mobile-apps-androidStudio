package com.example.myfirstapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PopularItemsAdapter extends RecyclerView.Adapter<PopularItemsAdapter.ViewHolder> {

    private List<MenuItem> popularItems;

    public PopularItemsAdapter(List<MenuItem> popularItems) {
        this.popularItems = popularItems;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.popular_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MenuItem menuItem = popularItems.get(position);
        holder.foodName.setText(menuItem.getName());
        holder.foodPrice.setText(String.format("$%.2f", menuItem.getPrice()));
        holder.foodImage.setImageResource(menuItem.getImage());
        holder.ratingBar.setRating(menuItem.getRating());

        holder.addToCartButton.setOnClickListener(v -> {
            // Handle add to cart logic
            Toast.makeText(v.getContext(), "Added to cart: " + menuItem.getName(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return popularItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView foodImage;
        TextView foodName;
        TextView foodPrice;
        RatingBar ratingBar;
        Button addToCartButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            foodImage = itemView.findViewById(R.id.food_image);
            foodName = itemView.findViewById(R.id.food_name);
            foodPrice = itemView.findViewById(R.id.food_price);
            ratingBar = itemView.findViewById(R.id.rating_bar);
            addToCartButton = itemView.findViewById(R.id.add_to_cart_button);
        }
    }
}
package com.example.citycycles;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class bicycleadapter extends RecyclerView.Adapter<bicycleadapter.ViewHolder> {

    private List<bikes> productList;
    private Context context;

    public bicycleadapter(List<bikes> productList, Context context) {
        this.productList = productList;
        this.context = context;
    }

    public void updateList(List<bikes> newList) {
        productList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_bicycle, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        bikes bike = productList.get(position);
        holder.imageView.setImageResource(bike.getImageResId());
        holder.nameTextView.setText(bike.getName());
        holder.priceTextView.setText("Per hour: Rs. " + bike.getHour());
        holder.locationTextView.setText(bike.getLocation());
        holder.categoryTextView.setText(bike.getCategory());

        if (bike.getAvailability() == 1) {
            holder.availabilityTextView.setText("Available");
            holder.availabilityTextView.setTextColor(Color.GREEN);
        } else {
            holder.availabilityTextView.setText("Not Available");
            holder.availabilityTextView.setTextColor(Color.RED);
        }

        holder.btnView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ViewBike.class);

            intent.putExtra("BIKE_ID", bike.getbikeID());
            intent.putExtra("BIKE_NAME", bike.getName());
            intent.putExtra("BIKE_IMAGE", bike.getImageResId());
            intent.putExtra("BIKE_CATEGORY", bike.getCategory());
            intent.putExtra("BIKE_LOCATION", bike.getLocation());
            intent.putExtra("BIKE_HOUR", bike.getHour());
            intent.putExtra("BIKE_DAY", bike.getDay());
            intent.putExtra("BIKE_WEEK", bike.getWeek());
            intent.putExtra("BIKE_MONTH", bike.getMonth());
            intent.putExtra("BIKE_DESCRIPTION", bike.getDescription());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView nameTextView, priceTextView, locationTextView, categoryTextView, availabilityTextView;
        Button btnView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageView);
            nameTextView = itemView.findViewById(R.id.tvName);
            priceTextView = itemView.findViewById(R.id.tvPrice);
            locationTextView = itemView.findViewById(R.id.tvLocation);
            categoryTextView = itemView.findViewById(R.id.tvCategory);
            availabilityTextView = itemView.findViewById(R.id.tvAvailability);
            btnView = itemView.findViewById(R.id.btnView);
        }
    }
}
package com.example.citycycles;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RecyclerViewAdapter extends RecyclerView.Adapter<RecyclerViewAdapter.ViewHolder> {

    private List<bikes> bikeItemList;

    public RecyclerViewAdapter(List<bikes> bikeItemList) {
        this.bikeItemList = bikeItemList;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_bicycle, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        bikes bikeItem = bikeItemList.get(position);
        holder.tvName.setText(bikeItem.getName());
        holder.tvCategory.setText(bikeItem.getCategory());
        holder.tvPrice.setText("Rs. " + bikeItem.getHour());
        holder.tvLocation.setText(bikeItem.getLocation());
        holder.imageView.setImageResource(bikeItem.getImageResId());
    }

    @Override
    public int getItemCount() {
        return bikeItemList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCategory, tvPrice, tvLocation;
        ImageView imageView;
        Button btnAdd;

        public ViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            imageView = itemView.findViewById(R.id.imageView);
            btnAdd = itemView.findViewById(R.id.btnView);
        }
    }
}
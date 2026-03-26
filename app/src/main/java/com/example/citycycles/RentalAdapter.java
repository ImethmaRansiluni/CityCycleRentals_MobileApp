package com.example.citycycles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RentalAdapter extends RecyclerView.Adapter<RentalAdapter.RentalViewHolder> {

    private List<Rentals> rentalList;
    private Context context;

    public RentalAdapter(List<Rentals> rentalList, Context context) {
        this.rentalList = rentalList;
        this.context = context;
    }

    @NonNull
    @Override
    public RentalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rentals, parent, false);
        return new RentalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RentalViewHolder holder, int position) {
        Rentals rental = rentalList.get(position);

        holder.textViewBikeName.setText(rental.getBikeName());
        holder.textPayment.setText("Price: LKR " + rental.getTotalAmount());
        holder.textDate.setText("Date: " + rental.getRentalDate());
        holder.textRentalId.setText("Rental ID: " + rental.getRentalId());
    }

    @Override
    public int getItemCount() {
        return rentalList.size();
    }

    public static class RentalViewHolder extends RecyclerView.ViewHolder {

        TextView textViewBikeName, textPayment, textDate, textRentalId;

        public RentalViewHolder(@NonNull View itemView) {
            super(itemView);

            textViewBikeName = itemView.findViewById(R.id.textViewBikeName);
            textPayment = itemView.findViewById(R.id.textPayment);
            textDate = itemView.findViewById(R.id.textDate);
            textRentalId = itemView.findViewById(R.id.textRentalId);
        }
    }
}
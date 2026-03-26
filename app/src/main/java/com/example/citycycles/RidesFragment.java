package com.example.citycycles;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

public class RidesFragment extends Fragment {

    private RecyclerView recyclerViewRentals;
    private RentalAdapter rentalAdapter;
    private List<Rentals> rentalList;
    private DBHelper dbHelper;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_rides, container, false);

        recyclerViewRentals = view.findViewById(R.id.recyclerViewRentals);
        recyclerViewRentals.setLayoutManager(new LinearLayoutManager(getContext()));

        rentalList = new ArrayList<>();
        rentalAdapter = new RentalAdapter(rentalList, getContext());
        recyclerViewRentals.setAdapter(rentalAdapter);

        dbHelper = new DBHelper(getContext());

        fetchRentalHistory();

        return view;
    }

    private void fetchRentalHistory() {
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("user_prefs", Context.MODE_PRIVATE);
        String userEmail = sharedPreferences.getString("user_email", "");

        if (userEmail.isEmpty()) {
            Log.e("RidesFragment", "User email not found in SharedPreferences");
            return;
        }

        List<Rentals> rentals = dbHelper.getRentalsByUserEmail(userEmail);
        if (rentals != null && !rentals.isEmpty()) {
            rentalList.clear();
            rentalList.addAll(rentals);
            rentalAdapter.notifyDataSetChanged();
        } else {
            Log.e("RidesFragment", "No rentals found for the user");
        }
    }
}
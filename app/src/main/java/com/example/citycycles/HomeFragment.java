package com.example.citycycles;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HomeFragment extends Fragment {

    private DBHelper dbHelper;
    private bicycleadapter availableBikesAdapter;
    private List<bikes> allBikes;
    private TextView noBikesFound;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        dbHelper = new DBHelper(getContext());

        allBikes = dbHelper.getAllBikes();

        noBikesFound = view.findViewById(R.id.no_bikes_found);

        setupRecycleView(view, R.id.recycler_available, allBikes, GridLayoutManager.VERTICAL, 2, getContext());

        EditText searchView = view.findViewById(R.id.searchView);
        searchView.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterBikesByLocation(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        setupCategoryRecyclerView(view);

        return view;
    }

    private void setupCategoryRecyclerView(View view) {
        RecyclerView recyclerCategories = view.findViewById(R.id.recycler_categories);
        List<String> categories = Arrays.asList("All", "Road Bike", "Mountain Bike", "Hybrid Bike", "City Bike", "Electric Bike");
        CategoryAdapter categoryAdapter = new CategoryAdapter(categories, this::filterByCategory);
        recyclerCategories.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        recyclerCategories.setAdapter(categoryAdapter);
    }

    private void filterByCategory(String category) {
        List<bikes> filteredBikes = new ArrayList<>();
        if (category.equals("All")) {
            filteredBikes.addAll(allBikes);
        } else {
            for (bikes bike : allBikes) {
                if (bike.getCategory().equalsIgnoreCase(category)) {
                    filteredBikes.add(bike);
                }
            }
        }
        updateBikeList(filteredBikes);
    }

    private void filterBikesByLocation(String location) {
        List<bikes> filteredBikes = new ArrayList<>();
        for (bikes bike : allBikes) {
            if (bike.getLocation().toLowerCase().contains(location.toLowerCase())) {
                filteredBikes.add(bike);
            }
        }
        updateBikeList(filteredBikes);
    }


    private void applyFilters(String category) {
        List<bikes> filteredBikes = new ArrayList<>();
        for (bikes bike : allBikes) {
            if (category == null || bike.getCategory().equalsIgnoreCase(category)) {
                filteredBikes.add(bike);
            }
        }
        updateBikeList(filteredBikes);
    }


    private void updateBikeList(List<bikes> filteredBikes) {
        if (filteredBikes.isEmpty()) {
            noBikesFound.setVisibility(View.VISIBLE);
        } else {
            noBikesFound.setVisibility(View.GONE);
        }
        availableBikesAdapter.updateList(filteredBikes);
    }

    private void setupRecycleView(View view, int rcId, List<bikes> productList, int orientation, Context context) {
        RecyclerView recyclerView = view.findViewById(rcId);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), orientation, false));
        bicycleadapter adapter = new bicycleadapter(productList, context);
        recyclerView.setAdapter(adapter);
        if (rcId == R.id.recycler_available) {
            availableBikesAdapter = adapter;
        }
    }

    private void setupRecycleView(View view, int rcId, List<bikes> productList, int orientation, int spanCount, Context context) {
        RecyclerView recyclerView = view.findViewById(rcId);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), spanCount, orientation, false));
        bicycleadapter adapter = new bicycleadapter(productList, context);
        recyclerView.setAdapter(adapter);
        if (rcId == R.id.recycler_available) {
            availableBikesAdapter = adapter;
        }
    }
}
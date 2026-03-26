package com.example.citycycles;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ViewBike extends AppCompatActivity {

    private ImageView bikeImage;
    private TextView bikeName, bikeCategory, bikeLocation, bikePricePerHour, bikePricePerDay, bikePricePerWeek, bikePricePerMonth;
    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_bike);

        bikeImage = findViewById(R.id.bikeImageDetail);
        bikeName = findViewById(R.id.bikeNameDetail);
        bikeCategory = findViewById(R.id.bikeCategoryDetail);
        bikeLocation = findViewById(R.id.bikeLocationDetail);
        bikePricePerHour = findViewById(R.id.bikePricePerHour);
        bikePricePerDay = findViewById(R.id.bikePricePerDay);
        bikePricePerWeek = findViewById(R.id.bikePricePerWeek);
        bikePricePerMonth = findViewById(R.id.bikePricePerMonth);
        TextView bikeDescription = findViewById(R.id.bikeDescription);
        Button bookButton = findViewById(R.id.bookButton);

        dbHelper = new DBHelper(this);

        Intent intent = getIntent();
        int bikeid = intent.getIntExtra("BIKE_ID", -1);
        String name = intent.getStringExtra("BIKE_NAME");
        int imageResId = intent.getIntExtra("BIKE_IMAGE", 0);
        String category = intent.getStringExtra("BIKE_CATEGORY");
        String location = intent.getStringExtra("BIKE_LOCATION");
        double hour = intent.getDoubleExtra("BIKE_HOUR", 0);
        double day = intent.getDoubleExtra("BIKE_DAY", 0);
        double week = intent.getDoubleExtra("BIKE_WEEK", 0);
        double month = intent.getDoubleExtra("BIKE_MONTH", 0);
        String description = intent.getStringExtra("BIKE_DESCRIPTION");

        bikeImage.setImageResource(imageResId);
        bikeName.setText(name);
        bikeCategory.setText(category);
        bikeLocation.setText("Location: " + location);
        bikePricePerHour.setText("Price per hour: Rs. " + hour);
        bikePricePerDay.setText("Price per day: Rs. " + day);
        bikePricePerWeek.setText("Price per week: Rs. " + week);
        bikePricePerMonth.setText("Price per month: Rs. " + month);
        bikeDescription.setText("Description: " + description);

        bookButton.setOnClickListener(v -> {
            if (dbHelper.isBikeAvailable(bikeid)) {
                Intent paymentIntent = new Intent(ViewBike.this, PaymentActivity.class);
                paymentIntent.putExtra("BIKE_ID", bikeid);
                paymentIntent.putExtra("BIKE_PRICE_PER_HOUR", hour);
                paymentIntent.putExtra("BIKE_PRICE_PER_DAY", day);
                paymentIntent.putExtra("BIKE_PRICE_PER_WEEK", week);
                paymentIntent.putExtra("BIKE_PRICE_PER_MONTH", month);
                startActivity(paymentIntent);
            } else {
                Toast.makeText(ViewBike.this, "This bike is not available for booking.", Toast.LENGTH_SHORT).show();
            }
        });

        ImageView backIcon = findViewById(R.id.filter_icon);
        backIcon.setOnClickListener(v -> {
            Intent homeIntent = new Intent(ViewBike.this, MainActivity.class);
            startActivity(homeIntent);
            finish();
        });
    }
}
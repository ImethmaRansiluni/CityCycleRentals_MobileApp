package com.example.citycycles;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PaymentActivity extends AppCompatActivity {

    private TextView totalAmountTextView;
    private EditText durationInput, userEmail, cardHolder, cardNumber, expiryDate, cvv;
    private RadioGroup rentTypeGroup;
    private Button payButton;

    private int bikeId;
    private double bikePricePerHour, bikePricePerDay, bikePricePerWeek, bikePricePerMonth;
    private String userEmailStr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        totalAmountTextView = findViewById(R.id.totalAmount);
        durationInput = findViewById(R.id.durationInput);
        userEmail = findViewById(R.id.userEmail);
        cardHolder = findViewById(R.id.cardHolder);
        cardNumber = findViewById(R.id.cardNumber);
        expiryDate = findViewById(R.id.expiryDate);
        cvv = findViewById(R.id.cvv);
        rentTypeGroup = findViewById(R.id.rentTypeGroup);
        payButton = findViewById(R.id.payButton);

        Intent intent = getIntent();
        bikeId = intent.getIntExtra("BIKE_ID", -1);
        bikePricePerHour = intent.getDoubleExtra("BIKE_PRICE_PER_HOUR", 0.0);
        bikePricePerDay = intent.getDoubleExtra("BIKE_PRICE_PER_DAY", 0.0);
        bikePricePerWeek = intent.getDoubleExtra("BIKE_PRICE_PER_WEEK", 0.0);
        bikePricePerMonth = intent.getDoubleExtra("BIKE_PRICE_PER_MONTH", 0.0);

        SharedPreferences sharedPreferences = getSharedPreferences("user_prefs", MODE_PRIVATE);
        userEmailStr = sharedPreferences.getString("user_email", "");
        userEmail.setText(userEmailStr);

        rentTypeGroup.setOnCheckedChangeListener((group, checkedId) -> calculateTotalAmount());
        durationInput.setOnKeyListener((v, keyCode, event) -> {
            calculateTotalAmount();
            return false;
        });

        payButton.setOnClickListener(v -> processPayment());
    }

    private void calculateTotalAmount() {
        RadioButton selectedRentType = findViewById(rentTypeGroup.getCheckedRadioButtonId());
        if (selectedRentType == null) {
            totalAmountTextView.setText("Total Amount: Rs. 0");
            return;
        }

        String rentType = selectedRentType.getText().toString();
        String durationText = durationInput.getText().toString();

        if (durationText.isEmpty()) {
            totalAmountTextView.setText("Total Amount: Rs. 0");
            return;
        }

        try {
            int duration = Integer.parseInt(durationText);
            double totalAmount = 0;

            switch (rentType) {
                case "Per Hour":
                    totalAmount = bikePricePerHour * duration;
                    break;
                case "Per Day":
                    totalAmount = bikePricePerDay * duration;
                    break;
                case "Per Week":
                    totalAmount = bikePricePerWeek * duration;
                    break;
                case "Per Month":
                    totalAmount = bikePricePerMonth * duration;
                    break;
            }

            totalAmountTextView.setText("Total Amount: Rs. " + totalAmount);
        } catch (NumberFormatException e) {
            totalAmountTextView.setText("Total Amount: Rs. 0");
        }
    }

    private void processPayment() {
        if (userEmail.getText().toString().isEmpty() ||
                cardHolder.getText().toString().isEmpty() ||
                cardNumber.getText().toString().isEmpty() ||
                expiryDate.getText().toString().isEmpty() ||
                cvv.getText().toString().isEmpty()) {
            Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String durationText = durationInput.getText().toString();
        int duration = 0;

        try {
            duration = Integer.parseInt(durationText);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter a valid duration", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton selectedRentType = findViewById(rentTypeGroup.getCheckedRadioButtonId());
        if (selectedRentType == null) {
            Toast.makeText(this, "Please select a rental type", Toast.LENGTH_SHORT).show();
            return;
        }

        String rentalType = selectedRentType.getText().toString();
        double totalAmount = Double.parseDouble(totalAmountTextView.getText().toString().replace("Total Amount: Rs. ", ""));

        // Insert rental record
        DBHelper dbHelper = new DBHelper(this);
        boolean rentalInserted = dbHelper.insertRental(userEmailStr, bikeId, rentalType, duration, totalAmount, "Paid");

        if (rentalInserted) {
            dbHelper.updateBikeAvailability(bikeId, false);

            Toast.makeText(this, "Payment Successful!", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Failed to process rental. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }
}
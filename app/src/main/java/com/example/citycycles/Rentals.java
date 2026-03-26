package com.example.citycycles;

public class Rentals {
    private int rentalId;
    private String userEmail;
    private int bikeId;
    private String rentalType;
    private int duration;
    private double totalAmount;
    private String paymentStatus;
    private String rentalDate;
    private String bikeName;

    public Rentals(int rentalId, String userEmail, int bikeId, String rentalType, int duration, double totalAmount, String paymentStatus, String rentalDate, String bikeName) {
        this.rentalId = rentalId;
        this.userEmail = userEmail;
        this.bikeId = bikeId;
        this.rentalType = rentalType;
        this.duration = duration;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
        this.rentalDate = rentalDate;
        this.bikeName = bikeName;
    }

    // Getters
    public int getRentalId() { return rentalId; }
    public String getUserEmail() { return userEmail; }
    public int getBikeId() { return bikeId; }
    public String getRentalType() { return rentalType; }
    public int getDuration() { return duration; }
    public double getTotalAmount() { return totalAmount; }
    public String getPaymentStatus() { return paymentStatus; }
    public String getRentalDate() { return rentalDate; }
    public String getBikeName() { return bikeName; }
}
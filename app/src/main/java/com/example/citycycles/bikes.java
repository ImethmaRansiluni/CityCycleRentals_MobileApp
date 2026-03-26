package com.example.citycycles;

public class bikes {
    private int imageResId;
    private int bikeid;
    private String name;
    private String location;
    private String category;
    private double hour;
    private double day;
    private double week;
    private double month;
    private String description;
    private int availability;

    public bikes(int imageResId, int bikeid, String name, String location, String category, double hour, double day, double week, double month, String description, int availability) {
        this.imageResId = imageResId;
        this.bikeid = bikeid;
        this.name = name;
        this.location = location;
        this.category = category;
        this.hour = hour;
        this.day = day;
        this.week = week;
        this.month = month;
        this.description = description;
        this.availability = availability;
    }


    public int getAvailability() {
        return availability;
    }

    public int getbikeID() {
        return bikeid;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getCategory() {
        return category;
    }

    public double getHour() {
        return hour;
    }

    public double getDay() {
        return day;
    }

    public double getWeek() {
        return week;
    }

    public double getMonth() {
        return month;
    }

    public String getDescription() {
        return description;
    }
}
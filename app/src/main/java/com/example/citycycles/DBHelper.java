package com.example.citycycles;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    private Context context;

    private static final String DATABASE_NAME = "CityCycle.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_USERS = "users";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_EMAIL = "email";
    public static final String COLUMN_CONTACT = "contact";
    public static final String COLUMN_GENDER = "gender";
    public static final String COLUMN_PASSWORD = "password";
    public static final String COLUMN_PROFILE_IMAGE = "profile_image";

    public static final String TABLE_BIKES = "bikes";
    public static final String COLUMN_BIKEID = "bikeid";
    public static final String COLUMN_BIKENAME = "bikename";
    public static final String COLUMN_CATEGORY = "category";
    public static final String COLUMN_PRICE = "price";
    public static final String COLUMN_AVAILABILITY = "availability";
    public static final String COLUMN_DESCRIPTION = "description";
    public static final String COLUMN_BIKE_IMAGE = "bike_image";
    public static final String COLUMN_STATION = "station";
    public static final String COLUMN_PERHOUR = "hour";
    public static final String COLUMN_PERDAY = "day";
    public static final String COLUMN_PERWEEK = "week";
    public static final String COLUMN_MONTH = "month";

    public static final String TABLE_RENTALS = "rentals";
    public static final String COLUMN_RENTAL_ID = "rental_id";
    public static final String COLUMN_USER_EMAIL = "user_email";
    public static final String COLUMN_BIKE_ID = "bike_id";
    public static final String COLUMN_RENTAL_TYPE = "rental_type";
    public static final String COLUMN_DURATION = "duration";
    public static final String COLUMN_TOTAL_AMOUNT = "total_amount";
    public static final String COLUMN_PAYMENT_STATUS = "payment_status";
    public static final String COLUMN_RENTAL_DATE = "rental_date";

    public DBHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUsersTable = "CREATE TABLE " + TABLE_USERS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME + " TEXT NOT NULL, " +
                COLUMN_EMAIL + " TEXT UNIQUE NOT NULL, " +
                COLUMN_CONTACT + " TEXT, " +
                COLUMN_GENDER + " TEXT, " +
                COLUMN_PASSWORD + " TEXT NOT NULL, " +
                COLUMN_PROFILE_IMAGE + " BLOB)";
        db.execSQL(createUsersTable);

        String createBikesTable = "CREATE TABLE " + TABLE_BIKES + " (" +
                COLUMN_BIKEID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_BIKENAME + " TEXT NOT NULL, " +
                COLUMN_CATEGORY + " TEXT, " +
                COLUMN_AVAILABILITY + " INTEGER NOT NULL, " +
                COLUMN_DESCRIPTION + " TEXT, " +
                COLUMN_BIKE_IMAGE + " BLOB, " +
                COLUMN_STATION + " TEXT NOT NULL, " +
                COLUMN_PERHOUR + " REAL NOT NULL, " +
                COLUMN_PERDAY + " REAL NOT NULL, " +
                COLUMN_PERWEEK + " REAL NOT NULL, " +
                COLUMN_MONTH + " REAL NOT NULL)";
        db.execSQL(createBikesTable);

        String createRentalsTable = "CREATE TABLE " + TABLE_RENTALS + " (" +
                COLUMN_RENTAL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_USER_EMAIL + " TEXT NOT NULL, " +
                COLUMN_BIKE_ID + " INTEGER NOT NULL, " +
                COLUMN_RENTAL_TYPE + " TEXT NOT NULL, " +
                COLUMN_DURATION + " INTEGER NOT NULL, " +
                COLUMN_TOTAL_AMOUNT + " REAL NOT NULL, " +
                COLUMN_PAYMENT_STATUS + " TEXT NOT NULL, " +
                COLUMN_RENTAL_DATE + " DATETIME DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (" + COLUMN_USER_EMAIL + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_EMAIL + "), " +
                "FOREIGN KEY (" + COLUMN_BIKE_ID + ") REFERENCES " + TABLE_BIKES + "(" + COLUMN_BIKEID + "))";
        db.execSQL(createRentalsTable);

        insertSampleData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BIKES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RENTALS);
        onCreate(db);
    }

    private void insertSampleData(SQLiteDatabase db) {
        db.execSQL("INSERT INTO " + TABLE_BIKES + " (" +
                COLUMN_BIKENAME + ", " +
                COLUMN_CATEGORY + ", " +
                COLUMN_AVAILABILITY + ", " +
                COLUMN_DESCRIPTION + ", " +
                COLUMN_BIKE_IMAGE + ", " +
                COLUMN_STATION + ", " +
                COLUMN_PERHOUR + ", " +
                COLUMN_PERDAY + ", " +
                COLUMN_PERWEEK + ", " +
                COLUMN_MONTH + ") VALUES " +

                "('SpeedX Thunder', 'Mountain Bike', 1, 'A high-performance mountain bike designed for rugged terrains, featuring advanced suspension and lightweight alloy frame.', 'bike1', 'Piliyandala', 50.00, 300.00, 1200.00, 4800.00),"
                + "('RockRider 300', 'Mountain Bike', 1, 'Perfect for off-road adventures with excellent shock absorption and a durable steel frame.', 'bike2', 'Nugegoda', 60.00, 360.00, 1440.00, 5760.00),"
                + "('Trail Blazer', 'Mountain Bike', 1, 'Designed for extreme trails with precision braking, smooth gear shifts, and enhanced traction control.', 'bike3', 'Moratuwa', 55.00, 330.00, 1320.00, 5280.00),"
                + "('Summit X', 'Mountain Bike', 1, 'Built for climbing and descent, with top-tier components and a rugged yet lightweight frame.', 'bike4', 'Piliyandala', 70.00, 420.00, 1680.00, 6720.00),"

                + "('Urban Glide 2000', 'City Bike', 1, 'A stylish and comfortable city bike for daily commuting with ergonomic seating and smooth gear shifts.', 'bike5', 'Nugegoda', 60.00, 360.00, 1440.00, 5760.00),"
                + "('Metro Cruiser', 'City Bike', 1, 'An ideal city ride with a strong frame, smooth ride experience, and great control.', 'bike6', 'Moratuwa', 55.00, 330.00, 1320.00, 5280.00),"
                + "('Commuter X', 'City Bike', 1, 'Lightweight and efficient, designed for fast and easy urban commuting with minimal maintenance.', 'bike5', 'Piliyandala', 50.00, 300.00, 1200.00, 4800.00),"
                + "('Eco Ride', 'City Bike', 1, 'Eco-friendly and durable, offering a smooth and efficient ride with low maintenance.', 'bike6', 'Nugegoda', 65.00, 390.00, 1560.00, 6240.00),"

                + "('Racer Pro 700', 'Road Bike', 1, 'A top-speed road bike built for racing, featuring an ultra-light carbon frame and aerodynamic design.', 'bike7', 'Moratuwa', 70.00, 420.00, 1680.00, 6720.00),"
                + "('Swift Arrow', 'Road Bike', 1, 'Designed for professional cyclists, with precision handling and excellent speed performance.', 'bike8', 'Piliyandala', 65.00, 390.00, 1560.00, 6240.00),"
                + "('Speedster X', 'Road Bike', 1, 'Ideal for long-distance rides with a durable frame and high-precision gear system.', 'bike7', 'Nugegoda', 75.00, 450.00, 1800.00, 7200.00),"
                + "('Velo Sprint', 'Road Bike', 1, 'Designed for endurance and agility, providing a smooth ride with minimal drag.', 'bike8', 'Moratuwa', 60.00, 360.00, 1440.00, 5760.00),"

                + "('E-Motion X', 'Electric Bike', 1, 'A powerful e-bike with a long-lasting battery, smart pedal assist, and an eco-friendly motor.', 'bike9', 'Piliyandala', 100.00, 600.00, 1800.00, 7200.00),"
                + "('Volt Ride', 'Electric Bike', 1, 'Provides effortless riding with a fast-charging battery and intelligent motor control.', 'bike10', 'Nugegoda', 90.00, 540.00, 1620.00, 6480.00),"
                + "('Zap Dash', 'Electric Bike', 1, 'Designed for smooth acceleration with an energy-efficient battery and sturdy frame.', 'bike9', 'Moratuwa', 95.00, 570.00, 1710.00, 6840.00),"
                + "('Green Go', 'Electric Bike', 1, 'Smart and eco-friendly e-bike with adjustable settings for easy long-distance travel.', 'bike10', 'Piliyandala', 85.00, 510.00, 1530.00, 6120.00),"

                + "('TrailMaster 500', 'Hybrid Bike', 1, 'Versatile hybrid bike with smooth gear shifts, comfortable ride, and a lightweight frame.', 'bike11', 'Nugegoda', 80.00, 480.00, 1920.00, 7680.00),"
                + "('Cross Trek', 'Hybrid Bike', 1, 'A durable and well-balanced hybrid bike for both road and light trail adventures.', 'bike12', 'Moratuwa', 75.00, 450.00, 1800.00, 7200.00),"
                + "('Flexi Ride', 'Hybrid Bike', 1, 'Blends the best features of road and mountain bikes for an adaptable riding experience.', 'bike11', 'Piliyandala', 70.00, 420.00, 1680.00, 6720.00),"
                + "('Urban Explorer', 'Hybrid Bike', 1, 'Ideal for city rides with the ability to handle light off-road trails effortlessly.', 'bike12', 'Nugegoda', 85.00, 510.00, 1530.00, 6120.00);");
    }

    public List<bikes> getAllBikes() {
        List<bikes> allBikes = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_BIKES,
                null,
                null,
                null,
                null, null, null
        );

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int bikeid = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_BIKEID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BIKENAME));
                String location = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATION));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                double hour = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PERHOUR));
                double day = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PERDAY));
                double week = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PERWEEK));
                double month = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_MONTH));
                String description = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION));
                int availability = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_AVAILABILITY));
                String bikeImageName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BIKE_IMAGE));

                int imageResId = getDrawableResourceId(bikeImageName);
                allBikes.add(new bikes(imageResId, bikeid, name, location, category, hour, day, week, month, description, availability));
            } while (cursor.moveToNext());
            cursor.close();
        }

        return allBikes;
    }

    private int getDrawableResourceId(String imageName) {
        return context.getResources().getIdentifier(imageName, "drawable", context.getPackageName());
    }

    public boolean insertUser(String name, String email, String contact, String gender, String password, byte[] image) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("email", email);
        values.put("contact", contact);
        values.put("gender", gender);
        values.put("password", password);
        values.put("profile_image", image);

        long result = db.insert("users", null, values);
        return result != -1;
    }

    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT 1 FROM " + TABLE_USERS + " WHERE " + COLUMN_EMAIL + " = ? AND " + COLUMN_PASSWORD + " = ?",
                new String[]{email, password});

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public User getUserByEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COLUMN_ID, COLUMN_NAME, COLUMN_EMAIL, COLUMN_CONTACT, COLUMN_GENDER, COLUMN_PASSWORD, COLUMN_PROFILE_IMAGE},
                COLUMN_EMAIL + "=?",
                new String[]{email},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            byte[] image = cursor.getBlob(6);

            if (image != null) {
                Log.d("DBHelper", "Profile image size retrieved: " + image.length);
            } else {
                Log.d("DBHelper", "Profile image is NULL");
            }

            User user = new User(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    image
            );
            cursor.close();
            return user;
        }
        return null;
    }

    public User getUserById(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COLUMN_ID, COLUMN_NAME, COLUMN_EMAIL, COLUMN_CONTACT, COLUMN_GENDER, COLUMN_PASSWORD, COLUMN_PROFILE_IMAGE},
                COLUMN_ID + "=?",
                new String[]{String.valueOf(userId)},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            byte[] image = cursor.getBlob(6);

            if (image != null) {
                Log.d("DBHelper", "Profile image size retrieved: " + image.length);
            } else {
                Log.d("DBHelper", "Profile image is NULL");
            }

            User user = new User(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    image
            );
            cursor.close();
            return user;
        }
        return null;
    }

    public boolean updateUser(int userId, String name, String contact, String gender, String password, byte[] image) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        if (name != null && !name.isEmpty()) values.put(COLUMN_NAME, name);
        if (contact != null && !contact.isEmpty()) values.put(COLUMN_CONTACT, contact);
        if (gender != null && !gender.isEmpty()) values.put(COLUMN_GENDER, gender);
        if (password != null && !password.isEmpty()) values.put(COLUMN_PASSWORD, password);
        if (image != null) values.put(COLUMN_PROFILE_IMAGE, image);

        int rowsAffected = db.update(TABLE_USERS, values, COLUMN_ID + " = ?", new String[]{String.valueOf(userId)});
        return rowsAffected > 0;
    }

    public boolean insertRental(String userEmail, int bikeId, String rentalType, int duration, double totalAmount, String paymentStatus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_EMAIL, userEmail);
        values.put(COLUMN_BIKE_ID, bikeId);
        values.put(COLUMN_RENTAL_TYPE, rentalType);
        values.put(COLUMN_DURATION, duration);
        values.put(COLUMN_TOTAL_AMOUNT, totalAmount);
        values.put(COLUMN_PAYMENT_STATUS, paymentStatus);

        long result = db.insert(TABLE_RENTALS, null, values);
        if (result == -1) {
            Log.d("DBHelper", "Failed to insert rental record");
        } else {
            Log.d("DBHelper", "Rental record inserted successfully");
        }
        return result != -1;
    }

    public boolean updateBikeAvailability(int bikeId, boolean available) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_AVAILABILITY, available ? 1 : 0);

        int rowsAffected = db.update(TABLE_BIKES, values, COLUMN_BIKEID + " = ?", new String[]{String.valueOf(bikeId)});
        db.close();
        return rowsAffected > 0;
    }

    public List<Rentals> getRentalsByUserEmail(String userEmail) {
        List<Rentals> rentals = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT r.*, b." + COLUMN_BIKENAME + " FROM " + TABLE_RENTALS + " r " +
                "INNER JOIN " + TABLE_BIKES + " b ON r." + COLUMN_BIKE_ID + " = b." + COLUMN_BIKEID + " " +
                "WHERE r." + COLUMN_USER_EMAIL + " = ? " +
                "ORDER BY r." + COLUMN_RENTAL_DATE + " DESC";

        Cursor cursor = db.rawQuery(query, new String[]{userEmail});

        if (cursor.moveToFirst()) {
            do {
                int rentalId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_RENTAL_ID));
                int bikeId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_BIKE_ID));
                String rentalType = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RENTAL_TYPE));
                int duration = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_DURATION));
                double totalAmount = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_TOTAL_AMOUNT));
                String paymentStatus = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PAYMENT_STATUS));
                String rentalDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RENTAL_DATE));
                String bikeName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BIKENAME));

                rentals.add(new Rentals(rentalId, userEmail, bikeId, rentalType, duration, totalAmount, paymentStatus, rentalDate, bikeName));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return rentals;
    }

    public boolean isBikeAvailable(int bikeId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_BIKES,
                new String[]{COLUMN_AVAILABILITY},
                COLUMN_BIKEID + " = ?",
                new String[]{String.valueOf(bikeId)},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            int availability = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_AVAILABILITY));
            cursor.close();
            return availability == 1;
        }
        return false;
    }
}
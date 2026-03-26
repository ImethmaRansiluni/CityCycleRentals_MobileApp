package com.example.citycycles;

public class User {

    private final int id;
    private final String name;
    private final String email;
    private final String contact;
    private final String gender;
    private final String password;
    private final byte[] profileImage;

    public User(int id, String name, String email, String contact, String gender, String password, byte[] profileImage) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.contact = contact;
        this.gender = gender;
        this.password = password;
        this.profileImage = profileImage;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getContact() {
        return contact;
    }

    public String getGender() {
        return gender;
    }

    public String getPassword() {
        return password;
    }

    public byte[] getProfileImage() {
        return profileImage;
    }
}

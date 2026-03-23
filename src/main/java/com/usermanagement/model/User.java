package com.usermanagement.model;

public class User {
    private int id;
    private String fullName;
    private String email;
    private String phone;
    private String city;

    public User() {
    }

    public User(int id, String fullName, String email, String phone, String city) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.city = city;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }


    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String toFileString() {
        return id + "," + escape(fullName) + "," + escape(email) + "," + escape(phone) + "," + escape(city);
    }

    public static User fromFileString(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length < 5) {
            return null;
        }

        return new User(
                Integer.parseInt(parts[0]),
                unescape(parts[1]),
                unescape(parts[2]),
                unescape(parts[3]),
                unescape(parts[4])
        );
    }

    private String escape(String value) {
        return value == null ? "" : value.replace(",", "&#44;");
    }

    private static String unescape(String value) {
        return value == null ? "" : value.replace("&#44;", ",");
    }
}
package models;


import utilities.ConfigReader;

public class User {

    private final String username;
    private final String password;


    public User(String username, String password) {
        this.username = username;
        this.password = password;

    }


    public String getUsername() {

        return username;
    }

    public String getPassword() {

        return password;
    }


    public String getPhoneNumber() {

        return ConfigReader.get("phoneNumber");
    }
}

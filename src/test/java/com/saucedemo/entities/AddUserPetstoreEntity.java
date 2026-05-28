package com.saucedemo.entities;

import com.google.gson.JsonObject;


public class AddUserPetstoreEntity {


    private AddUserPetstoreEntity() {
    }


    public static JsonObject createBody(
            int id,
            String username,
            String firstName,
            String lastName,
            String email,
            String password,
            int userStatus) {

        JsonObject body = new JsonObject();
        body.addProperty("id", id);
        body.addProperty("username", username);
        body.addProperty("firstName", firstName);
        body.addProperty("lastName", lastName);
        body.addProperty("email", email);
        body.addProperty("password", password);
        body.addProperty("userStatus", userStatus);

        return body;
    }
}

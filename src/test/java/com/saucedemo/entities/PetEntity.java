package com.saucedemo.entities;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

public class PetEntity {

    private PetEntity() {
    }

    public static JsonObject createBody(int id, String name, String status) {
        JsonObject category = new JsonObject();
        category.addProperty("id", 1);
        category.addProperty("name", "dogs");

        JsonObject tag = new JsonObject();
        tag.addProperty("id", 1);
        tag.addProperty("name", "automation");

        JsonArray tags = new JsonArray();
        tags.add(tag);

        JsonArray photoUrls = new JsonArray();
        photoUrls.add("https://petstore.swagger.io/img/pet.png");

        JsonObject body = new JsonObject();
        body.addProperty("id", id);
        body.addProperty("name", name);
        body.add("category", category);
        body.add("photoUrls", photoUrls);
        body.add("tags", tags);
        body.addProperty("status", status);

        return body;
    }
}

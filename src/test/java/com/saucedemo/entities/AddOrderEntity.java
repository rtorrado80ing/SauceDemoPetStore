package com.saucedemo.entities;

import com.google.gson.JsonObject;

public class AddOrderEntity {

    private AddOrderEntity() {}

    public static JsonObject createBody(
            int petId,
            String shipDate,
            String status,
            boolean complete
    ) {
        JsonObject body = new JsonObject();
        body.addProperty("petId", petId);
        body.addProperty("shipDate", shipDate);
        body.addProperty("status", status);
        body.addProperty("complete", complete);
        return body;
    }
}

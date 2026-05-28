package com.saucedemo.endpoints;

public class PetstoreEndpoints {
    public static final String CREATE_USER = "/user?phone=3017174845";
    public static final String BASE_URL = "https://petstore.swagger.io/v2";
    public static final String FIND_AVAILABLE_PETS = "/pet/findByStatus?status=available";
    public static final String LOGOUT_USER = "/user/logout";
    public static final String CREATE_ORDER = "/store/order";
    public static final String PET = "/pet";
    public static final String PET_BY_ID = "/pet/%s";
    public static final String PET_BY_STATUS = "/pet/findByStatus?status=%s";
}


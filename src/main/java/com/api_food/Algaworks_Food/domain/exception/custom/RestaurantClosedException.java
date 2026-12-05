package com.api_food.Algaworks_Food.domain.exception.custom;

public class RestaurantClosedException extends BusinessException {

    private static final long serialVersionUID = 1L;

    public RestaurantClosedException(String restaurantName){
        super(String.format("The restaurant %s is not accepting orders", restaurantName));
    }
}

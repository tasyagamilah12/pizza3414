package com.example.pizza_3414.response.food

class FoodResponse {
    data class FoodResponse(
        val food_id : String,
        val food_name : String,
        val price : Int,
        val food_picture :String
    )

}
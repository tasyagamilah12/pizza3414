package com.example.pizza_3414.client

interface Api {
        @GET("food")
        fun getFood(): Call<ArratList><FoodRenponse>>

        @FormUrlEncoded
        @POST("account")
        @POST("login")
        fun postLogin(
            @Filed("username") username: String,
            @Filed("password") password: String
        ): Call<LoginResponse>

}

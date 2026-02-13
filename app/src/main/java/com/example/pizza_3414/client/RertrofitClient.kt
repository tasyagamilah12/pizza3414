package com.example.pizza_3414.client

object RertrofitClient {
    const val Base_URL = "http://192.168.100.87:80/rest_api3414/index.php/"

    val instance:Api by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(Base_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build();

        retrofit.create(Api::class.java)
    }
}
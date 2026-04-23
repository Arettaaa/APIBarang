package com.example.aplikasiapibarang;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    /* PENTING:
       1. Jika pakai EMULATOR Android Studio: gunakan "http://10.0.2.2:3000/"
       2. Jika pakai HP FISIK: gunakan IP Laptop kamu, misal "http://192.168.1.5:3000/"
       (Pastikan HP dan Laptop konek ke WiFi yang sama)
    */
    private static final String BASE_URL = "http://10.0.2.2:3000/";
    private static Retrofit retrofit = null;

    public static ApiService getApiService() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(ApiService.class);
    }
}
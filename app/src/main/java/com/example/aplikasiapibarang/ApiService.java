package com.example.aplikasiapibarang;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ApiService {

    // SESUAIKAN DENGAN app.get('/api/barang')
    @GET("api/barang")
    Call<List<Barang>> getSemuaBarang();

    // SESUAIKAN DENGAN app.post('/api/barang')
    @POST("api/barang")
    Call<Barang> tambahBarang(@Body Barang barang);

    // SESUAIKAN DENGAN app.put('/api/barang/:id')
    @PUT("api/barang/{id}")
    Call<Barang> updateBarang(@Path("id") String id, @Body Barang barang);

    // SESUAIKAN DENGAN app.delete('/api/barang/:id')
    @DELETE("api/barang/{id}")
    Call<Void> hapusBarang(@Path("id") String id);
}
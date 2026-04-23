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

    // 1. GET: Ambil semua data barang
    @GET("api/barang")
    Call<List<Barang>> getSemuaBarang();

    // 2. POST: Tambah data barang baru
    @POST("api/barang")
    Call<Barang> tambahBarang(@Body Barang barang);

    // 3. PUT: Update data barang berdasarkan ID
    // {id} akan diisi dengan ID dari MongoDB
    @PUT("api/barang/{id}")
    Call<Barang> updateBarang(@Path("id") String id, @Body Barang barang);

    // 4. DELETE: Hapus data barang berdasarkan ID
    @DELETE("api/barang/{id}")
    Call<Void> hapusBarang(@Path("id") String id);
}
package com.example.aplikasiapibarang; // Pastikan package ini sama dengan punyamu

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvBarang;
    private FloatingActionButton fabTambah;
    private BarangAdapter adapter;
    private List<Barang> listBarang = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Menyambungkan ke desain activity_main.xml

        // 1. Kenalkan ID dari XML ke Java
        rvBarang = findViewById(R.id.rvBarang);
        fabTambah = findViewById(R.id.fabTambah);

        // 2. Siapkan RecyclerView
        rvBarang.setLayoutManager(new LinearLayoutManager(this));

        // 3. Panggil data dari Database / API
        ambilDataDariApi();

        // 4. Jika tombol tambah (+) diklik, pindah ke layar Form
        fabTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, FormBarangActivity.class);
                startActivity(intent);
            }
        });
    }

    // Method untuk mengambil data dari MongoDB via Node.js
    private void ambilDataDariApi() {
        ApiService apiService = RetrofitClient.getApiService();
        Call<List<Barang>> call = apiService.getSemuaBarang();

        call.enqueue(new Callback<List<Barang>>() {
            @Override
            public void onResponse(Call<List<Barang>> call, Response<List<Barang>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    listBarang = response.body(); // Simpan data dari database ke dalam list

                    // Masukkan data ke Adapter
                    adapter = new BarangAdapter(listBarang);
                    rvBarang.setAdapter(adapter);

                    // Tangkap aksi kalau tombol Edit/Hapus di klik
                    adapter.setOnItemClickCallback(new BarangAdapter.OnItemClickCallback() {
                        @Override
                        public void onEditClicked(Barang data) {
                            // Pindah ke form edit sambil membawa data barang
                            Intent intent = new Intent(MainActivity.this, FormBarangActivity.class);
                            intent.putExtra("BARANG_ID", data.getId()); // Asumsi ada getId()
                            startActivity(intent);
                        }

                        @Override
                        public void onDeleteClicked(Barang data) {
                            hapusBarang(data.getId()); // Panggil method hapus
                        }
                    });

                } else {
                    Toast.makeText(MainActivity.this, "Gagal mengambil data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Barang>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error koneksi: " + t.getMessage(), Toast.LENGTH_LONG).show();
                Log.e("API_ERROR", t.getMessage());
            }
        });
    }

    // Method untuk menghapus data ke API
    private void hapusBarang(String id) {
        ApiService apiService = RetrofitClient.getApiService();
        Call<Void> call = apiService.hapusBarang(id);

        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(MainActivity.this, "Barang berhasil dihapus", Toast.LENGTH_SHORT).show();
                    ambilDataDariApi(); // Refresh list setelah dihapus
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Gagal menghapus data", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Supaya data selalu ter-refresh otomatis setelah kita nambah/ngedit barang dari FormBarangActivity
    @Override
    protected void onResume() {
        super.onResume();
        ambilDataDariApi();
    }
}
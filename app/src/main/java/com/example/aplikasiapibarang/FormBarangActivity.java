package com.example.aplikasiapibarang;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FormBarangActivity extends AppCompatActivity {

    private TextInputEditText etNamaBarang, etHarga, etStok, etDeskripsi;
    private MaterialButton btnSimpan;
    private MaterialToolbar toolbar;

    // Variabel untuk menyimpan ID barang jika sedang mode Edit
    private String idBarang = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_barang); // Menyambungkan ke desain XML

        // 1. Kenalkan ID dari XML ke Java
        etNamaBarang = findViewById(R.id.etNamaBarang);
        etHarga = findViewById(R.id.etHarga);
        etStok = findViewById(R.id.etStok);
        etDeskripsi = findViewById(R.id.etDeskripsi);
        btnSimpan = findViewById(R.id.btnSimpan);
        toolbar = findViewById(R.id.toolbarForm);

        // 2. Fungsi Tombol Back (Kembali) di Toolbar Atas
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Tutup layar form dan kembali ke layar sebelumnya
            }
        });

        // 3. Cek apakah ini mode EDIT atau TAMBAH
        // (Menerima data yang dikirim dari MainActivity saat tombol pensil diklik)
        if (getIntent().hasExtra("BARANG_ID")) {
            idBarang = getIntent().getStringExtra("BARANG_ID");
            toolbar.setTitle("Edit Barang");
            btnSimpan.setText("Update Barang");
            // opsional: Panggil fungsi untuk mengambil data barang berdasarkan ID lalu isi ke EditText
            // getDetailBarang(idBarang);
        } else {
            toolbar.setTitle("Tambah Barang Baru");
            btnSimpan.setText("Simpan Barang");
        }

        // 4. Aksi saat tombol SIMPAN diklik
        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                simpanData();
            }
        });
    }

    private void simpanData() {
        // Ambil teks yang diketik user
        String nama = etNamaBarang.getText().toString().trim();
        String hargaStr = etHarga.getText().toString().trim();
        String stokStr = etStok.getText().toString().trim();
        String deskripsi = etDeskripsi.getText().toString().trim();

        // Validasi: pastikan form tidak kosong
        if (nama.isEmpty() || hargaStr.isEmpty() || stokStr.isEmpty()) {
            Toast.makeText(this, "Nama, Harga, dan Stok harus diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Ubah harga dan stok menjadi angka
        int harga = Integer.parseInt(hargaStr);
        int stok = Integer.parseInt(stokStr);

        // Buat objek barang baru
        Barang barang = new Barang(nama, harga, stok, deskripsi);

        ApiService apiService = RetrofitClient.getApiService();
        Call<Barang> call;

        // Cek jika idBarang ada isinya, berarti UPDATE. Jika kosong, berarti CREATE (Tambah baru)
        if (idBarang != null) {
            call = apiService.updateBarang(idBarang, barang);
        } else {
            call = apiService.tambahBarang(barang);
        }

        // Kirim ke API
        call.enqueue(new Callback<Barang>() {
            @Override
            public void onResponse(Call<Barang> call, Response<Barang> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(FormBarangActivity.this, "Berhasil disimpan!", Toast.LENGTH_SHORT).show();
                    finish(); // Tutup layar dan kembali ke daftar barang
                } else {
                    Toast.makeText(FormBarangActivity.this, "Gagal menyimpan data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Barang> call, Throwable t) {
                Toast.makeText(FormBarangActivity.this, "Error koneksi: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
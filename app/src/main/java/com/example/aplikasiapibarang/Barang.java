package com.example.aplikasiapibarang;

import com.google.gson.annotations.SerializedName;

public class Barang {
    @SerializedName("_id")
    private String id;

    @SerializedName("nama_barang")
    private String nama_barang;

    @SerializedName("harga")
    private int harga;

    @SerializedName("stok")
    private int stok;

    @SerializedName("deskripsi")
    private String deskripsi;

    // --- Constructor (Penting untuk membuat objek baru) ---
    public Barang(String nama_barang, int harga, int stok, String deskripsi) {
        this.nama_barang = nama_barang;
        this.harga = harga;
        this.stok = stok;
        this.deskripsi = deskripsi;
    }

    // --- Getter & Setter Lengkap ---
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNamaBarang() { return nama_barang; }
    public void setNamaBarang(String nama_barang) { this.nama_barang = nama_barang; }

    public int getHarga() { return harga; }
    public void setHarga(int harga) { this.harga = harga; }

    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
}
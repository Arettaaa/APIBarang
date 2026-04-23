package com.example.aplikasiapibarang; // Pastikan package ini sesuai dengan punyamu ya

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class BarangAdapter extends RecyclerView.Adapter<BarangAdapter.BarangViewHolder> {

    private List<Barang> listBarang;
    private OnItemClickCallback onItemClickCallback;

    // Interface untuk menangani klik tombol Edit dan Hapus
    public interface OnItemClickCallback {
        void onEditClicked(Barang data);
        void onDeleteClicked(Barang data);
    }

    // Method untuk memasang listener dari MainActivity
    public void setOnItemClickCallback(OnItemClickCallback onItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback;
    }

    // Constructor Adapter
    public BarangAdapter(List<Barang> listBarang) {
        this.listBarang = listBarang;
    }

    @NonNull
    @Override
    public BarangViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Menyambungkan dengan desain XML yang sudah kita buat tadi
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_barang, parent, false);
        return new BarangViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BarangViewHolder holder, int position) {
        Barang barang = listBarang.get(position);

        // Memasukkan teks ke komponen UI
        holder.tvNamaBarang.setText(barang.getNamaBarang());
        holder.tvStok.setText("Stok: " + barang.getStok());
        holder.tvDeskripsi.setText(barang.getDeskripsi());

        // Format harga ke Rupiah biar cantik seperti desain (misal: Rp 35.000)
        // Asumsi getHarga() mengembalikan tipe int atau double
        try {
            NumberFormat formatRupiah = NumberFormat.getNumberInstance(new Locale("in", "ID"));
            String hargaDiformat = formatRupiah.format(barang.getHarga());
            holder.tvHarga.setText("Rp " + hargaDiformat);
        } catch (Exception e) {
            holder.tvHarga.setText("Rp " + barang.getHarga()); // Fallback kalau error
        }

        // Menangani aksi klik tombol EDIT
        holder.btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (onItemClickCallback != null) {
                    onItemClickCallback.onEditClicked(listBarang.get(holder.getAdapterPosition()));
                }
            }
        });

        // Menangani aksi klik tombol HAPUS
        holder.btnHapus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (onItemClickCallback != null) {
                    onItemClickCallback.onDeleteClicked(listBarang.get(holder.getAdapterPosition()));
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return listBarang.size();
    }

    // Inner Class untuk menghubungkan ID dari XML
    public class BarangViewHolder extends RecyclerView.ViewHolder {
        TextView tvNamaBarang, tvHarga, tvStok, tvDeskripsi;
        MaterialButton btnEdit, btnHapus;

        public BarangViewHolder(@NonNull View itemView) {
            super(itemView);
            // Mencari ID sesuai dengan item_barang.xml
            tvNamaBarang = itemView.findViewById(R.id.tvNamaBarang);
            tvHarga = itemView.findViewById(R.id.tvHarga);
            tvStok = itemView.findViewById(R.id.tvStok);
            tvDeskripsi = itemView.findViewById(R.id.tvDeskripsi);

            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnHapus = itemView.findViewById(R.id.btnHapus);
        }
    }
}
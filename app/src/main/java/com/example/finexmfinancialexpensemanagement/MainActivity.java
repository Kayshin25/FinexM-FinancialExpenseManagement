package com.example.finexmfinancialexpensemanagement;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    static final int REQUEST_TAMBAH = 100;

    RecyclerView rvPengeluaran;
    FloatingActionButton btnTambah;

    ArrayList<Expense> listExpense;
    ExpenseAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvPengeluaran = findViewById(R.id.rvPengeluaran);
        btnTambah = findViewById(R.id.btnTambah);

        listExpense = new ArrayList<>();
        adapter = new ExpenseAdapter(listExpense);

        rvPengeluaran.setLayoutManager(new LinearLayoutManager(this));
        rvPengeluaran.setAdapter(adapter);

        btnTambah.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NewExpense.class);
            startActivityForResult(intent, REQUEST_TAMBAH);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_TAMBAH && resultCode == RESULT_OK && data != null) {

            String tanggal = data.getStringExtra("tanggal");
            String kategori = data.getStringExtra("kategori");
            String keterangan = data.getStringExtra("keterangan");
            int jumlah = data.getIntExtra("jumlah", 0);

            listExpense.add(new Expense(tanggal, kategori, keterangan, jumlah));
            adapter.notifyItemInserted(listExpense.size() - 1);
        }
    }
}

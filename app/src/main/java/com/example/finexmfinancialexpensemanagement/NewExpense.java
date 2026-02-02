package com.example.finexmfinancialexpensemanagement;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NewExpense extends AppCompatActivity {

    EditText etTanggal, etKategori, etKeterangan, etJumlah;
    Button btnSimpan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_expense);

        etTanggal = findViewById(R.id.etTanggal);
        etKategori = findViewById(R.id.etKategori);
        etKeterangan = findViewById(R.id.etKeterangan);
        etJumlah = findViewById(R.id.etJumlah);
        btnSimpan = findViewById(R.id.btnSimpan);

        btnSimpan.setOnClickListener(v -> {
            String tanggal = etTanggal.getText().toString().trim();
            String kategori = etKategori.getText().toString().trim();
            String keterangan = etKeterangan.getText().toString().trim();
            String jumlahStr = etJumlah.getText().toString().trim();

            // VALIDASI KOSONG
            if (tanggal.isEmpty() || kategori.isEmpty() || jumlahStr.isEmpty()) {
                Toast.makeText(this, "Tanggal, kategori, dan jumlah wajib diisi", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                // PARSE DULU
                int jumlah = Integer.parseInt(jumlahStr);

                // VALIDASI JUMLAH
                if (jumlah <= 0) {
                    Toast.makeText(this, "Jumlah harus lebih dari 0", Toast.LENGTH_SHORT).show();
                    return;
                }

                // VALIDASI FORMAT TANGGAL (opsional - lebih fleksibel)
                if (!isValidDate(tanggal)) {
                    Toast.makeText(this, "Format tanggal tidak valid. Gunakan format: YYYY-MM-DD", Toast.LENGTH_SHORT).show();
                    return;
                }

                // KIRIM DATA KE MAIN
                Intent intent = new Intent();
                intent.putExtra("tanggal", tanggal);
                intent.putExtra("kategori", kategori);
                intent.putExtra("keterangan", keterangan.isEmpty() ? "-" : keterangan);
                intent.putExtra("jumlah", jumlah);

                setResult(RESULT_OK, intent);
                finish(); // kembali ke MainActivity

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Jumlah harus angka", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean isValidDate(String date) {
        // Validasi sederhana untuk format tanggal
        // Bisa diubah sesuai kebutuhan
        return date.matches("\\d{4}-\\d{2}-\\d{2}") ||
                date.matches("\\d{2}/\\d{2}/\\d{4}") ||
                !date.isEmpty(); // untuk format lainnya
    }
}
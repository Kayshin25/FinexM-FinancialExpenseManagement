package com.example.finexmfinancialexpensemanagement;

public class Expense {
    String tanggal, kategori, keterangan;
    int jumlah;

    public Expense(String tanggal, String kategori, String keterangan, int jumlah) {
        this.tanggal = tanggal;
        this.kategori = kategori;
        this.keterangan = keterangan;
        this.jumlah = jumlah;
    }
}

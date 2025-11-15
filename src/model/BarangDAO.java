/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Kelas BarangDAO berfungsi sebagai Data Access Object (DAO)
 * yang mengelola penyimpanan data barang dalam bentuk list (ArrayList).
 * 
 * Kelas ini mensimulasikan fungsi database sederhana yang
 * memungkinkan penambahan, pengubahan, penghapusan dan pengambilan data barang.
 */
public class BarangDAO {
    
     // Menyimpan daftar barang dalam bentuk List
    private List<Barang> dataBarang;
    
     /**
     * Konstruktor BarangDAO yang menginisialisasi list dataBarang
     * sebagai ArrayList kosong.
     */

    public BarangDAO() {
        dataBarang = new ArrayList<>();
    }
    
     /**
     * Metode untuk menambah barang baru ke dalam daftar.
     *
     */

    public void tambah(Barang b) {
        dataBarang.add(b); // objek Barang yang akan ditambahkan
    }
    
    /**
     * Metode untuk memperbarui data barang pada indeks tertentu.
     *
     * index posisi data dalam list yang ingin diperbarui
     * b     objek Barang baru yang menggantikan data lama
     */

    public void update(int index, Barang b) {
        dataBarang.set(index, b);
    }

    /**
     * Metode untuk menghapus data barang dari list berdasarkan indeks.
     *
     */
    
    public void hapus(int index) {
        dataBarang.remove(index); // index posisi data yang akan dihapus
    }
    
    /**
     * Mengambil seluruh data barang yang tersimpan.
     *
     */

    public List<Barang> getAll() {
        return dataBarang; //  List yang berisi semua objek Barang
    }
}


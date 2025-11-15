/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Kelas Barang merepresentasikan data sebuah barang dalam sistem inventaris.
 * Kelas ini berisi atribut dasar seperti kode barang, nama barang,
 * jumlah stok, dan harga barang.
 */
public class Barang {
    
     // Kode unik untuk mengidentifikasi barang
    private String kode;
    
    // Nama barang
    private String nama;
    
    // Jumlah stok barang
    private int jumlah;
    
    // Harga barang per satuan
    private double harga;

    /**
     * Konstruktor untuk membuat objek Barang baru dengan nilai awal.
     *
     */
    public Barang(String kode, String nama, int jumlah, double harga) {
        this.kode = kode; // kode unik barang
        this.nama = nama; // nama barang
        this.jumlah = jumlah; // jumlah stok barang
        this.harga = harga;  //  harga barang per satuan
    }

    
    /**
     * Mengambil nilai kode barang.
     *
     */
    public String getKode() {
        return kode; // kode barang
    }
    
     /**
     * Mengubah nilai kode barang.
     *
     */

    public void setKode(String kode) {
        this.kode = kode; // kode barang baru
    }
    
    /**
     * Mengambil nilai nama barang.
     */

    public String getNama() {
        return nama; // nama barang
    }
    
    /**
     * Mengubah nilai nama barang.
     */

    public void setNama(String nama) {
        this.nama = nama; // nama barang baru
    }
    
    /**
     * Mengambil jumlah stok barang.
     */

    public int getJumlah() {
        return jumlah; // jumlah stok
    }
    
    /**
     * Mengubah jumlah stok barang.
     */

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah; // jumlah stok baru
    }
    
     /**
     * Mengambil harga barang.
     */

    public double getHarga() {
        return harga; // harga barang
    }
    
    /**
     * Mengubah harga barang.
     */

    public void setHarga(double harga) {
        this.harga = harga; // harga barang baru
    }
}


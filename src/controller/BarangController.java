package controller;

import model.Barang;
import model.BarangDAO;
import view.FormInventaris;

/**
 * Kelas BarangController berfungsi sebagai penghubung (controller)
 * antara FormInventaris (view) dan BarangDAO (model).
 * 
 * Controller ini menangani proses:
 * - Insert data barang
 * - Update data barang
 * - Delete data barang
 * - Menampilkan data ke tabel pada form
 */
public class BarangController {
    
    // Objek DAO untuk mengelola data barang
    private BarangDAO dao;
    
    // Referensi ke tampilan (form)
    private FormInventaris view;

     /**
     * Konstruktor controller yang menerima referensi form (view)
     * dan menginisialisasi objek DAO.
     *
     */
    public BarangController(FormInventaris view) {
        this.view = view; // view objek FormInventaris yang digunakan sebagai tampilan
        dao = new BarangDAO();
    }

    
    /**
     * Method untuk menambahkan barang baru berdasarkan inputan dari form.
     * Data diambil dari text field pada view, lalu dibuat objek Barang.
     */
    public void insert() {
        Barang b = new Barang(
                view.getTxtKode().getText(), // Mengambil kode barang dari form
                view.getTxtNama().getText(),  // Mengambil nama barang dari form
                Integer.parseInt(view.getTxtJumlah().getText()),  // Mengambil jumlah dan mengubah ke int
                Double.parseDouble(view.getTxtHarga().getText())  // Mengambil harga dan mengubah ke double
        );
        dao.tambah(b);  // Menyimpan barang ke DAO
    }

    
     /**
     * Method untuk mengupdate data barang pada indeks tertentu.
     * Data baru diambil dari form dan menggantikan data lama pada DAO.
     * row indeks baris yang akan diperbarui
     */
    public void update(int row) {
        Barang b = new Barang(
                view.getTxtKode().getText(),
                view.getTxtNama().getText(),
                Integer.parseInt(view.getTxtJumlah().getText()),
                Double.parseDouble(view.getTxtHarga().getText())
        );
        dao.update(row, b);
    }
    
    /**
     * Method untuk menghapus data barang pada indeks tertentu.
     */
    public void delete(int row) {
        dao.hapus(row); // row indeks data yang ingin dihapus
    }
    
    /**
     * Method untuk menampilkan ulang seluruh data barang ke tabel di form.
     * Tabel dikosongkan terlebih dahulu, lalu diisi dari data di DAO.
     */
    public void tampilTabel() {
        view.getModel().setRowCount(0); // Kosongkan tabel
        for (Barang b : dao.getAll()) {  // Loop seluruh barang
            Object[] o = {
                b.getKode(), // Kolom 1: kode barang
                b.getNama(), // Kolom 2: nama barang
                b.getJumlah(), // Kolom 3: jumlah stok
                b.getHarga()    // Kolom 4: harga
            };
            view.getModel().addRow(o); // Tambahkan ke tabel
        }
    }
    
     /**
     * Method bawaan NetBeans yang belum diimplementasikan.
     * Saat dipanggil, akan menampilkan pesan UnsupportedOperationException.
     */
    public void delete() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

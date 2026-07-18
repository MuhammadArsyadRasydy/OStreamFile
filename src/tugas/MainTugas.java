/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas;
// Nama : [Muhammad Arsyad Rasydy]
// NPM  : [2210010509]
/**
 *
 * @author User
 */
public class MainTugas {
    public static void main(String[] args) {
        String[] kategori = {"Elektronik", "Pakaian", "Perabotan", "Alat Tulis"};
        System.out.println("== Kategori Barang Toko ==");
        for (String k : kategori) {
            System.out.println("- " + k);
        }
        System.out.println();

        Gudang gudangAwal = new Gudang("barang.txt");
        gudangAwal.tambahBarang(new Barang("Laptop Asus", 7500000.0, 5));
        gudangAwal.tambahBarang(new Barang("Mouse Wireless", 150000.0, 20));
        gudangAwal.tambahBarang(new Barang("Kemeja Flanel", 125000.0, 15));
        gudangAwal.tambahBarang(new Barang("Meja Belajar", 450000.0, 4));
        gudangAwal.tambahBarang(new Barang("Buku Tulis", 5000.0, 100));

        gudangAwal.tampilkanSemua();
        gudangAwal.simpanKeBerkas();
        System.out.println();

        Gudang gudangMuat = new Gudang("barang.txt");
        gudangMuat.muatDariBerkas();
        gudangMuat.tampilkanSemua();
        
        System.out.println("\nTotal Nilai Persediaan Gudang: Rp " + gudangMuat.totalNilai());
    }
}
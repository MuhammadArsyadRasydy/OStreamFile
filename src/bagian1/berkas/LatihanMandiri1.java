/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bagian1.berkas;
import java.io.File;
import java.io.IOException;
/**
 *
 * @author User
 */
public class LatihanMandiri1 {
    public static void main(String[] args) {
        // Jawaban No. 1: Cek keberadaan dan ukuran berkas
        System.out.println("== No 1 ==");
        File laporan = new File("laporan.txt");
        if (laporan.exists()) {
            System.out.println("Berkas ada, ukuran: " + laporan.length() + " byte");
        } else {
            System.out.println("Berkas laporan.txt tidak ditemukan.");
        }

        // Jawaban No. 2: Membuat folder menggunakan mkdir()
        System.out.println("\n== No 2 ==");
        File folder = new File("arsip");
        if (folder.mkdir()) {
            System.out.println("Folder 'arsip' berhasil dibuat.");
        } else {
            System.out.println("Gagal membuat folder 'arsip' (mungkin sudah ada).");
        }

        // Jawaban No. 3: Buat lalu hapus berkas
        System.out.println("\n== No 3 ==");
        File sementara = new File("sementara.txt");
        try {
            sementara.createNewFile();
            System.out.println("Sebelum dihapus, ada? " + sementara.exists());
            sementara.delete();
            System.out.println("Sesudah dihapus, ada? " + sementara.exists());
        } catch (IOException e) {
            System.out.println("Kesalahan: " + e.getMessage());
        }
    }
}

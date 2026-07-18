/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bagian2.bacatulis;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
/**
 *
 * @author User
 */
public class LatihanMandiri2 {
    public static void main(String[] args) {
        // Jawaban No. 1: Tulis 5 nama hari ke berkas hari.txt
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat"};
        try (PrintWriter penulis = new PrintWriter(new FileWriter("hari.txt"))) {
            for (String h : hari) {
                penulis.println(h);
            }
            System.out.println("Berhasil menulis 5 nama hari ke hari.txt");
        } catch (IOException e) {
            System.out.println("Gagal menulis: " + e.getMessage());
        }

        // Jawaban No. 2: Menambah (append) 2 nama hari tanpa menghapus isi
        // Parameter true digunakan agar data ditambahkan di akhir
        try (PrintWriter penulis = new PrintWriter(new FileWriter("hari.txt", true))) {
            penulis.println("Sabtu");
            penulis.println("Minggu");
            System.out.println("Berhasil menambahkan 2 nama hari ke hari.txt");
        } catch (IOException e) {
            System.out.println("Gagal menambah: " + e.getMessage());
        }

        // Jawaban No. 1 (Lanjutan) & No. 3: Baca berkas dan hitung jumlah baris
        System.out.println("\n== Isi Berkas hari.txt ==");
        int jumlah = 0;
        try (BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"))) {
            String baris;
            while ((baris = pembaca.readLine()) != null) { //
                System.out.println(baris);
                jumlah++;
            }
            System.out.println("\nJumlah baris: " + jumlah);
        } catch (IOException e) {
            System.out.println("Gagal membaca: " + e.getMessage());
        }
    }
}

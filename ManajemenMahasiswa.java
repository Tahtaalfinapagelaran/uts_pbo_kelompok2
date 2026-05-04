/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts_pbo_kelompok2;

/**
 *
 * @author Tahta Alfina Pagelaran
 * NIM: 25104410040
 * Kelas: Teknik Informatika 2B
 */

import java.util.Scanner;

public class ManajemenMahasiswa {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        //Array of Object
        Mahasiswa[] daftarMhs = new Mahasiswa[10];
        int counter = 0;
        int pilihan;
        
        //menu berulang
        do{
            System.out.println("\n=== MENU MANAJEMEN MAHASISWA ===");
            System.out.println("1. Tambah Mahasiswa");
            System.out.println("2. Tampilkan Semua Mahasiswa");
            System.out.println("3. Cari Mahasiwa berdasarkan NIM");
            System.out.println("4. Tampilkan Mahasiswa yang Lulus");
            System.out.println("5. Naikkan Semester Semua Mahasiswa");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();
            
            switch (pilihan){
                case 1:
                    if (counter < 10){
                        System.out.println("\n=== Tambah Mahasiswa ===");
                        //menggunakan constructor overloading
                        System.out.print("Masukkan NIM           : "); String nim =  input.nextLine();
                        System.out.print("Masukkan Nama          : "); String nama = input.nextLine();
                        System.out.print("Masukkan Jurusan       : "); String jurusan = input.nextLine();
                        System.out.print("Masukkan Semester (1-8): "); int semester = input.nextInt();
                        System.out.print("Masukkan IPK (0.0-4.0) : "); double ipk = input.nextDouble();
                        input.nextLine();
                        
                        //validasi sederhana
                        if (nim.isEmpty()){
                            System.out.println("NIM tidak boleh kosong!");
                        } else if (ipk < 0.0 || ipk > 4.0){
                            System.out.println("IPK antara 0.0-4.0!");
                        } else if (semester < 1 || semester > 8){
                            System.out.println("Semester antara 1-8!");
                        } else {
                            //menggunakan overloading constructor
                            daftarMhs[counter] = new Mahasiswa(nim, nama, jurusan, semester, ipk);
                            counter++;
                            System.out.println("Data berhasil disimpan");
                        }
                    } else {
                        System.out.println("Kapasitas penuh!");
                    } break;
                    
                case 2:
                    if (counter == 0){
                        System.out.println("Data masih kosong");
                    } else {
                        //menggunakan for loop
                        for (int i = 0; i < counter; i++) {
                        //menampilkan array of object + method
                        daftarMhs[i].tampilData(i == 0);
                        } 
                    } break;
                
                case 3:
                    System.out.print("Masukkan NIM yang dicari: ");
                    String cariNim = input.nextLine();
                    boolean ditemukan = false;
                    for (int i = 0; i < counter; i++) {
                       if (daftarMhs[i].getNim().equals(cariNim)){
                           daftarMhs[i].tampilData(true);
                           ditemukan = true;
                           break;
                       } 
                    } if (!ditemukan) System.out.println("Mahasiswa dengan NIM " + cariNim+ " tidak ditemukan");
                    break;
                    
                case 4:
                    System.out.println("\n=== DAFTAR MAHASISWA LULUS ===");
                    boolean Lulus = false;
                    for (int i = 0; i < counter; i++) {
                        if (daftarMhs[i].isLulus()) {
                            daftarMhs[i].tampilData();
                            Lulus = true;
                        }
                    } if (!Lulus) System.out.println("Tidak ada mahasiswa yang lulus");
                      break;
                      
                case 5:
                    if (counter == 0) {
                        System.out.println("Data kosong");
                    } else {
                        for (int i = 0; i < counter; i++) {
                            //panggil method
                            daftarMhs[i].naikSemester();
                        }
                        System.out.println("Proses kenaikan semester selesai");
                    } break;
                    
                case 6:
                    System.out.println("Terima kasih! Program selesai");
                    break;
                    
                default:
                    System.out.println("Pilihan tidak valid!");
            }           
        } while(pilihan !=6);
    }
}

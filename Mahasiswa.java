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
public class Mahasiswa {
    
    //atribut(private)(encapsulation)
    private String nim, nama, jurusan;
    private int semester;
    private double ipk;
    
    //constructor overloading
    
    //constructor default
    public Mahasiswa(){
        this.nim = "";
        this.nama = "";
        this.jurusan = "";
        this.semester = 0;
        this.ipk = 0.0;
    }
    
    //constructor dengan parameter nim dan nama
    public Mahasiswa(String nim, String nama){
        this.nim = nim;
        this.nama = nama;
        this.jurusan = "-";
        this.semester = 1;
        this.ipk = 0.0;
    }
    
    //constructor dengan semua parameter
    public Mahasiswa (String nim, String nama, String jurusan, int semester, double ipk){
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.semester = semester;
        this.ipk = ipk;
    }
    
    //method overloading
    
    //method pertama
     public void tampilData(){
        System.out.println("NIM     : "+nim);
        System.out.println("Nama    : "+nama);
        System.out.println("Jurusan : "+jurusan);
        System.out.println("Semester: "+semester);
        System.out.println("IPK     : "+ipk+"\n");
    }
    
    //method kedua (boolean denganHeader)
     public void tampilData(boolean denganHeader){
        if (denganHeader){
            System.out.println("\n=== DATA MAHASISWA ===");
        }
        tampilData();
     }
     
    //method tambahan
    public boolean isLulus(){
        return ipk >= 3.0;
    }
    
    public void naikSemester(){
        if (semester < 8){
        semester++;
        }
    }
     
    //getter and setter
    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }
}
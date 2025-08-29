/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author RPL1-23
 */
public class Mahasiswa {
    String namaMhs;
    Matakuliah[] mk;

    // Konstruktor default
    public Mahasiswa() {
        this.namaMhs = "";
        this.mk = new Matakuliah[0]; // inisialisasi array kosong
    }

    // Konstruktor dengan parameter
    public Mahasiswa(String nm, Matakuliah[] kul) {
        this.namaMhs = nm;
        this.mk = kul;
    }

    // Method untuk menampilkan data mahasiswa dan semua matakuliah
    public void tampilData() {
        System.out.println("Nama Mahasiswa: " + namaMhs);
        System.out.println("Daftar Matakuliah:");
        for (int i = 0; i < mk.length; i++) {
            System.out.println("Matakuliah ke-" + (i+1) + ":");
            mk[i].tampilData(); // panggil tampilData dari Matakuliah
            System.out.println();
        }
    }
}


    


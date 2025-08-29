/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author RPL1-23
 */
public class Matakuliah {
    String namaMk;
    int sks;

    // Konstruktor default
    public Matakuliah() {
        this.namaMk = "";
        this.sks = 0;
    }

    // Konstruktor dengan parameter
    public Matakuliah(String namaMk, int sks) {
        this.namaMk = namaMk;
        this.sks = sks;
    }

    // Method untuk menampilkan data matakuliah
    public void tampilData() {
        System.out.println("Nama Matakuliah: " + namaMk);
        System.out.println("Jumlah SKS: " + sks);
    }
}



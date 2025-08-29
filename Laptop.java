/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author RPL1-23
 */
public class Laptop {
    public String merk;
    public Processor proc;

    // Konstruktor default
    public Laptop() {
        this.merk = "";
        this.proc = new Processor(); // inisialisasi dengan objek Processor default
    }

    // Konstruktor dengan parameter
    public Laptop(String merk, Processor proc) {
        this.merk = merk;
        this.proc = proc;
    }

    // Method untuk menampilkan data
    public void tampilData() {
        System.out.println("Merk Laptop: " + merk);
        proc.tampilData(); // memanggil method dari class Processor
    }
}
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author RPL1-23
 */
public class Processor {
    public void main 
    String merk;
    double cache;
    double clock;

    // Konstruktor default
    public Processor() {
        this.merk = "";
        this.cache = 0.0;
        this.clock = 0.0;
    }

    // Konstruktor dengan parameter
    public Processor(String merk, double cache, double clock) {
        this.merk = merk;
        this.cache = cache;
        this.clock = clock;
    }

    // Method untuk menampilkan data
    public void tampilData() {
        System.out.println("Merk Processor: " + merk);
        System.out.println("Cache: " + cache + " MB");
        System.out.println("Clock Speed: " + clock + " GHz");
    }
}

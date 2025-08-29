/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Main;

/**
 *
 * @author RPL1-23
 */
public class Main {
    public static void main(String[] args) {
        // Membuat objek Processor
        Processor proc1 = new Processor("Intel Core i7", 12, 3.5);

        // Membuat objek Laptop dengan processor tersebut
        Laptop laptop1 = new Laptop("ASUS ROG", proc1);

        // Menampilkan data Laptop
        laptop1.tampilData();
    }
}
 


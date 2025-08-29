/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author RPL1-23
 */
public class RelasiMahasiswaMain {
     public static void main(String[] args) {
        // Buat array Matakuliah
        Matakuliah[] matkul = new Matakuliah[2];
        matkul[0] = new Matakuliah("Pemrograman Java", 3);
        matkul[1] = new Matakuliah("Struktur Data", 2);

        // Buat Mahasiswa
        Mahasiswa mhs = new Mahasiswa("Rizki Ramadhan", matkul);

        // Tampilkan data
        mhs.tampilData();
    }
}
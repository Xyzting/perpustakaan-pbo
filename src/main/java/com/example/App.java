package com.example;

import java.util.ArrayList;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Perpustakaan perpus = new Perpustakaan("Perpustakaan Reyhan");
        
        ArrayList<Buku> listBuku = new ArrayList<>();

        listBuku.add(new Buku("001", "White Nights", "Fyodor Dostoyevsky"));
        listBuku.add(new Buku("002", "Dunia Sophie", "Jostein Gaarder"));
        listBuku.add(new Buku("003", "Seporsi Mie Ayam Sebelum Mati", "Brian Khrisna"));
        listBuku.add(new Buku("004", "POWER", "Robert Greene"));

        for (Buku buku : listBuku) {
            perpus.tambahBuku(buku);
        }

        perpus.tampilkanKoleksiBuku();

        Anggota a1 = new Anggota("A001", "Arya");
        Anggota a2 = new Anggota("A002", "Ramdan");

        System.out.println("\n=== Proses Peminjaman Buku ===");
        perpus.pinjamBuku(a1.idAnggota, "001"); 
        perpus.pinjamBuku(a2.idAnggota, "002"); 
        perpus.pinjamBuku(a2.idAnggota, "004"); 

        perpus.tampilkanKoleksiBuku();

        System.out.println("\n=== Proses Peminjaman Buku Gagal ===");
        perpus.pinjamBuku(a2.idAnggota, "001"); 
        perpus.pinjamBuku(a2.idAnggota, "005"); 


        perpus.tampilkanLogPeminjaman();
    }
}

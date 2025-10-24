package com.example;

import java.util.ArrayList;

public class Perpustakaan {
    String nama;
    ArrayList<Buku> koleksiBuku;
    ArrayList<String> daftarPeminjaman;

    public Perpustakaan(String nama) {
        this.nama = nama;
        this.koleksiBuku = new ArrayList<>();
        this.daftarPeminjaman = new ArrayList<>();
    }

    public void tambahBuku(Buku buku) {
        koleksiBuku.add(buku);
    }

    Buku cariBuku(String isbn) {
        for (Buku b : koleksiBuku) {
            if (b.isbn.equals(isbn)) {
                return b;
            }
        }
        return null;
    }

    public void pinjamBuku(String idAnggota, String isbn) {
        Buku buku = cariBuku(isbn);
        if (buku == null) {
            System.out.println("Buku dengan ISBN \"" + isbn + "\" tidak ditemukan...");
        } else if (buku.statusDipinjam) {
            System.out.println("Buku \"" + buku.judul + "\" sedang dipinjam.");
        } else {
            buku.statusDipinjam = true;
            daftarPeminjaman.add(idAnggota + " - " + buku.judul);
            System.out.println("Buku \"" + buku.judul + "\" berhasil dipinjam oleh ID Anggota: " + idAnggota);
        }
    }

    public void tampilkanKoleksiBuku() {
        System.out.println("\nKoleksi Buku di Perpustakaan " + nama + ":");
        for (Buku b : koleksiBuku) {
            String status = b.statusDipinjam ? "Dipinjam" : "Tersedia";
            System.out.println("- " + b.judul + " | ISBN: " + b.isbn + " | Pengarang: " + b.pengarang + " | Status: " + status);
        }
    }

    public void tampilkanLogPeminjaman() {
        System.out.println("\nLog Peminjaman Buku:");
        if (daftarPeminjaman.isEmpty()) {
            System.out.println("(Belum ada peminjaman)");
        } else {
            for (String log : daftarPeminjaman) {
                System.out.println("- " + log);
            }
        }
    }
}

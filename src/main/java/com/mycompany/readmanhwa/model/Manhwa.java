package com.mycompany.readmanhwa.model;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.Year;

/**
 * Kelas induk yang menyimpan data umum setiap manhwa.
 * Seluruh subclass dapat disimpan menggunakan Object Serialization.
 */
public abstract class Manhwa implements Serializable {

    private static final long serialVersionUID = 1L;

    private String judul;
    private String penerbit;
    private int tahunTerbit;
    private double rating;
    private int chapter;
    private String status;
    private String sinopsis;
    private String genre;
    private boolean favorit;
    private LocalDate tanggalDitambahkan = LocalDate.now();

    private static int totalManhwa = 0;

    /** Membentuk objek manhwa dan memvalidasi seluruh data awal. */
    public Manhwa(String judul, String penerbit, int tahunTerbit, double rating,
                  int chapter, String status, String sinopsis, String genre) {
        setJudul(judul);
        setPenerbit(penerbit);
        setTahunTerbit(tahunTerbit);
        setRating(rating);
        setChapter(chapter);
        setStatus(status);
        setSinopsis(sinopsis);
        setGenre(genre);
        totalManhwa++;
    }

    public String getJudul() { return judul; }
    public String getPenerbit() { return penerbit; }
    public int getTahunTerbit() { return tahunTerbit; }
    public double getRating() { return rating; }
    public int getChapter() { return chapter; }
    public String getStatus() { return status; }
    public String getSinopsis() { return sinopsis; }
    public String getGenre() { return genre; }
    public boolean isFavorit() { return favorit; }
    public LocalDate getTanggalDitambahkan() { return tanggalDitambahkan; }

    public static int getTotalManhwa() { return totalManhwa; }

    public void setJudul(String judul) {
        if (judul == null || judul.trim().isEmpty()) {
            throw new IllegalArgumentException("Judul tidak boleh kosong.");
        }
        this.judul = judul.trim();
    }

    public void setPenerbit(String penerbit) {
        if (penerbit == null || penerbit.trim().isEmpty()) {
            throw new IllegalArgumentException("Penerbit tidak boleh kosong.");
        }
        this.penerbit = penerbit.trim();
    }

    public void setTahunTerbit(int tahunTerbit) {
        int tahunSekarang = Year.now().getValue();
        if (tahunTerbit < 1900 || tahunTerbit > tahunSekarang) {
            throw new IllegalArgumentException("Tahun terbit harus antara 1900 dan " + tahunSekarang + ".");
        }
        this.tahunTerbit = tahunTerbit;
    }

    public void setRating(double rating) {
        if (Double.isNaN(rating) || rating < 0 || rating > 10) {
            throw new IllegalArgumentException("Rating harus berada di antara 0 sampai 10.");
        }
        this.rating = rating;
    }

    public void setChapter(int chapter) {
        if (chapter < 1) {
            throw new IllegalArgumentException("Jumlah chapter minimal 1.");
        }
        this.chapter = chapter;
    }

    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status tidak boleh kosong.");
        }
        this.status = status.trim();
    }

    public void setSinopsis(String sinopsis) {
        if (sinopsis == null || sinopsis.trim().isEmpty()) {
            throw new IllegalArgumentException("Sinopsis tidak boleh kosong.");
        }
        this.sinopsis = sinopsis.trim();
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Genre tidak boleh kosong.");
        }
        this.genre = genre.trim();
    }

    public void setFavorit(boolean favorit) {
        this.favorit = favorit;
    }

    public void setTanggalDitambahkan(LocalDate tanggalDitambahkan) {
        if (tanggalDitambahkan == null || tanggalDitambahkan.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Tanggal ditambahkan tidak boleh kosong atau di masa depan.");
        }
        this.tanggalDitambahkan = tanggalDitambahkan;
    }

    /** Menghasilkan ringkasan teks yang ditampilkan oleh ListView JavaFX. */
    @Override
    public String toString() {
        String tandaFavorit = favorit ? " [Favorit]" : "";
        return judul + "  |  " + status + "  |  Rating: " + String.format("%.1f", rating) + tandaFavorit;
    }

    /** Menampilkan detail objek ke terminal, dipertahankan dari versi CLI sebelumnya. */
    public void tampilkanInfo() {
        System.out.println("Judul          : " + judul);
        System.out.println("Penerbit       : " + penerbit);
        System.out.println("Tahun Terbit   : " + tahunTerbit);
        System.out.println("Rating         : " + rating);
        System.out.println("Chapter        : " + chapter);
        System.out.println("Status         : " + status);
        System.out.println("Genre          : " + genre);
        System.out.println("Sinopsis       : " + sinopsis);
    }

    /** Setiap subclass memiliki petunjuk membaca yang berbeda. */
    public abstract void caraBaca();

    /* Menjaga penghitung static ketika objek dibaca kembali dari file .dat. */
    private void readObject(ObjectInputStream input) throws IOException, ClassNotFoundException {
        input.defaultReadObject();
        totalManhwa++;
    }
}

package com.mycompany.readmanhwa.model;

import java.time.Year;

/** Manhwa yang seluruh ceritanya sudah selesai diterbitkan. */
public class ManhwaCompleted extends Manhwa implements DapatDinilai, DapatDiunduh {

    private static final long serialVersionUID = 1L;
    private int tahunTamat;

    public ManhwaCompleted(String judul, String penerbit, int tahunTerbit, double rating,
                           int chapter, String sinopsis, String genre, int tahunTamat) {
        super(judul, penerbit, tahunTerbit, rating, chapter, "Completed", sinopsis, genre);
        setTahunTamat(tahunTamat);
    }

    public int getTahunTamat() { return tahunTamat; }

    public void setTahunTamat(int tahunTamat) {
        if (tahunTamat < getTahunTerbit() || tahunTamat > Year.now().getValue()) {
            throw new IllegalArgumentException("Tahun tamat harus antara tahun terbit dan tahun sekarang.");
        }
        this.tahunTamat = tahunTamat;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Tahun Tamat    : " + tahunTamat);
    }

    @Override
    public void caraBaca() {
        System.out.println("Cara Baca      : Aman dibaca maraton dari chapter 1 sampai tamat.");
    }

    @Override
    public void beriRating(double nilai) {
        if (nilai < 0 || nilai > 10) {
            throw new IllegalArgumentException("Rating harus berada di antara 0 sampai 10.");
        }
        setRating((getRating() + nilai) / 2.0);
    }

    @Override
    public void unduhChapter() {
        System.out.println("Mengunduh seluruh " + getChapter() + " chapter \"" + getJudul() + "\" untuk dibaca offline.");
    }
}

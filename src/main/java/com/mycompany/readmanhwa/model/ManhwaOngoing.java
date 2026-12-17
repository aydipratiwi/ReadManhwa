package com.mycompany.readmanhwa.model;

/** Manhwa yang masih mendapatkan pembaruan chapter. */
public class ManhwaOngoing extends Manhwa implements DapatDinilai {

    private static final long serialVersionUID = 1L;
    private String jadwalUpdate = "-";

    public ManhwaOngoing(String judul, String penerbit, int tahunTerbit, double rating,
                         int chapter, String sinopsis, String genre, String jadwalUpdate) {
        super(judul, penerbit, tahunTerbit, rating, chapter, "Ongoing", sinopsis, genre);
        setJadwalUpdate(jadwalUpdate);
    }

    public String getJadwalUpdate() { return jadwalUpdate; }

    public void setJadwalUpdate(String jadwalUpdate) {
        if (jadwalUpdate == null || jadwalUpdate.trim().isEmpty()) {
            throw new IllegalArgumentException("Jadwal update tidak boleh kosong.");
        }
        this.jadwalUpdate = jadwalUpdate.trim();
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jadwal Update  : " + jadwalUpdate);
    }

    @Override
    public void caraBaca() {
        System.out.println("Cara Baca      : Ikuti update chapter terbaru secara rutin (" + jadwalUpdate + ").");
    }

    @Override
    public void beriRating(double nilai) {
        if (nilai < 0 || nilai > 10) {
            throw new IllegalArgumentException("Rating harus berada di antara 0 sampai 10.");
        }
        setRating((getRating() + nilai) / 2.0);
    }
}

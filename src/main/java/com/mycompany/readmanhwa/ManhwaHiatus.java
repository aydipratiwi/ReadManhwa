package com.mycompany.readmanhwa;

public class ManhwaHiatus extends Manhwa implements DapatDiunduh {

    private String alasanHiatus = "-";

    public ManhwaHiatus(String judul, String penerbit, int tahunTerbit, double rating,
                        int chapter, String sinopsis, String genre, String alasanHiatus) {
        super(judul, penerbit, tahunTerbit, rating, chapter, "Hiatus", sinopsis, genre);
        setAlasanHiatus(alasanHiatus);
    }

    public String getAlasanHiatus() {
        return this.alasanHiatus;
    }

    public void setAlasanHiatus(String alasanHiatus) {
        if (alasanHiatus != null && !alasanHiatus.trim().isEmpty()) {
            this.alasanHiatus = alasanHiatus.trim();
        } else {
            System.out.println("Alasan hiatus tidak boleh kosong!");
        }
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.printf("%-15s: %s%n", "Alasan Hiatus", alasanHiatus);
    }

    @Override
    public void caraBaca() {
        System.out.printf("%-15s: %s%n", "Cara Baca",
                "Baca ulang chapter yang ada sambil menunggu update (" + alasanHiatus + ").");
    }

    @Override
    public void unduhChapter() {
        System.out.printf("Mengunduh %d chapter yang sudah terbit dari \"%s\" selagi menunggu hiatus selesai.%n",
                getChapter(), getJudul());
    }
}
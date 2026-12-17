package com.mycompany.readmanhwa.model;

/** Manhwa yang sedang berhenti sementara dari jadwal penerbitan. */
public class ManhwaHiatus extends Manhwa implements DapatDiunduh {

    private static final long serialVersionUID = 1L;
    private String alasanHiatus = "-";

    public ManhwaHiatus(String judul, String penerbit, int tahunTerbit, double rating,
                        int chapter, String sinopsis, String genre, String alasanHiatus) {
        super(judul, penerbit, tahunTerbit, rating, chapter, "Hiatus", sinopsis, genre);
        setAlasanHiatus(alasanHiatus);
    }

    public String getAlasanHiatus() { return alasanHiatus; }

    public void setAlasanHiatus(String alasanHiatus) {
        if (alasanHiatus == null || alasanHiatus.trim().isEmpty()) {
            throw new IllegalArgumentException("Alasan hiatus tidak boleh kosong.");
        }
        this.alasanHiatus = alasanHiatus.trim();
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Alasan Hiatus  : " + alasanHiatus);
    }

    @Override
    public void caraBaca() {
        System.out.println("Cara Baca      : Baca ulang chapter yang ada sambil menunggu hiatus selesai (" + alasanHiatus + ").");
    }

    @Override
    public void unduhChapter() {
        System.out.println("Mengunduh " + getChapter() + " chapter yang sudah terbit dari \"" + getJudul() + "\".");
    }
}

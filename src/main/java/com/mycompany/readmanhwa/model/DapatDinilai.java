package com.mycompany.readmanhwa.model;

/** Menandai jenis manhwa yang mendukung pemberian rating. */
public interface DapatDinilai {
    /** Memberikan nilai rating baru pada manhwa. */
    void beriRating(double nilai);
}

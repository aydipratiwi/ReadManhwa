package com.mycompany.readmanhwa.test;

import com.mycompany.readmanhwa.model.Manhwa;
import com.mycompany.readmanhwa.model.ManhwaOngoing;
import com.mycompany.readmanhwa.model.ManhwaRepository;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

/** Pengujian sederhana lapisan Model tanpa membuka jendela JavaFX. Jalankan dengan -ea. */
public class ModelTest {

    public static void main(String[] args) throws Exception {
        Path folderSementara = Files.createTempDirectory("readmanhwa-test-");
        File fileData = folderSementara.resolve("data_manhwa.dat").toFile();
        File fileLog = folderSementara.resolve("log_aktivitas.txt").toFile();

        ManhwaRepository repository = new ManhwaRepository(fileData, fileLog);
        repository.muatDariFile();
        assert repository.getDaftarManhwa().isEmpty() : "Repository baru seharusnya kosong.";

        Manhwa contoh = new ManhwaOngoing(
                "Test Manhwa", "Penerbit Test", 2024, 8.5, 20,
                "Sinopsis untuk pengujian.", "Action", "Setiap minggu");
        repository.tambahManhwa(contoh);
        assert repository.getDaftarManhwa().size() == 1 : "Data valid seharusnya berhasil ditambahkan.";

        boolean duplikatDitolak = false;
        try {
            repository.tambahManhwa(new ManhwaOngoing(
                    "Test Manhwa", "Penerbit Lain", 2024, 8.0, 10,
                    "Sinopsis berbeda.", "Fantasy", "Setiap bulan"));
        } catch (IllegalArgumentException e) {
            duplikatDitolak = true;
        }
        assert duplikatDitolak : "Judul duplikat harus ditolak.";

        boolean dataTidakBisaDiubahDariLuar = false;
        try {
            repository.getDaftarManhwa().add(contoh);
        } catch (UnsupportedOperationException e) {
            dataTidakBisaDiubahDariLuar = true;
        }
        assert dataTidakBisaDiubahDariLuar : "Getter daftar harus read-only.";

        repository.catatAktivitas("Catatan uji FileWriter.");
        repository.simpanKeFile();

        ManhwaRepository repositoryBaru = new ManhwaRepository(fileData, fileLog);
        repositoryBaru.muatDariFile();
        assert repositoryBaru.getDaftarManhwa().size() == 1 : "Serialization dan deserialization gagal.";
        assert repositoryBaru.getDaftarManhwa().get(0).getJudul().equals("Test Manhwa")
                : "Objek hasil deserialization tidak sesuai.";
        assert repositoryBaru.bacaLogAktivitas().contains("Catatan uji FileWriter")
                : "File log belum dapat dibaca kembali.";

        boolean dataInvalidDitolak = false;
        try {
            new ManhwaOngoing(" ", "Penerbit", 2024, 8.0, 10,
                    "Sinopsis", "Action", "Mingguan");
        } catch (IllegalArgumentException e) {
            dataInvalidDitolak = true;
        }
        assert dataInvalidDitolak : "Validasi judul kosong harus berjalan.";

        System.out.println("[PASS] Data valid berhasil ditambahkan.");
        System.out.println("[PASS] Judul duplikat ditolak.");
        System.out.println("[PASS] Getter daftar melindungi enkapsulasi.");
        System.out.println("[PASS] Serialization dan deserialization berhasil.");
        System.out.println("[PASS] FileWriter dan Scanner berhasil.");
        System.out.println("[PASS] Validasi data tidak valid berhasil.");
        System.out.println("SEMUA PENGUJIAN MODEL BERHASIL.");

        hapusFolderSementara(folderSementara.toFile());
    }

    private static void hapusFolderSementara(File folder) {
        File[] daftarFile = folder.listFiles();
        if (daftarFile != null) {
            for (File file : daftarFile) {
                file.delete();
            }
        }
        folder.delete();
    }
}

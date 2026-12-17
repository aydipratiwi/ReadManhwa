package com.mycompany.readmanhwa.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Repository sebagai pengelola koleksi manhwa sekaligus lapisan File I/O.
 * Kelas ini tidak bergantung pada JavaFX sehingga mudah diuji secara terpisah.
 */
public class ManhwaRepository {

    private static final String FILE_DATABASE_DEFAULT = "data/data_manhwa.dat";
    private static final String FILE_LOG_DEFAULT = "data/log_aktivitas.txt";
    private static final DateTimeFormatter FORMAT_WAKTU = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final File fileDatabase;
    private final File fileLog;
    private ArrayList<Manhwa> daftarManhwa = new ArrayList<>();

    /** Membuat repository dengan lokasi file standar di folder data. */
    public ManhwaRepository() {
        this(new File(FILE_DATABASE_DEFAULT), new File(FILE_LOG_DEFAULT));
    }

    /** Constructor tambahan agar lokasi file dapat diatur saat pengujian. */
    public ManhwaRepository(File fileDatabase, File fileLog) {
        if (fileDatabase == null || fileLog == null) {
            throw new IllegalArgumentException("Lokasi file tidak boleh null.");
        }
        this.fileDatabase = fileDatabase;
        this.fileLog = fileLog;
    }

    /**
     * Mengembalikan daftar yang tidak dapat dimodifikasi langsung dari luar repository.
     * @return daftar manhwa read-only
     */
    public List<Manhwa> getDaftarManhwa() {
        return Collections.unmodifiableList(daftarManhwa);
    }

    /** Memuat kumpulan objek dari file biner .dat jika file sudah tersedia. */
    @SuppressWarnings("unchecked")
    public void muatDariFile() throws IOException, ClassNotFoundException {
        if (!fileDatabase.exists()) {
            return;
        }

        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(fileDatabase))) {
            Object data = input.readObject();
            if (!(data instanceof ArrayList<?>)) {
                throw new IOException("Isi file data_manhwa.dat bukan daftar manhwa yang valid.");
            }

            ArrayList<?> dataBaca = (ArrayList<?>) data;
            ArrayList<Manhwa> dataBaru = new ArrayList<>();
            for (Object item : dataBaca) {
                if (!(item instanceof Manhwa)) {
                    throw new IOException("File data_manhwa.dat berisi objek yang tidak dikenal.");
                }
                dataBaru.add((Manhwa) item);
            }
            daftarManhwa = dataBaru;
        }
    }

    /** Menyimpan seluruh ArrayList manhwa ke file biner .dat. */
    public void simpanKeFile() throws IOException {
        buatFolderJikaBelumAda(fileDatabase);
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(fileDatabase))) {
            output.writeObject(daftarManhwa);
        }
    }

    /** Menambahkan manhwa baru setelah pemeriksaan data dan judul duplikat. */
    public void tambahManhwa(Manhwa manhwaBaru) throws IOException {
        if (manhwaBaru == null) {
            throw new IllegalArgumentException("Data manhwa tidak boleh kosong.");
        }
        for (Manhwa manhwa : daftarManhwa) {
            if (manhwa.getJudul().equalsIgnoreCase(manhwaBaru.getJudul())) {
                throw new IllegalArgumentException("Judul manhwa sudah terdaftar.");
            }
        }

        daftarManhwa.add(manhwaBaru);
        try {
            simpanKeFile();
        } catch (IOException e) {
            daftarManhwa.remove(manhwaBaru);
            throw e;
        }
        catatAktivitas("Menambahkan manhwa: " + manhwaBaru.getJudul());
    }

    /** Menghapus manhwa yang dipilih dan menyimpan perubahan. */
    public void hapusManhwa(Manhwa manhwa) throws IOException {
        if (manhwa == null) {
            return;
        }
        int posisi = daftarManhwa.indexOf(manhwa);
        if (posisi >= 0) {
            daftarManhwa.remove(posisi);
            try {
                simpanKeFile();
            } catch (IOException e) {
                daftarManhwa.add(posisi, manhwa);
                throw e;
            }
            catatAktivitas("Menghapus manhwa: " + manhwa.getJudul());
        }
    }

    /** Mencari judul yang mengandung kata kunci tertentu. */
    public List<Manhwa> cariManhwa(String kataKunci) {
        String kunci = kataKunci == null ? "" : kataKunci.trim().toLowerCase(Locale.ROOT);
        ArrayList<Manhwa> hasil = new ArrayList<>();
        for (Manhwa manhwa : daftarManhwa) {
            if (manhwa.getJudul().toLowerCase(Locale.ROOT).contains(kunci)) {
                hasil.add(manhwa);
            }
        }
        return Collections.unmodifiableList(hasil);
    }

    /** Menghitung jumlah manhwa berdasarkan status. */
    public int jumlahDenganStatus(String status) {
        int jumlah = 0;
        for (Manhwa manhwa : daftarManhwa) {
            if (manhwa.getStatus().equalsIgnoreCase(status)) {
                jumlah++;
            }
        }
        return jumlah;
    }

    /** Menulis satu aktivitas ke file teks menggunakan FileWriter mode append. */
    public void catatAktivitas(String aktivitas) throws IOException {
        buatFolderJikaBelumAda(fileLog);
        try (FileWriter writer = new FileWriter(fileLog, true)) {
            writer.write(LocalDateTime.now().format(FORMAT_WAKTU) + " | " + aktivitas + System.lineSeparator());
        }
    }

    /** Membaca kembali seluruh isi log menggunakan File dan Scanner. */
    public String bacaLogAktivitas() throws FileNotFoundException {
        if (!fileLog.exists()) {
            return "Belum ada riwayat aktivitas.";
        }

        StringBuilder hasil = new StringBuilder();
        try (Scanner scanner = new Scanner(fileLog)) {
            while (scanner.hasNextLine()) {
                hasil.append(scanner.nextLine()).append(System.lineSeparator());
            }
        }
        return hasil.length() == 0 ? "Belum ada riwayat aktivitas." : hasil.toString();
    }

    /** Membuat lima contoh data hanya saat file penyimpanan masih kosong. */
    public void isiDataContohJikaKosong() throws IOException {
        // Data contoh hanya dibuat saat aplikasi benar-benar pertama kali dijalankan.
        // Jika semua data pernah dihapus, file database tetap ada sehingga tidak diisi ulang otomatis.
        if (!daftarManhwa.isEmpty() || fileDatabase.exists()) {
            return;
        }

        int tahunSekarang = LocalDate.now().getYear();
        daftarManhwa.add(new ManhwaOngoing(
                "Omniscient Reader's Viewpoint", "Naver Webtoon", 2020, 9.7, 250,
                "Seorang pembaca menghadapi dunia yang berubah seperti novel yang dibacanya.",
                "Action, Fantasy", "Update mingguan"));
        daftarManhwa.add(new ManhwaCompleted(
                "Solo Leveling", "D&C Webtoon", 2018, 9.6, 200,
                "Kisah seorang hunter yang berkembang dari peringkat terendah.",
                "Action, Fantasy", Math.min(2023, tahunSekarang)));
        daftarManhwa.add(new ManhwaOngoing(
                "Eleceed", "Naver Webtoon", 2018, 9.3, 330,
                "Petualangan Jiwoo dan Kayden di dunia para awakened.",
                "Action, Comedy", "Update mingguan"));
        daftarManhwa.add(new ManhwaHiatus(
                "The Breaker", "Daewon C.I.", 2007, 9.0, 72,
                "Kisah dunia bela diri dan hubungan guru dengan murid.",
                "Action, Martial Arts", "Contoh data status hiatus"));
        daftarManhwa.add(new ManhwaCompleted(
                "Noblesse", "Naver Webtoon", 2007, 9.2, 544,
                "Seorang bangsawan kuno terbangun setelah tidur panjang.",
                "Action, Supernatural", 2019));

        simpanKeFile();
        catatAktivitas("Membuat lima data contoh awal ReadManhwa.");
    }

    private void buatFolderJikaBelumAda(File file) throws IOException {
        File folder = file.getParentFile();
        if (folder != null && !folder.exists() && !folder.mkdirs()) {
            throw new IOException("Folder penyimpanan tidak dapat dibuat: " + folder.getPath());
        }
    }
}

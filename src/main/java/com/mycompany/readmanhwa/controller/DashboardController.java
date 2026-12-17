package com.mycompany.readmanhwa.controller;

import com.mycompany.readmanhwa.model.DapatDiunduh;
import com.mycompany.readmanhwa.model.DapatDinilai;
import com.mycompany.readmanhwa.model.Manhwa;
import com.mycompany.readmanhwa.model.ManhwaCompleted;
import com.mycompany.readmanhwa.model.ManhwaHiatus;
import com.mycompany.readmanhwa.model.ManhwaOngoing;
import com.mycompany.readmanhwa.model.ManhwaRepository;
import com.mycompany.readmanhwa.util.DialogHelper;
import java.io.IOException;
import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.ToggleGroup;
import javafx.event.ActionEvent;

/** Controller yang menghubungkan tampilan FXML dengan ManhwaRepository. */
public class DashboardController {

    private static final int TAHUN_MINIMUM = 1900;
    private static final double RATING_MINIMUM = 0.0;
    private static final double RATING_MAKSIMUM = 10.0;
    private static final String STATUS_ONGOING = "Ongoing";
    private static final String STATUS_COMPLETED = "Completed";
    private static final String STATUS_HIATUS = "Hiatus";

    @FXML private Label lblSapaan;
    @FXML private Label lblTotal;
    @FXML private Label lblJumlahOngoing;
    @FXML private Label lblJumlahCompleted;
    @FXML private Label lblJumlahHiatus;
    @FXML private Label lblStatusAplikasi;

    @FXML private TextField tfJudul;
    @FXML private TextField tfPenerbit;
    @FXML private TextField tfTahun;
    @FXML private TextField tfRating;
    @FXML private TextField tfChapter;
    @FXML private TextField tfDetailStatus;
    @FXML private TextField tfCari;
    @FXML private ComboBox<String> cbStatus;
    @FXML private DatePicker dpTanggalDitambahkan;
    @FXML private CheckBox cbFavorit;
    @FXML private TextArea taSinopsis;
    @FXML private TextField tfGenre;

    @FXML private RadioButton rbSemua;
    @FXML private RadioButton rbOngoing;
    @FXML private RadioButton rbCompleted;
    @FXML private RadioButton rbHiatus;
    @FXML private ToggleGroup tgStatus;

    @FXML private ListView<Manhwa> lvManhwa;
    @FXML private TextArea taLog;

    private ManhwaRepository model;
    private String username = "admin";
    private Runnable onLogout;

    @FXML
    public void initialize() {
        cbStatus.setItems(FXCollections.observableArrayList(
                STATUS_ONGOING, STATUS_COMPLETED, STATUS_HIATUS));
        cbStatus.setValue(STATUS_ONGOING);
        dpTanggalDitambahkan.setValue(LocalDate.now());
        rbSemua.setSelected(true);
        lblStatusAplikasi.setText("Siap digunakan. Pilih manhwa dari daftar atau tambahkan data baru.");
    }

    /** Dependency Injection: model yang dibuat oleh aplikasi utama disuntikkan ke Controller. */
    public void setModel(ManhwaRepository model) {
        this.model = model;
        refreshTampilan();
    }

    public void setUsername(String username) {
        this.username = username;
        lblSapaan.setText("Selamat datang, " + username + "!");
    }

    /** Menerima callback dari aplikasi utama untuk kembali ke Scene Login. */
    public void setOnLogout(Runnable onLogout) {
        this.onLogout = onLogout;
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        try {
            model.simpanKeFile();
            model.catatAktivitas("Pengguna " + username + " logout.");
            if (onLogout != null) {
                onLogout.run();
            }
        } catch (IOException e) {
            DialogHelper.tampilkanError("Logout gagal", "Data belum berhasil disimpan.\n" + e.getMessage());
        }
    }

    @FXML
    private void handleTambah(ActionEvent event) {
        // event.getSource() menunjukkan komponen yang memicu ActionEvent.
        Object sumberAksi = event.getSource();
        if (sumberAksi == null || model == null) {
            DialogHelper.tampilkanError("Aplikasi belum siap", "Model belum terhubung ke halaman dashboard.");
            return;
        }

        try {
            Manhwa manhwaBaru = buatObjekDariForm();
            model.tambahManhwa(manhwaBaru);
            bersihkanForm();
            refreshTampilan();
            lblStatusAplikasi.setText("Manhwa berhasil ditambahkan dan disimpan.");
            DialogHelper.tampilkanInformasi("Berhasil", "Data manhwa berhasil ditambahkan.");
        } catch (NumberFormatException e) {
            DialogHelper.tampilkanError("Format angka salah", "Tahun, rating, dan chapter harus diisi dengan angka yang benar.");
        } catch (IllegalArgumentException e) {
            DialogHelper.tampilkanPeringatan("Data belum valid", e.getMessage());
        } catch (IOException e) {
            DialogHelper.tampilkanError("Gagal menyimpan", "Data belum dapat disimpan ke file.\n" + e.getMessage());
        } catch (Exception e) {
            DialogHelper.tampilkanError("Terjadi kesalahan", e.getMessage());
        }
    }

    private Manhwa buatObjekDariForm() {
        String judul = tfJudul.getText().trim();
        String penerbit = tfPenerbit.getText().trim();
        String sinopsis = taSinopsis.getText().trim();
        String genre = tfGenre.getText().trim();
        String status = cbStatus.getValue();
        String detail = tfDetailStatus.getText().trim();

        if (judul.isEmpty() || penerbit.isEmpty() || sinopsis.isEmpty() || genre.isEmpty()) {
            throw new IllegalArgumentException("Judul, penerbit, genre, dan sinopsis wajib diisi.");
        }
        if (status == null) {
            throw new IllegalArgumentException("Pilih status manhwa terlebih dahulu.");
        }

        int tahunTerbit = Integer.parseInt(tfTahun.getText().trim());
        double rating = Double.parseDouble(tfRating.getText().trim().replace(',', '.'));
        int chapter = Integer.parseInt(tfChapter.getText().trim());
        LocalDate tanggal = dpTanggalDitambahkan.getValue();

        if (tahunTerbit < TAHUN_MINIMUM || tahunTerbit > Year.now().getValue()) {
            throw new IllegalArgumentException("Tahun terbit harus antara 1900 dan tahun sekarang.");
        }
        if (rating < RATING_MINIMUM || rating > RATING_MAKSIMUM) {
            throw new IllegalArgumentException("Rating harus berada di antara 0 sampai 10.");
        }
        if (chapter < 1) {
            throw new IllegalArgumentException("Jumlah chapter minimal 1.");
        }
        if (tanggal == null || tanggal.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Tanggal ditambahkan tidak boleh kosong atau di masa depan.");
        }

        Manhwa manhwaBaru;
        if (STATUS_ONGOING.equals(status)) {
            String jadwal = detail.isEmpty() ? "Belum diketahui" : detail;
            manhwaBaru = new ManhwaOngoing(judul, penerbit, tahunTerbit, rating,
                    chapter, sinopsis, genre, jadwal);
        } else if (STATUS_COMPLETED.equals(status)) {
            int tahunTamat = detail.isEmpty() ? Year.now().getValue() : Integer.parseInt(detail);
            manhwaBaru = new ManhwaCompleted(judul, penerbit, tahunTerbit, rating,
                    chapter, sinopsis, genre, tahunTamat);
        } else {
            String alasan = detail.isEmpty() ? "Alasan belum dicatat" : detail;
            manhwaBaru = new ManhwaHiatus(judul, penerbit, tahunTerbit, rating,
                    chapter, sinopsis, genre, alasan);
        }

        manhwaBaru.setFavorit(cbFavorit.isSelected());
        manhwaBaru.setTanggalDitambahkan(tanggal);
        return manhwaBaru;
    }

    @FXML
    private void handleCariKeyReleased(KeyEvent event) {
        refreshDaftar();
        if (event.getCode() == KeyCode.ENTER) {
            event.consume();
        }
    }

    @FXML
    private void handleCariKeyPressed(KeyEvent event) {
        if (event.isControlDown() && event.getCode() == KeyCode.S) {
            try {
                model.simpanKeFile();
                lblStatusAplikasi.setText("Shortcut Ctrl+S: data berhasil disimpan.");
            } catch (IOException e) {
                DialogHelper.tampilkanError("Gagal menyimpan", e.getMessage());
            }
            event.consume();
        }
    }

    @FXML
    private void handleFilter(ActionEvent event) {
        // Semua RadioButton berada dalam ToggleGroup, jadi hanya satu filter yang aktif.
        refreshDaftar();
    }

    @FXML
    private void handleKlikDaftar(MouseEvent event) {
        if (event.getClickCount() == 2 && event.getButton().name().equals("PRIMARY")) {
            Manhwa dipilih = lvManhwa.getSelectionModel().getSelectedItem();
            if (dipilih != null) {
                tampilkanDetail(dipilih);
            }
        }
    }

    @FXML
    private void handleHapus(ActionEvent event) {
        Manhwa dipilih = ambilManhwaTerpilih();
        if (dipilih == null) {
            return;
        }

        Optional<ButtonType> jawaban = DialogHelper.konfirmasi(
                "Konfirmasi hapus", "Hapus '" + dipilih.getJudul() + "' dari daftar manhwa?");
        if (jawaban.isPresent() && jawaban.get() == ButtonType.OK) {
            try {
                model.hapusManhwa(dipilih);
                refreshTampilan();
                lblStatusAplikasi.setText("Manhwa berhasil dihapus.");
                DialogHelper.tampilkanInformasi("Berhasil", "Data manhwa sudah dihapus.");
            } catch (IOException e) {
                DialogHelper.tampilkanError("Gagal menghapus", e.getMessage());
            }
        }
    }

    @FXML
    private void handleBeriRating(ActionEvent event) {
        Manhwa dipilih = ambilManhwaTerpilih();
        if (dipilih == null) {
            return;
        }
        if (!(dipilih instanceof DapatDinilai)) {
            DialogHelper.tampilkanPeringatan("Fitur tidak tersedia", "Manhwa ini tidak mendukung pemberian rating.");
            return;
        }

        Optional<String> masukan = DialogHelper.mintaTeks("Beri Rating", "Masukkan nilai rating (0 sampai 10):", "9.0");
        if (masukan.isEmpty()) {
            return;
        }

        try {
            double nilai = Double.parseDouble(masukan.get().trim().replace(',', '.'));
            if (nilai < RATING_MINIMUM || nilai > RATING_MAKSIMUM) {
                throw new IllegalArgumentException("Rating harus berada di antara 0 sampai 10.");
            }
            ((DapatDinilai) dipilih).beriRating(nilai);
            simpanPerubahan("Memberi rating " + nilai + " untuk " + dipilih.getJudul());
            refreshTampilan();
            DialogHelper.tampilkanInformasi("Rating disimpan", "Rating terbaru: " + String.format("%.1f", dipilih.getRating()));
        } catch (NumberFormatException e) {
            DialogHelper.tampilkanError("Format rating salah", "Masukkan angka, misalnya 8.5.");
        } catch (IllegalArgumentException e) {
            DialogHelper.tampilkanPeringatan("Rating tidak valid", e.getMessage());
        } catch (IOException e) {
            DialogHelper.tampilkanError("Gagal menyimpan rating", e.getMessage());
        }
    }

    @FXML
    private void handleUnduh(ActionEvent event) {
        Manhwa dipilih = ambilManhwaTerpilih();
        if (dipilih == null) {
            return;
        }
        if (!(dipilih instanceof DapatDiunduh)) {
            DialogHelper.tampilkanPeringatan("Fitur tidak tersedia", "Manhwa ini belum mendukung fitur unduh chapter.");
            return;
        }

        List<String> pilihan = List.of("Seluruh chapter yang tersedia", "Untuk dibaca secara offline");
        Optional<String> opsi = DialogHelper.pilihDariDaftar("Simulasi Unduh", "Pilih tujuan unduhan:", pilihan);
        if (opsi.isPresent()) {
            ((DapatDiunduh) dipilih).unduhChapter();
            try {
                simpanPerubahan("Simulasi unduh: " + dipilih.getJudul() + " (" + opsi.get() + ")");
                DialogHelper.tampilkanInformasi("Unduh selesai", "Simulasi unduh chapter berhasil dijalankan.");
            } catch (IOException e) {
                DialogHelper.tampilkanError("Gagal mencatat aktivitas", e.getMessage());
            }
        }
    }

    @FXML
    private void handleMuatLog(ActionEvent event) {
        try {
            taLog.setText(model.bacaLogAktivitas());
        } catch (Exception e) {
            DialogHelper.tampilkanError("Gagal membaca log", e.getMessage());
        }
    }

    @FXML
    private void handleRefresh(ActionEvent event) {
        refreshTampilan();
        lblStatusAplikasi.setText("Tampilan berhasil diperbarui.");
    }

    @FXML
    private void handleCaraBaca(ActionEvent event) {
        Manhwa dipilih = ambilManhwaTerpilih();
        if (dipilih != null) {
            dipilih.caraBaca();
            DialogHelper.tampilkanInformasi("Cara Membaca", dipilih.getJudul() + "\n" + dipilih.getStatus() + "\n" + "Chapter tersedia: " + dipilih.getChapter());
            try {
                model.catatAktivitas("Membuka petunjuk membaca: " + dipilih.getJudul());
            } catch (IOException e) {
                DialogHelper.tampilkanError("Gagal mencatat aktivitas", e.getMessage());
            }
        }
    }

    private Manhwa ambilManhwaTerpilih() {
        Manhwa dipilih = lvManhwa.getSelectionModel().getSelectedItem();
        if (dipilih == null) {
            DialogHelper.tampilkanPeringatan("Belum ada pilihan", "Pilih salah satu manhwa dari daftar terlebih dahulu.");
        }
        return dipilih;
    }

    private void tampilkanDetail(Manhwa manhwa) {
        String detail = "Judul: " + manhwa.getJudul()
                + "\nPenerbit: " + manhwa.getPenerbit()
                + "\nTahun terbit: " + manhwa.getTahunTerbit()
                + "\nStatus: " + manhwa.getStatus()
                + "\nRating: " + String.format("%.1f", manhwa.getRating())
                + "\nChapter: " + manhwa.getChapter()
                + "\nGenre: " + manhwa.getGenre()
                + "\nTanggal ditambahkan: " + manhwa.getTanggalDitambahkan()
                + "\nFavorit: " + (manhwa.isFavorit() ? "Ya" : "Tidak")
                + "\n\nSinopsis:\n" + manhwa.getSinopsis();
        // TextArea membuat seluruh informasi dan sinopsis bisa dibaca.
        // Jika sinopsis panjang, pengguna dapat menggulir isi TextArea.
        TextArea areaDetail = new TextArea(detail);
        areaDetail.setEditable(false);
        areaDetail.setWrapText(true);
        areaDetail.setPrefColumnCount(48);
        areaDetail.setPrefRowCount(16);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Detail Manhwa");
        alert.setHeaderText(manhwa.getJudul());
        alert.getDialogPane().setContent(areaDetail);
        alert.getDialogPane().setPrefWidth(560);
        alert.setResizable(true);
        alert.showAndWait();
    }

    private void simpanPerubahan(String aktivitas) throws IOException {
        model.simpanKeFile();
        model.catatAktivitas(aktivitas);
    }

    private void refreshTampilan() {
        if (model == null) {
            return;
        }
        refreshDaftar();
        refreshStatistik();
        try {
            taLog.setText(model.bacaLogAktivitas());
        } catch (Exception e) {
            taLog.setText("Log belum dapat dibaca: " + e.getMessage());
        }
    }

    private void refreshDaftar() {
        if (model == null) {
            return;
        }
        String kataKunci = tfCari.getText() == null ? "" : tfCari.getText().trim().toLowerCase();
        String statusAktif = "Semua";
        if (rbOngoing.isSelected()) {
            statusAktif = STATUS_ONGOING;
        } else if (rbCompleted.isSelected()) {
            statusAktif = STATUS_COMPLETED;
        } else if (rbHiatus.isSelected()) {
            statusAktif = STATUS_HIATUS;
        }

        ArrayList<Manhwa> hasil = new ArrayList<>();
        for (Manhwa manhwa : model.getDaftarManhwa()) {
            boolean cocokJudul = manhwa.getJudul().toLowerCase().contains(kataKunci);
            boolean cocokStatus = statusAktif.equals("Semua") || manhwa.getStatus().equals(statusAktif);
            if (cocokJudul && cocokStatus) {
                hasil.add(manhwa);
            }
        }
        lvManhwa.getItems().setAll(hasil);
        lblTotal.setText("Total koleksi: " + model.getDaftarManhwa().size());
    }

    private void refreshStatistik() {
        if (model == null) {
            return;
        }
        lblJumlahOngoing.setText(String.valueOf(model.jumlahDenganStatus(STATUS_ONGOING)));
        lblJumlahCompleted.setText(String.valueOf(model.jumlahDenganStatus(STATUS_COMPLETED)));
        lblJumlahHiatus.setText(String.valueOf(model.jumlahDenganStatus(STATUS_HIATUS)));
    }

    private void bersihkanForm() {
        tfJudul.clear();
        tfPenerbit.clear();
        tfTahun.clear();
        tfRating.clear();
        tfChapter.clear();
        tfDetailStatus.clear();
        tfGenre.clear();
        taSinopsis.clear();
        cbStatus.setValue(STATUS_ONGOING);
        dpTanggalDitambahkan.setValue(LocalDate.now());
        cbFavorit.setSelected(false);
        tfJudul.requestFocus();
    }
}

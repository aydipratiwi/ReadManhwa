package com.mycompany.readmanhwa.util;

import java.util.List;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.TextInputDialog;

/** Kumpulan method dialog agar pemanggilan Alert dan Dialog tidak berulang di Controller. */
public final class DialogHelper {

    private DialogHelper() {
    }

    public static void tampilkanInformasi(String judul, String pesan) {
        tampilkanAlert(Alert.AlertType.INFORMATION, judul, pesan);
    }

    public static void tampilkanPeringatan(String judul, String pesan) {
        tampilkanAlert(Alert.AlertType.WARNING, judul, pesan);
    }

    public static void tampilkanError(String judul, String pesan) {
        tampilkanAlert(Alert.AlertType.ERROR, judul, pesan);
    }

    private static void tampilkanAlert(Alert.AlertType jenis, String judul, String pesan) {
        Alert alert = new Alert(jenis);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public static Optional<ButtonType> konfirmasi(String judul, String pesan) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        return alert.showAndWait();
    }

    public static Optional<String> mintaTeks(String judul, String pesan, String nilaiAwal) {
        TextInputDialog dialog = new TextInputDialog(nilaiAwal);
        dialog.setTitle(judul);
        dialog.setHeaderText(null);
        dialog.setContentText(pesan);
        return dialog.showAndWait();
    }

    public static Optional<String> pilihDariDaftar(String judul, String pesan, List<String> pilihan) {
        ChoiceDialog<String> dialog = new ChoiceDialog<>(pilihan.get(0), pilihan);
        dialog.setTitle(judul);
        dialog.setHeaderText(null);
        dialog.setContentText(pesan);
        return dialog.showAndWait();
    }
}

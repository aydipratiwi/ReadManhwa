package com.mycompany.readmanhwa.controller;

import com.mycompany.readmanhwa.util.DialogHelper;
import java.util.function.Consumer;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

/** Controller untuk halaman login ReadManhwa. */
public class LoginController {

    private static final String USERNAME_BENAR = "admin";
    private static final String PASSWORD_BENAR = "2112";
    private static final String STYLE_TOMBOL_NORMAL = "-fx-background-color: #6741a5; -fx-text-fill: white; -fx-font-weight: bold;";
    private static final String STYLE_TOMBOL_HOVER = "-fx-background-color: #503080; -fx-text-fill: white; -fx-font-weight: bold;";

    @FXML private TextField tfUsername;
    @FXML private PasswordField pfPassword;
    @FXML private Label lblPesan;
    @FXML private Button btnLogin;

    private Consumer<String> onLoginBerhasil;

    @FXML
    public void initialize() {
        btnLogin.setStyle(STYLE_TOMBOL_NORMAL);
        btnLogin.setOnMouseEntered(event -> btnLogin.setStyle(STYLE_TOMBOL_HOVER));
        btnLogin.setOnMouseExited(event -> btnLogin.setStyle(STYLE_TOMBOL_NORMAL));
    }

    /** Dipanggil oleh aplikasi utama setelah FXMLLoader membuat Controller. */
    public void setOnLoginBerhasil(Consumer<String> onLoginBerhasil) {
        this.onLoginBerhasil = onLoginBerhasil;
    }

    @FXML
    private void handleLogin() {
        String username = tfUsername.getText().trim();
        String password = pfPassword.getText();

        if (username.isEmpty() || password.trim().isEmpty()) {
            lblPesan.setText("Username dan password wajib diisi.");
            DialogHelper.tampilkanPeringatan("Input belum lengkap", "Masukkan username dan password terlebih dahulu.");
            return;
        }

        if (username.equalsIgnoreCase(USERNAME_BENAR) && password.equals(PASSWORD_BENAR)) {
            lblPesan.setText("Login berhasil.");
            if (onLoginBerhasil != null) {
                onLoginBerhasil.accept(username);
            }
        } else {
            lblPesan.setText("Username atau password belum sesuai.");
            DialogHelper.tampilkanError("Login gagal", "Gunakan akun demo yang tercantum pada halaman login.");
        }
    }

    @FXML
    private void handleReset() {
        tfUsername.clear();
        pfPassword.clear();
        lblPesan.setText("Form login sudah dibersihkan.");
        tfUsername.requestFocus();
    }

    @FXML
    private void handleShortcut(KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE) {
            handleReset();
            event.consume();
        }
    }
}

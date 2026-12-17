package com.mycompany.readmanhwa;

import com.mycompany.readmanhwa.controller.DashboardController;
import com.mycompany.readmanhwa.controller.LoginController;
import com.mycompany.readmanhwa.model.ManhwaRepository;
import com.mycompany.readmanhwa.util.DialogHelper;
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

/** Titik awal JavaFX dan penghubung bersama antara View, Controller, dan Model. */
public class ReadManhwaApp extends Application {

    private static final String JUDUL_APLIKASI = "ReadManhwa - Manhwa Collection";
    private final ManhwaRepository repository = new ManhwaRepository();

    @Override
    public void start(Stage primaryStage) {
        try {
            repository.muatDariFile();
            repository.isiDataContohJikaKosong();
            repository.catatAktivitas("Aplikasi ReadManhwa dibuka.");
        } catch (Exception e) {
            DialogHelper.tampilkanError("Peringatan Data", "Data awal belum dapat dimuat sempurna.\n" + e.getMessage());
        }

        primaryStage.setTitle(JUDUL_APLIKASI);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(420);
        primaryStage.setResizable(false);
        primaryStage.centerOnScreen();
        primaryStage.setOnCloseRequest(event -> simpanSaatDitutup(event));
        tampilkanLogin(primaryStage);
        primaryStage.show();
    }

    private void tampilkanLogin(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/com/mycompany/readmanhwa/view/LoginView.fxml"));
            Parent root = loader.load();

            LoginController controller = loader.getController();
            controller.setOnLoginBerhasil(username -> tampilkanDashboard(stage, username));

            stage.setTitle(JUDUL_APLIKASI + " - Login");
            stage.setResizable(false);
            stage.setScene(new Scene(root, 520, 430));
            stage.centerOnScreen();
        } catch (IOException | RuntimeException e) {
            DialogHelper.tampilkanError("Gagal Membuka Login", "File LoginView.fxml belum dapat dimuat.\n" + e.getMessage());
        }
    }

    private void tampilkanDashboard(Stage stage, String username) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/com/mycompany/readmanhwa/view/DashboardView.fxml"));
            Parent root = loader.load();

            // Dependency Injection: Controller menerima repository yang sama dengan aplikasi utama.
            DashboardController controller = loader.getController();
            controller.setModel(repository);
            controller.setUsername(username);
            controller.setOnLogout(() -> tampilkanLogin(stage));

            Scene scene = new Scene(root, 1180, 760);
            scene.getStylesheets().add(getClass().getResource(
                    "/com/mycompany/readmanhwa/view/readmanhwa.css").toExternalForm());

            stage.setTitle(JUDUL_APLIKASI + " - Dashboard");
            stage.setMinWidth(1000);
            stage.setMinHeight(680);
            stage.setResizable(true);
            stage.setScene(scene);
            stage.centerOnScreen();
        } catch (IOException | RuntimeException e) {
            DialogHelper.tampilkanError("Gagal Membuka Dashboard", "File DashboardView.fxml belum dapat dimuat.\n" + e.getMessage());
        }
    }

    private void simpanSaatDitutup(WindowEvent event) {
        try {
            repository.simpanKeFile();
            repository.catatAktivitas("Aplikasi ReadManhwa ditutup.");
        } catch (IOException e) {
            DialogHelper.tampilkanError("Gagal Menyimpan", "Aplikasi tidak jadi ditutup agar perubahan tidak hilang.\n" + e.getMessage());
            event.consume();
        }
    }
}

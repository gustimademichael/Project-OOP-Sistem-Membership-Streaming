package com.mycompany.sistemmembershipstreaming.view;

import java.util.List;
import java.util.Optional;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Control;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainView {
    private static final String NAVY = "#1B2A41";
    private static final String NAVY_HOVER = "#2C4266";
    private static final String GOLD = "#B8860B";
    private static final String GOLD_HOVER = "#9A7209";
    private static final String TEAL = "#0F766E";
    private static final String TEAL_HOVER = "#115E59";
    private static final String INDIGO = "#4338CA";
    private static final String INDIGO_HOVER = "#3730A3";
    private static final String AMBER = "#B45309";
    private static final String AMBER_HOVER = "#92400E";
    private static final String SLATE = "#475569";
    private static final String SLATE_HOVER = "#334155";
    private static final String ABU = "#64748B";
    private static final String ABU_HOVER = "#475569";
    private static final String BG = "#EEF2F7";
    private static final String BORDER = "#D9DEE7";
    private static final String KARTU_STYLE = "-fx-background-color: white; -fx-background-radius: 12;"
            + " -fx-effect: dropshadow(gaussian, rgba(27,42,65,0.12), 14, 0.15, 0, 3);";

    private final Stage stage;
    private final BorderPane rootLayout = new BorderPane();

    private TextField txtNama;
    private ComboBox<String> cmbMetodeBayar;
    private TextField txtNomorBayar;
    private ComboBox<String> cmbTipeMember;
    private Label lblHargaPaket;
    private CheckBox chkProfilKedua;
    private TextField txtNamaProfil2;
    private CheckBox chkModeAnak;
    private Button btnTambah;
    private Button btnReset;

    private TextField txtPenonton;
    private ComboBox<String> cmbKonten;
    private Button btnTonton;

    private TextField txtTargetMember;
    private TextField txtNamaFitur;
    private CheckBox chkSpesifikStatus;
    private CheckBox chkAktifkanFitur;
    private Button btnUpdateFitur;

    private TextField txtCari;
    private Button btnCari;
    private Button btnTampilSemua;
    private Button btnLimaTerbaru;
    private Button btnBacaLog;
    private Button btnSimpan;

    private TextArea areaOutput;
    private Label lblStatus;

    public MainView(Stage stage) {
        this.stage = stage;
        rootLayout.setStyle("-fx-background-color: " + BG + ";");
        rootLayout.setPadding(new Insets(20));
        rootLayout.setTop(buatHeader());
        rootLayout.setLeft(buatPanelKiri());
        rootLayout.setCenter(buatPanelTengah());
        rootLayout.setBottom(buatFooter());
        pasangPerilakuTampilan();
    }

    private VBox buatHeader() {
        VBox headerBox = new VBox(4);
        headerBox.setAlignment(Pos.CENTER_LEFT);
        headerBox.setPadding(new Insets(18, 24, 18, 24));
        headerBox.setStyle("-fx-background-color: linear-gradient(to right, #1B2A41, #2C4266);"
                + " -fx-background-radius: 14;"
                + " -fx-effect: dropshadow(gaussian, rgba(27,42,65,0.35), 18, 0.2, 0, 4);");

        Label lblJudul = new Label("STREAM SKUY");
        lblJudul.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");
        Label lblSubjudul = new Label("Membership Manager");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #E9C46A;");

        headerBox.getChildren().addAll(lblJudul, lblSubjudul);
        BorderPane.setMargin(headerBox, new Insets(0, 0, 16, 0));
        return headerBox;
    }

    private ScrollPane buatPanelKiri() {
        VBox kiri = new VBox(14, buatFormRegistrasi(), buatFormTonton(), buatFormFitur());
        kiri.setPadding(new Insets(0, 10, 0, 0));
        kiri.setPrefWidth(360);

        ScrollPane scroll = new ScrollPane(kiri);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scroll.setPrefWidth(385);
        BorderPane.setMargin(scroll, new Insets(0, 16, 0, 0));
        return scroll;
    }

    private GridPane buatFormRegistrasi() {
        GridPane form = buatKotakForm();

        txtNama = new TextField();
        txtNama.setPromptText("Minimal 3 karakter");
        styleInput(txtNama);

        cmbMetodeBayar = new ComboBox<>();
        cmbMetodeBayar.getItems().addAll("E-Wallet", "Kartu Kredit", "Transfer Bank");
        cmbMetodeBayar.setPromptText("Pilih Metode");
        cmbMetodeBayar.setMaxWidth(Double.MAX_VALUE);
        styleInput(cmbMetodeBayar);

        txtNomorBayar = new TextField();
        txtNomorBayar.setPromptText("Hanya angka (min. 8 digit)");
        styleInput(txtNomorBayar);

        cmbTipeMember = new ComboBox<>();
        cmbTipeMember.getItems().addAll("1. Basic", "2. Premium", "3. VIP");
        cmbTipeMember.getSelectionModel().select(0);
        cmbTipeMember.setMaxWidth(Double.MAX_VALUE);
        styleInput(cmbTipeMember);

        lblHargaPaket = new Label("-");
        lblHargaPaket.setStyle("-fx-background-color: #FBF3D5; -fx-text-fill: #7A5C00; -fx-font-weight: bold;"
                + " -fx-padding: 4 10; -fx-background-radius: 6;");

        chkProfilKedua = new CheckBox("Tambah Profil Kedua");
        styleCheckBox(chkProfilKedua);
        txtNamaProfil2 = new TextField();
        txtNamaProfil2.setPromptText("Nama Profil Kedua");
        txtNamaProfil2.setDisable(true);
        styleInput(txtNamaProfil2);
        chkModeAnak = new CheckBox("Mode Anak");
        styleCheckBox(chkModeAnak);
        chkModeAnak.setDisable(true);

        btnTambah = new Button("Daftarkan Member");
        styleTombol(btnTambah, NAVY, NAVY_HOVER);
        btnReset = new Button("Reset Form");
        styleTombol(btnReset, ABU, ABU_HOVER);
        HBox aksiBox = new HBox(8, btnTambah, btnReset);

        form.add(judulSeksi("1. Registrasi Member Baru"), 0, 0, 2, 1);
        form.add(labelField("Nama Pengguna"), 0, 1);
        form.add(txtNama, 1, 1);
        form.add(labelField("Metode Bayar"), 0, 2);
        form.add(cmbMetodeBayar, 1, 2);
        form.add(labelField("Nomor Akun"), 0, 3);
        form.add(txtNomorBayar, 1, 3);
        form.add(labelField("Tipe Member"), 0, 4);
        form.add(cmbTipeMember, 1, 4);
        form.add(labelField("Harga Paket"), 0, 5);
        form.add(lblHargaPaket, 1, 5);
        form.add(chkProfilKedua, 0, 6, 2, 1);
        form.add(labelField("Profil Kedua"), 0, 7);
        form.add(txtNamaProfil2, 1, 7);
        form.add(chkModeAnak, 1, 8);
        form.add(aksiBox, 0, 9, 2, 1);
        return form;
    }

    private GridPane buatFormTonton() {
        GridPane form = buatKotakForm();

        txtPenonton = new TextField();
        txtPenonton.setPromptText("Nama member terdaftar");
        styleInput(txtPenonton);

        cmbKonten = new ComboBox<>();
        cmbKonten.setPromptText("Pilih Konten");
        cmbKonten.setMaxWidth(Double.MAX_VALUE);
        styleInput(cmbKonten);

        btnTonton = new Button("Tonton Konten");
        btnTonton.setMaxWidth(Double.MAX_VALUE);
        styleTombol(btnTonton, TEAL, TEAL_HOVER);

        form.add(judulSeksi("2. Tonton Konten"), 0, 0, 2, 1);
        form.add(labelField("Nama Member"), 0, 1);
        form.add(txtPenonton, 1, 1);
        form.add(labelField("Konten"), 0, 2);
        form.add(cmbKonten, 1, 2);
        form.add(btnTonton, 0, 3, 2, 1);
        return form;
    }

    private GridPane buatFormFitur() {
        GridPane form = buatKotakForm();

        txtTargetMember = new TextField();
        txtTargetMember.setPromptText("Nama member terdaftar");
        styleInput(txtTargetMember);

        txtNamaFitur = new TextField();
        txtNamaFitur.setPromptText("Contoh: Download Offline");
        styleInput(txtNamaFitur);

        chkSpesifikStatus = new CheckBox("Atur Status Akses Spesifik");
        styleCheckBox(chkSpesifikStatus);
        chkAktifkanFitur = new CheckBox("Aktifkan Fitur");
        styleCheckBox(chkAktifkanFitur);
        chkAktifkanFitur.setDisable(true);

        btnUpdateFitur = new Button("Perbarui Fitur");
        btnUpdateFitur.setMaxWidth(Double.MAX_VALUE);
        styleTombol(btnUpdateFitur, INDIGO, INDIGO_HOVER);

        form.add(judulSeksi("3. Pembaruan Fitur Member"), 0, 0, 2, 1);
        form.add(labelField("Target Member"), 0, 1);
        form.add(txtTargetMember, 1, 1);
        form.add(labelField("Nama Fitur"), 0, 2);
        form.add(txtNamaFitur, 1, 2);
        form.add(chkSpesifikStatus, 0, 3, 2, 1);
        form.add(chkAktifkanFitur, 1, 4);
        form.add(btnUpdateFitur, 0, 5, 2, 1);
        return form;
    }

    private GridPane buatKotakForm() {
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(16));
        form.setStyle(KARTU_STYLE);
        return form;
    }

    private VBox buatPanelTengah() {
        HBox searchBar = new HBox(8);
        searchBar.setAlignment(Pos.CENTER_LEFT);
        searchBar.setPadding(new Insets(12));
        searchBar.setStyle(KARTU_STYLE);

        txtCari = new TextField();
        txtCari.setPrefWidth(180);
        txtCari.setPromptText("Cari nama pengguna...");
        styleInput(txtCari);

        btnCari = new Button("Cari");
        styleTombol(btnCari, NAVY, NAVY_HOVER);
        btnTampilSemua = new Button("Semua Tagihan");
        styleTombol(btnTampilSemua, SLATE, SLATE_HOVER);
        btnLimaTerbaru = new Button("5 Member Terbaru");
        styleTombol(btnLimaTerbaru, AMBER, AMBER_HOVER);
        btnBacaLog = new Button("Baca Log");
        styleTombol(btnBacaLog, ABU, ABU_HOVER);
        btnSimpan = new Button("Simpan Data");
        styleTombol(btnSimpan, GOLD, GOLD_HOVER);
        searchBar.getChildren().addAll(txtCari, btnCari, btnTampilSemua, btnLimaTerbaru, btnBacaLog, btnSimpan);

        areaOutput = new TextArea();
        areaOutput.setEditable(false);
        areaOutput.setPrefHeight(600);
        areaOutput.setWrapText(false);
        areaOutput.setStyle("-fx-font-family: 'Consolas', monospace; -fx-font-size: 13px;"
                + " -fx-text-fill: #1F2937; -fx-control-inner-background: #FBFCFE;"
                + " -fx-background-color: " + BORDER + "; -fx-background-radius: 10; -fx-padding: 4;");

        VBox outputCard = new VBox(areaOutput);
        outputCard.setPadding(new Insets(12));
        outputCard.setStyle(KARTU_STYLE);
        VBox.setVgrow(areaOutput, Priority.ALWAYS);

        VBox centerBox = new VBox(12, searchBar, outputCard);
        VBox.setVgrow(outputCard, Priority.ALWAYS);
        return centerBox;
    }

    private HBox buatFooter() {
        lblStatus = new Label("Status: Siap.");
        lblStatus.setStyle("-fx-background-color: #E2E8F0; -fx-background-radius: 20; -fx-padding: 6 14;"
                + " -fx-text-fill: #334155; -fx-font-size: 12px;");
        HBox footerBox = new HBox(lblStatus);
        BorderPane.setMargin(footerBox, new Insets(12, 0, 0, 0));
        return footerBox;
    }

    private void styleInput(Control kontrol) {
        kontrol.setStyle("-fx-background-color: #F8FAFC; -fx-border-color: " + BORDER + ";"
                + " -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 4 6; -fx-font-size: 13px;");
    }

    private void styleCheckBox(CheckBox cb) {
        cb.setStyle("-fx-text-fill: #334155; -fx-font-size: 12px;");
    }

    private void styleTombol(Button tombol, String warna, String warnaHover) {
        String dasar = gayaTombol(warna);
        tombol.setStyle(dasar);
        tombol.setOnMouseEntered(e -> tombol.setStyle(gayaTombol(warnaHover)));
        tombol.setOnMouseExited(e -> tombol.setStyle(dasar));
    }

    private String gayaTombol(String warna) {
        return "-fx-background-color: " + warna + "; -fx-text-fill: white; -fx-font-weight: bold;"
                + " -fx-background-radius: 8; -fx-padding: 7 14; -fx-font-size: 12px; -fx-cursor: hand;"
                + " -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 6, 0.2, 0, 2);";
    }

    private Label judulSeksi(String teks) {
        Label lbl = new Label(teks);
        lbl.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: " + NAVY + ";");
        return lbl;
    }

    private Label labelField(String teks) {
        Label lbl = new Label(teks + ":");
        lbl.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px;");
        return lbl;
    }

    private void styleDialog(Alert alert) {
        alert.getDialogPane().setStyle("-fx-background-color: white; -fx-font-size: 13px;");
    }

    private void pasangPerilakuTampilan() {
        chkProfilKedua.setOnAction(e -> {
            boolean aktif = chkProfilKedua.isSelected();
            txtNamaProfil2.setDisable(!aktif);
            chkModeAnak.setDisable(!aktif);
            if (!aktif) {
                txtNamaProfil2.clear();
                chkModeAnak.setSelected(false);
            }
        });

        chkSpesifikStatus.setOnAction(e -> {
            boolean aktif = chkSpesifikStatus.isSelected();
            chkAktifkanFitur.setDisable(!aktif);
            if (!aktif) {
                chkAktifkanFitur.setSelected(false);
            }
        });
    }

    public void tampilkan() {
        Scene scene = new Scene(rootLayout, 1200, 800);
        stage.setTitle("StreamFlix Nusantara - Manajemen Membership (JavaFX MVC)");
        stage.setScene(scene);
        stage.show();
    }

    public void tutup() {
        stage.close();
    }

    public void setOnDaftar(Runnable aksi) {
        btnTambah.setOnAction(e -> aksi.run());
    }

    public void setOnResetForm(Runnable aksi) {
        btnReset.setOnAction(e -> aksi.run());
    }

    public void setOnTipeMemberBerubah(Runnable aksi) {
        cmbTipeMember.setOnAction(e -> aksi.run());
    }

    public void setOnTonton(Runnable aksi) {
        btnTonton.setOnAction(e -> aksi.run());
    }

    public void setOnUpdateFitur(Runnable aksi) {
        btnUpdateFitur.setOnAction(e -> aksi.run());
    }

    public void setOnCari(Runnable aksi) {
        btnCari.setOnAction(e -> aksi.run());
    }

    public void setOnTampilSemua(Runnable aksi) {
        btnTampilSemua.setOnAction(e -> aksi.run());
    }

    public void setOnLimaTerbaru(Runnable aksi) {
        btnLimaTerbaru.setOnAction(e -> aksi.run());
    }

    public void setOnBacaLog(Runnable aksi) {
        btnBacaLog.setOnAction(e -> aksi.run());
    }

    public void setOnSimpan(Runnable aksi) {
        btnSimpan.setOnAction(e -> aksi.run());
    }

    public void setOnTutupJendela(Runnable aksi) {
        stage.setOnCloseRequest(e -> {
            e.consume();
            aksi.run();
        });
    }

    public String getNama() {
        return txtNama.getText().trim();
    }

    public String getMetodeBayar() {
        return cmbMetodeBayar.getValue();
    }

    public String getNomorBayar() {
        return txtNomorBayar.getText().trim();
    }

    public int getTipeMember() {
        return cmbTipeMember.getSelectionModel().getSelectedIndex() + 1;
    }

    public boolean isProfilKeduaDipilih() {
        return chkProfilKedua.isSelected();
    }

    public String getNamaProfilKedua() {
        return txtNamaProfil2.getText().trim();
    }

    public boolean isModeAnak() {
        return chkModeAnak.isSelected();
    }

    public String getNamaPenonton() {
        return txtPenonton.getText().trim();
    }

    public int getIndeksKonten() {
        return cmbKonten.getSelectionModel().getSelectedIndex();
    }

    public String getTargetMember() {
        return txtTargetMember.getText().trim();
    }

    public String getNamaFitur() {
        return txtNamaFitur.getText().trim();
    }

    public boolean isStatusSpesifik() {
        return chkSpesifikStatus.isSelected();
    }

    public boolean isFiturAktif() {
        return chkAktifkanFitur.isSelected();
    }

    public String getKataKunci() {
        return txtCari.getText().trim();
    }

    public void isiKatalog(List<String> daftarKonten) {
        cmbKonten.getItems().setAll(daftarKonten);
    }

    public void setHargaPaket(String teks) {
        lblHargaPaket.setText(teks);
    }

    public void tampilkanHasil(String teks) {
        areaOutput.setText(teks);
    }

    public void setStatus(String teks) {
        lblStatus.setText(teks);
    }

    public void resetFormRegistrasi() {
        txtNama.clear();
        cmbMetodeBayar.setValue(null);
        txtNomorBayar.clear();
        cmbTipeMember.getSelectionModel().select(0);
        chkProfilKedua.setSelected(false);
        txtNamaProfil2.clear();
        txtNamaProfil2.setDisable(true);
        chkModeAnak.setSelected(false);
        chkModeAnak.setDisable(true);
    }

    public void resetFormTonton() {
        txtPenonton.clear();
        cmbKonten.getSelectionModel().clearSelection();
    }

    public void resetFormFitur() {
        txtTargetMember.clear();
        txtNamaFitur.clear();
        chkSpesifikStatus.setSelected(false);
        chkAktifkanFitur.setSelected(false);
        chkAktifkanFitur.setDisable(true);
    }

    public void tampilkanInfo(String judul, String pesan) {
        tampilkanDialog(Alert.AlertType.INFORMATION, judul, pesan);
    }

    public void tampilkanPeringatan(String judul, String pesan) {
        tampilkanDialog(Alert.AlertType.WARNING, judul, pesan);
    }

    public void tampilkanError(String judul, String pesan) {
        tampilkanDialog(Alert.AlertType.ERROR, judul, pesan);
    }

    public boolean tampilkanKonfirmasi(String judul, String pesan) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        styleDialog(alert);
        Optional<ButtonType> hasil = alert.showAndWait();
        return hasil.isPresent() && hasil.get() == ButtonType.OK;
    }

    private void tampilkanDialog(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        styleDialog(alert);
        alert.showAndWait();
    }
}
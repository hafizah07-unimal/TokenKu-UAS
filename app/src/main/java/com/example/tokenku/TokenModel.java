package com.example.tokenku;

public class TokenModel {
    private String id;
    private String userId;
    private String namaMeteran;
    private String nomorMeteran;
    private String nomorToken;
    private String nominal;
    private String jumlahKwh;
    private String tanggal;

    public TokenModel() {
        // Konstruktor kosong wajib untuk Firebase Firestore
    }

    public TokenModel(String id, String userId, String namaMeteran, String nomorMeteran, String nomorToken, String nominal, String jumlahKwh, String tanggal) {
        this.id = id;
        this.userId = userId;
        this.namaMeteran = namaMeteran;
        this.nomorMeteran = nomorMeteran;
        this.nomorToken = nomorToken;
        this.nominal = nominal;
        this.jumlahKwh = jumlahKwh;
        this.tanggal = tanggal;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getNamaMeteran() { return namaMeteran; }
    public void setNamaMeteran(String namaMeteran) { this.namaMeteran = namaMeteran; }

    public String getNomorMeteran() { return nomorMeteran; }
    public void setNomorMeteran(String nomorMeteran) { this.nomorMeteran = nomorMeteran; }

    public String getNomorToken() { return nomorToken; }
    public void setNomorToken(String nomorToken) { this.nomorToken = nomorToken; }

    public String getNominal() { return nominal; }
    public void setNominal(String nominal) { this.nominal = nominal; }

    public String getJumlahKwh() { return jumlahKwh; }
    public void setJumlahKwh(String jumlahKwh) { this.jumlahKwh = jumlahKwh; }

    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
}
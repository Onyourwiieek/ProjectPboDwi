package com.pelunasan.model;

import java.time.LocalDate;

public class Pelunasan {
    private int id;
    private String kodePelunasan;
    private String kodeTransaksi; 
    private double jumlahBayar;
    private LocalDate tanggalBayar;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getKodePelunasan() { return kodePelunasan; }
    public void setKodePelunasan(String kodePelunasan) { this.kodePelunasan = kodePelunasan; }

    public String getKodeTransaksi() { return kodeTransaksi; }
    public void setKodeTransaksi(String kodeTransaksi) { this.kodeTransaksi = kodeTransaksi; }

    public double getJumlahBayar() { return jumlahBayar; }
    public void setJumlahBayar(double jumlahBayar) { this.jumlahBayar = jumlahBayar; }

    public LocalDate getTanggalBayar() { return tanggalBayar; }
    public void setTanggalBayar(LocalDate tanggalBayar) { this.tanggalBayar = tanggalBayar; }
}
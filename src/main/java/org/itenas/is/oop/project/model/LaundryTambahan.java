/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.model;

/**
 *
 * @author Dyah W Sulis T
 */


public class LaundryTambahan {

    private int tambahanId;
    private int memberId;
    private String jenisLayanan;
    private int jumlah;
    private double harga;
    private double totalBiaya;
    private String statusPembayaran;

    public LaundryTambahan() {
    }

    public LaundryTambahan(int memberId, String jenisLayanan,
                            int jumlah, double harga) {
        this.memberId = memberId;
        this.jenisLayanan = jenisLayanan;
        this.jumlah = jumlah;
        this.harga = harga;
        this.totalBiaya = hitungTotal();
        this.statusPembayaran = "MENUNGGU";
    }

    public double hitungTotal() {
        return jumlah * harga;
    }

    public int getTambahanId() {
        return tambahanId;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getJenisLayanan() {
        return jenisLayanan;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getHarga() {
        return harga;
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public String getStatusPembayaran() {
        return statusPembayaran;
    }

    public void setTambahanId(int tambahanId) {
        this.tambahanId = tambahanId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public void setJenisLayanan(String jenisLayanan) {
        this.jenisLayanan = jenisLayanan;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
        this.totalBiaya = hitungTotal();
    }

    public void setHarga(double harga) {
        this.harga = harga;
        this.totalBiaya = hitungTotal();
    }

    public void setTotalBiaya(double totalBiaya) {
        this.totalBiaya = totalBiaya;
    }

    public void setStatusPembayaran(String statusPembayaran) {
        this.statusPembayaran = statusPembayaran;
    }

    public String getKodeTambahan() {
        return String.format("LT%02d", tambahanId);
    }
}



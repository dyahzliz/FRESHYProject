/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.model;

/**
 *
 * @author Dyah W Sulis T
 */

import java.sql.Date;
import java.sql.Timestamp;

public class Member {

    private int memberId;
    private String nama;
    private String alamat;
    private String noTelepon;
    private String password;
    private double jarakKm;
    private String paketMembership;
    private String statusMembership;
    private Date masaBerlaku;
    private Timestamp tanggalDaftar;
    private Timestamp tanggalUpdate;


    public Member() {}

    public Member(String nama, String alamat, String noTelepon,
                  String password, double jarakKm, String paketMembership) {
        this.nama = nama;
        this.alamat = alamat;
        this.noTelepon = noTelepon;
        this.password = password;
        this.jarakKm = jarakKm;
        this.paketMembership = paketMembership;
        this.statusMembership = "TIDAK_AKTIF";
        this.masaBerlaku = null;
    }

    // ===== GETTER SETTER =====
    public int getMemberId() {
        return memberId;
    }
    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }
    
    public String getKodeMember() {
        return String.format("ME%02d", memberId);
    }
    public String getNama() { 
        return nama; 
    }
    public void setNama(String nama) { 
        this.nama = nama; 
    }

    public String getAlamat() { 
        return alamat; 
    }
    public void setAlamat(String alamat) { 
        this.alamat = alamat; 
    }
    public String getNoTelepon() { 
        return noTelepon; 
    }
    public void setNoTelepon(String noTelepon) { 
        this.noTelepon = noTelepon; 
    }
    public String getPassword() { 
        return password; 
    }
    public void setPassword(String password) { 
        this.password = password; 
    }
    public double getJarakKm() { 
        return jarakKm; 
    }
    public void setJarakKm(double jarakKm) { 
        this.jarakKm = jarakKm; 
    }
    public String getPaketMembership() { 
        return paketMembership; 
    }
    public void setPaketMembership(String paketMembership) {
        this.paketMembership = paketMembership;
    }
    public String getStatusMembership() { 
        return statusMembership; 
    }
    public void setStatusMembership(String statusMembership) {
        this.statusMembership = statusMembership;
    }
    public Date getMasaBerlaku() { 
        return masaBerlaku; 
    }
    public void setMasaBerlaku(Date masaBerlaku) {
        this.masaBerlaku = masaBerlaku;
    }
    public void setPaket(String string) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
    public Timestamp getTanggalDaftar() {
        return tanggalDaftar;
    }
    public void setTanggalDaftar(Timestamp tanggalDaftar) {
        this.tanggalDaftar = tanggalDaftar;
    }
    public Timestamp getTanggalUpdate() {
    return tanggalUpdate;
    }
    public void setTanggalUpdate(Timestamp tanggalUpdate) {
    this.tanggalUpdate = tanggalUpdate;
    }

    public String getId() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}







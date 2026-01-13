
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
import java.sql.Time;
import org.itenas.is.oop.project.model.StatusJadwal;
import org.itenas.is.oop.project.model.StatusPenjemputan;

public class JadwalPenjemputan {

    private int jadwalId;
    private int memberId;
    private Date tanggal;
    private String hari;
    private Time waktu;
    private int tokenKe;
    private StatusPenjemputan statusPenjemputan;
    private StatusJadwal statusJadwal;

    public int getJadwalId() {
        return jadwalId;
    }

    public void setJadwalId(int jadwalId) {
        this.jadwalId = jadwalId;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public Date getTanggal() {
        return tanggal;
    }

    public void setTanggal(Date tanggal) {
        this.tanggal = tanggal;
    }

    public String getHari() {
        return hari;
    }

    public void setHari(String hari) {
        this.hari = hari;
    }

    public Time getWaktu() {
        return waktu;
    }

    public void setWaktu(Time waktu) {
        this.waktu = waktu;
    }

    public int getTokenKe() {
        return tokenKe;
    }

    public void setTokenKe(int tokenKe) {
        this.tokenKe = tokenKe;
    }

    public StatusPenjemputan getStatusPenjemputan() {
        return statusPenjemputan;
    }

    public void setStatusPenjemputan(StatusPenjemputan statusPenjemputan) {
        this.statusPenjemputan = statusPenjemputan;
    }

    public StatusJadwal getStatusJadwal() {
        return statusJadwal;
    }

    public void setStatusJadwal(StatusJadwal statusJadwal) {
        this.statusJadwal = statusJadwal;
    }
}









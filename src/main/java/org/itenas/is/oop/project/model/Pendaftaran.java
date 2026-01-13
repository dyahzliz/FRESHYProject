/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.model;

/**
 *
 * @author Dyah W Sulis T
 */
import java.util.Date;

public class Pendaftaran {
    private int idPendaftaran;
    private String nama;
    private String noTelepon;
    private String alamat;
    private String password;
    private Date tanggalDaftar;

    public Pendaftaran(String nama, String noTelepon,
                       String alamat, String password) {
        this.nama = nama;
        this.noTelepon = noTelepon;
        this.alamat = alamat;
        this.password = password;
        this.tanggalDaftar = new Date();
    }

    public String getNama() { 
        return nama; 
    }
    public String getNoTelepon() { 
        return noTelepon; 
    }
    public String getAlamat() { 
        return alamat; 
    }
    public String getPassword() { 
        return password; 
    }
}


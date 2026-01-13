/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.repository;

/**
 *
 * @author Dyah W Sulis T
 */

import org.itenas.is.oop.project.model.LaundryTambahan;
import org.itenas.is.oop.project.utils.ConnectionFreshy;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


import java.sql.ResultSet;
import org.itenas.is.oop.project.model.JadwalPenjemputan;

public class LaundryTambahanRepository {


    public void save(LaundryTambahan l) {

        String sql = """
            INSERT INTO laundry_tambahan
            (member_id, jenis_layanan, jumlah, harga, total_biaya, status_pembayaran)
            VALUES (?, ?, ?, ?, ?, 'MENUNGGU')
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, l.getMemberId());
            ps.setString(2, l.getJenisLayanan());
            ps.setInt(3, l.getJumlah());
            ps.setDouble(4, l.getHarga());
            ps.setDouble(5, l.getTotalBiaya());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Gagal menyimpan laundry tambahan: " + e.getMessage());
        }
    }


    public List<LaundryTambahan> findAll() {
        List<LaundryTambahan> list = new ArrayList<>();

        String sql = "SELECT * FROM laundry_tambahan ORDER BY tambahan_id DESC";

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                LaundryTambahan l = map(rs);
                list.add(l);
            }

        } catch (Exception e) {
            System.out.println("Gagal mengambil data laundry tambahan");
        }
        return list;
    }

  
    public List<LaundryTambahan> findMenunggu() {
        List<LaundryTambahan> list = new ArrayList<>();

        String sql = """
            SELECT * FROM laundry_tambahan
            WHERE status_pembayaran = 'MENUNGGU'
            ORDER BY tambahan_id
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                LaundryTambahan l = map(rs);
                list.add(l);
            }

        } catch (Exception e) {
            System.out.println("Gagal mengambil laundry tambahan menunggu");
        }
        return list;
    }
    public List<LaundryTambahan> findByMemberId(int memberId) {
        List<LaundryTambahan> list = new ArrayList<>();

        String sql = """
            SELECT * FROM laundry_tambahan
            WHERE member_id = ?
            ORDER BY tambahan_id DESC
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, memberId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                LaundryTambahan l = map(rs);
                list.add(l);
            }

        } catch (Exception e) {
            System.out.println("Gagal mengambil laundry tambahan member");
        }
        return list;
    }

   
public void konfirmasiPembayaran(int tambahanId) {

    String sql = """
        UPDATE laundry_tambahan
        SET status_pembayaran = 'Diterima'
        WHERE tambahan_id = ?
    """;

    try (Connection c = ConnectionFreshy.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, tambahanId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Pembayaran laundry tambahan diterima.");
        } else {
            System.out.println("Konfirmasi gagal. ID tidak ditemukan.");
        }

    } catch (Exception e) {
        System.out.println("Gagal konfirmasi pembayaran: " + e.getMessage());
    }
}
    private LaundryTambahan map(ResultSet rs) throws Exception {

        LaundryTambahan l = new LaundryTambahan();
        l.setTambahanId(rs.getInt("tambahan_id"));
        l.setMemberId(rs.getInt("member_id"));
        l.setJenisLayanan(rs.getString("jenis_layanan"));
        l.setJumlah(rs.getInt("jumlah"));
        l.setHarga(rs.getDouble("harga"));
        l.setTotalBiaya(rs.getDouble("total_biaya"));
        l.setStatusPembayaran(rs.getString("status_pembayaran"));

        return l;
    }
    public LaundryTambahan findById(int id) {
    String sql = "SELECT * FROM laundry_tambahan WHERE tambahan_id = ?";
    try (Connection c = ConnectionFreshy.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return map(rs);
        }
    } catch (Exception e) {
        System.out.println("Gagal ambil laundry tambahan");
    }
    return null;
}
public boolean setDiterima(int tambahanId) {
    String sql = """
        UPDATE laundry_tambahan
        SET status_pembayaran = 'Diterima'
        WHERE tambahan_id = ?
    """;

    try (Connection c = ConnectionFreshy.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, tambahanId);
        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        System.out.println("Gagal set Diterima: " + e.getMessage());
        return false;
    }
}

public boolean setDibatalkan(int tambahanId) {
    String sql = """
        UPDATE laundry_tambahan
        SET status_pembayaran = 'Dibatalkan'
        WHERE tambahan_id = ?
    """;

    try (Connection c = ConnectionFreshy.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, tambahanId);
        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        System.out.println("Gagal set Dibatalkan: " + e.getMessage());
        return false;
    }
}
public List<JadwalPenjemputan> findAllAktif() {

    List<JadwalPenjemputan> list = new ArrayList<>();

    String sql = """
        SELECT jadwal_id, member_id, tanggal, hari, waktu, token_ke
        FROM jadwal_penjemputan
        WHERE status_jadwal = 'AKTIF'
        ORDER BY tanggal ASC
    """;

    try (Connection c = ConnectionFreshy.getConnection();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            JadwalPenjemputan j = new JadwalPenjemputan();
            j.setJadwalId(rs.getInt("jadwal_id"));
            j.setMemberId(rs.getInt("member_id"));
            j.setTanggal(rs.getDate("tanggal"));
            j.setHari(rs.getString("hari"));
            j.setWaktu(rs.getTime("waktu"));
            j.setTokenKe(rs.getInt("token_ke"));
            list.add(j);
        }

    } catch (Exception e) {
        System.out.println("Gagal ambil jadwal aktif: " + e.getMessage());
    }

    return list;
}

}


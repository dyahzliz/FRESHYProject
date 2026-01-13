/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.repository;

/**
 *
 * @author Dyah W Sulis T
 */

import org.itenas.is.oop.project.model.JadwalPenjemputan;
import org.itenas.is.oop.project.model.StatusJadwal;
import org.itenas.is.oop.project.model.StatusPenjemputan;
import org.itenas.is.oop.project.utils.ConnectionFreshy;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class JadwalPenjemputanRepository {

    // ================== SAVE ==================
    public void save(JadwalPenjemputan jadwal) {

        String sql = """
            INSERT INTO jadwal_penjemputan
            (member_id, tanggal, hari, waktu, token_ke,
             status_penjemputan, status_jadwal)
            VALUES (?, ?, ?, ?, ?, 'Menunggu', 'AKTIF')
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, jadwal.getMemberId());
            ps.setDate(2, jadwal.getTanggal());
            ps.setString(3, jadwal.getHari());
            ps.setTime(4, jadwal.getWaktu());
            ps.setInt(5, jadwal.getTokenKe());
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Gagal menyimpan jadwal: " + e.getMessage());
        }
    }

    // ================== FIND ALL AKTIF ==================
    public List<JadwalPenjemputan> findAllAktif() {

        List<JadwalPenjemputan> list = new ArrayList<>();

        String sql = """
            SELECT *
            FROM jadwal_penjemputan
            WHERE status_jadwal = 'AKTIF'
            ORDER BY tanggal, waktu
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
                j.setStatusPenjemputan(
                        StatusPenjemputan.valueOf(rs.getString("status_penjemputan"))
                );
                j.setStatusJadwal(
                        StatusJadwal.valueOf(rs.getString("status_jadwal"))
                );
                list.add(j);
            }

        } catch (Exception e) {
            System.out.println("Gagal ambil jadwal aktif: " + e.getMessage());
        }

        return list;
    }

    // ================== FIND BY MEMBER ==================
    public List<JadwalPenjemputan> findByMemberId(int memberId) {

        List<JadwalPenjemputan> list = new ArrayList<>();

        String sql = """
            SELECT jadwal_id, tanggal, waktu, token_ke
            FROM jadwal_penjemputan
            WHERE member_id = ?
              AND status_jadwal = 'AKTIF'
            ORDER BY tanggal
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, memberId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                JadwalPenjemputan j = new JadwalPenjemputan();
                j.setJadwalId(rs.getInt("jadwal_id"));
                j.setTanggal(rs.getDate("tanggal"));
                j.setWaktu(rs.getTime("waktu"));
                j.setTokenKe(rs.getInt("token_ke"));
                list.add(j);
            }

        } catch (Exception e) {
            System.out.println("Gagal ambil jadwal member: " + e.getMessage());
        }

        return list;
    }

    // ================== UPDATE STATUS DIJEMPUT ==================
    public void updateStatusPenjemputan(int jadwalId) {

        String updateJadwal = """
            UPDATE jadwal_penjemputan
            SET status_penjemputan = 'Dijemput'
            WHERE jadwal_id = ?
        """;

        String insertStatusCucian = """
            INSERT INTO status_cucian
            (member_id, jadwal_id, status_cucian, tanggal_update)
            SELECT member_id, ?, 'DIJEMPUT', NOW()
            FROM jadwal_penjemputan
            WHERE jadwal_id = ?
              AND NOT EXISTS (
                  SELECT 1 FROM status_cucian WHERE jadwal_id = ?
              )
        """;

        try (Connection c = ConnectionFreshy.getConnection()) {

            try (PreparedStatement ps = c.prepareStatement(updateJadwal)) {
                ps.setInt(1, jadwalId);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = c.prepareStatement(insertStatusCucian)) {
                ps.setInt(1, jadwalId);
                ps.setInt(2, jadwalId);
                ps.setInt(3, jadwalId);
                ps.executeUpdate();
            }

        } catch (Exception e) {
            System.out.println("Gagal update status penjemputan: " + e.getMessage());
        }
    }

    // ================== JADWAL TAMBAHAN (INI YANG FIX ERROR) ==================
    public void buatJadwalTambahan(int memberId, String jenisLayanan) {

        String sql = """
            INSERT INTO jadwal_penjemputan
            (member_id, tanggal, hari, waktu, token_ke,
             status_penjemputan, status_jadwal)
            VALUES (
                ?,
                CURRENT_DATE,
                DAYNAME(CURRENT_DATE),
                '09:00:00',
                0,
                'Menunggu',
                'AKTIF'
            )
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, memberId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Gagal membuat jadwal penjemputan tambahan: " + e.getMessage());
        }
    }

    // ================== SELESAIKAN ==================
    public void selesaikanJadwal(int jadwalId) {

        String sql = """
            UPDATE jadwal_penjemputan
            SET status_penjemputan = 'Selesai',
                status_jadwal = 'SELESAI'
            WHERE jadwal_id = ?
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, jadwalId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Gagal menyelesaikan jadwal: " + e.getMessage());
        }
    }

    // ================== HAPUS TOTAL ==================
    public void hapusJadwalTotal(int jadwalId) {

        String deleteStatusCucian =
            "DELETE FROM status_cucian WHERE jadwal_id = ?";

        String deleteJadwal =
            "DELETE FROM jadwal_penjemputan WHERE jadwal_id = ?";

        try (Connection c = ConnectionFreshy.getConnection()) {

            try (PreparedStatement ps = c.prepareStatement(deleteStatusCucian)) {
                ps.setInt(1, jadwalId);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = c.prepareStatement(deleteJadwal)) {
                ps.setInt(1, jadwalId);
                ps.executeUpdate();
            }

        } catch (Exception e) {
            System.out.println("Gagal menghapus jadwal total: " + e.getMessage());
        }
    }
}










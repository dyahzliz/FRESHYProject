/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.repository;

/**
 *
 * @author Dyah W Sulis T
 */
import org.itenas.is.oop.project.utils.ConnectionFreshy;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

public class StatusCucianRepository {

    // ===================== DATA AKTIF =====================
    public List<String[]> findAktif() {

        List<String[]> list = new ArrayList<>();

        String sql = """
            SELECT sc.cucian_id,
                   m.nama,
                   sc.status_cucian,
                   jp.tanggal
            FROM status_cucian sc
            JOIN member m
                ON sc.member_id = m.member_id
            JOIN jadwal_penjemputan jp
                ON sc.jadwal_id = jp.jadwal_id
            WHERE sc.status_cucian != 'DIANTAR'
            ORDER BY jp.tanggal
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new String[]{
                        rs.getString("cucian_id"),
                        rs.getString("nama"),
                        rs.getString("status_cucian"),
                        rs.getString("tanggal")
                });
            }

        } catch (Exception e) {
            System.out.println("Gagal ambil data cucian: " + e.getMessage());
        }

        return list;
    }

    // ===================== UPDATE STATUS =====================
    public boolean updateStatus(int cucianId, String status) {

        String sql = """
            UPDATE status_cucian
            SET status_cucian = ?
            WHERE cucian_id = ?
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, cucianId);

            int updated = ps.executeUpdate();

            // kalau sudah DIANTAR, bersihkan datanya
            if (updated > 0 && "DIANTAR".equals(status)) {
                deleteById(cucianId);
            }

            return updated > 0;

        } catch (Exception e) {
            System.out.println("Gagal update status cucian: " + e.getMessage());
            return false;
        }
    }

    // ===================== HAPUS DATA =====================
    private void deleteById(int cucianId) {

        String sql = "DELETE FROM status_cucian WHERE cucian_id = ?";

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, cucianId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Gagal hapus cucian: " + e.getMessage());
        }
    }

    // ===================== AMBIL SEMUA =====================
    public List<String[]> findAll() {

        List<String[]> list = new ArrayList<>();

        String sql = """
            SELECT sc.cucian_id,
                   m.nama,
                   sc.status_cucian,
                   jp.tanggal
            FROM status_cucian sc
            JOIN member m
                ON sc.member_id = m.member_id
            JOIN jadwal_penjemputan jp
                ON sc.jadwal_id = jp.jadwal_id
            WHERE sc.status_cucian != 'DIANTAR'
            ORDER BY jp.tanggal ASC
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new String[]{
                        rs.getString("cucian_id"),
                        rs.getString("nama"),
                        rs.getString("status_cucian"),
                        rs.getString("tanggal")
                });
            }

        } catch (Exception e) {
            System.out.println("Gagal ambil data cucian: " + e.getMessage());
        }

        return list;
    }

    // ===================== AMBIL BERDASARKAN MEMBER =====================
    public List<String[]> findByMemberId(int memberId) {

    List<String[]> list = new ArrayList<>();

    String sql = """
        SELECT sc.cucian_id,
               sc.status_cucian,
               jp.tanggal,
               sc.keterangan
        FROM status_cucian sc
        JOIN jadwal_penjemputan jp
            ON sc.jadwal_id = jp.jadwal_id
        WHERE sc.member_id = ?
        ORDER BY jp.tanggal
    """;

    try (Connection c = ConnectionFreshy.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, memberId);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new String[]{
                    rs.getString("cucian_id"),
                    rs.getString("status_cucian"),
                    rs.getString("tanggal"),
                    rs.getString("keterangan")
                });
            }
        }

    } catch (Exception e) {
        System.out.println("Gagal ambil status cucian member: " + e.getMessage());
    }

    return list;
}

}






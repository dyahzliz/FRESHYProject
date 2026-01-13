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
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class RiwayatTransaksiRepository {

    // ===================== KODE LAMA (JANGAN DISENTUH) =====================
    public List<String[]> findAllSelesai() {

        List<String[]> list = new ArrayList<>();

        String sql = """
            SELECT 
                CONCAT('ME', LPAD(m.member_id, 2, '0')) AS kode_member,
                m.nama,
                'MEMBERSHIP' AS jenis,
                m.paket_membership AS detail,
                m.masa_berlaku AS tanggal,
                'SELESAI' AS status
            FROM member m
            WHERE m.status_membership = 'AKTIF'

            UNION ALL

            SELECT
                CONCAT('ME', LPAD(m.member_id, 2, '0')) AS kode_member,
                m.nama,
                'LAUNDRY TAMBAHAN' AS jenis,
                lt.jenis_layanan AS detail,
                lt.tanggal_transaksi AS tanggal,
                lt.status_pembayaran AS status
            FROM laundry_tambahan lt
            JOIN member m ON m.member_id = lt.member_id
            WHERE lt.status_pembayaran = 'Diterima'

            ORDER BY tanggal
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Timestamp ts = rs.getTimestamp("tanggal");
                String tanggal = (ts == null) ? "-" : ts.toString();

                String[] row = new String[]{
                        rs.getString("kode_member"),
                        rs.getString("nama"),
                        rs.getString("jenis"),
                        rs.getString("detail"),
                        tanggal,
                        rs.getString("status")
                };

                list.add(row);
            }

        } catch (Exception e) {
            System.out.println("Gagal ambil riwayat transaksi: " + e.getMessage());
        }

        return list;
    }

    // ===================== METHOD BARU (TAMBAHAN SAJA) =====================
    public void simpanRiwayatKeDatabase() {

        String selectSql = """
            SELECT 
                CONCAT('ME', LPAD(m.member_id, 2, '0')) AS kode_member,
                m.nama,
                'MEMBERSHIP' AS jenis,
                m.paket_membership AS detail,
                m.masa_berlaku AS tanggal,
                'SELESAI' AS status
            FROM member m
            WHERE m.status_membership = 'AKTIF'

            UNION ALL

            SELECT
                CONCAT('ME', LPAD(m.member_id, 2, '0')) AS kode_member,
                m.nama,
                'LAUNDRY TAMBAHAN' AS jenis,
                lt.jenis_layanan AS detail,
                lt.tanggal_transaksi AS tanggal,
                lt.status_pembayaran AS status
            FROM laundry_tambahan lt
            JOIN member m ON m.member_id = lt.member_id
            WHERE lt.status_pembayaran = 'Diterima'
        """;

        String insertSql = """
            INSERT INTO riwayat_transaksi
            (kode_member, nama_member, jenis_transaksi,
             detail_transaksi, tanggal_transaksi, status_transaksi)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement psSelect = c.prepareStatement(selectSql);
             ResultSet rs = psSelect.executeQuery();
             PreparedStatement psInsert = c.prepareStatement(insertSql)) {

            while (rs.next()) {
                psInsert.setString(1, rs.getString("kode_member"));
                psInsert.setString(2, rs.getString("nama"));
                psInsert.setString(3, rs.getString("jenis"));
                psInsert.setString(4, rs.getString("detail"));
                psInsert.setTimestamp(5, rs.getTimestamp("tanggal"));
                psInsert.setString(6, rs.getString("status"));
                psInsert.addBatch();
            }

            psInsert.executeBatch();
            System.out.println("Riwayat transaksi berhasil disimpan ke database.");

        } catch (Exception e) {
            System.out.println("Gagal simpan riwayat transaksi: " + e.getMessage());
        }
    }
}




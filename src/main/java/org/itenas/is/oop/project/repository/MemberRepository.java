/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.repository;

/**
 *
 * @author Dyah W Sulis T
 */

import org.itenas.is.oop.project.model.Member;
import org.itenas.is.oop.project.utils.ConnectionFreshy;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.time.DayOfWeek;
import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class MemberRepository {

    // ===================== DAFTAR MEMBER =====================
    public void save(Member m) {

        String sql = """
            INSERT INTO member
            (nama, alamat, no_telepon, password, jarak_km,
             paket_membership, status_membership,
             masa_berlaku, tanggal_daftar)
            VALUES (?, ?, ?, ?, ?, ?, 'TIDAK_AKTIF', NULL, NOW())
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, m.getNama());
            ps.setString(2, m.getAlamat());
            ps.setString(3, m.getNoTelepon());
            ps.setString(4, m.getPassword());
            ps.setDouble(5, m.getJarakKm());
            ps.setString(6, m.getPaketMembership());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal daftar member: " + e.getMessage());
        }
    }

    // ===================== LOGIN MEMBER =====================
    public Member login(String noTelp, String password) {

        String sql = """
            SELECT * FROM member
            WHERE no_telepon = ? AND password = ?
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, noTelp);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return mapMember(rs);
            }

        } catch (SQLException e) {
            System.out.println("Login gagal: " + e.getMessage());
            return null;
        }
    }

    // ===================== AMBIL SEMUA MEMBER =====================
    public List<Member> findAll() {

        List<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM member";

        try (Connection c = ConnectionFreshy.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapMember(rs));
            }

        } catch (SQLException e) {
            System.out.println("Gagal ambil data membership: " + e.getMessage());
        }

        return list;
    }
// ===================== MEMBER BELUM AKTIF =====================
public List<Member> findMemberBelumAktif() {

    List<Member> list = new ArrayList<>();

    String sql = """
        SELECT *
        FROM member
        WHERE status_membership = 'TIDAK_AKTIF'
    """;

    try (Connection c = ConnectionFreshy.getConnection();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            list.add(mapMember(rs));
        }

    } catch (SQLException e) {
        System.out.println("Gagal ambil member belum aktif: " + e.getMessage());
    }

    return list;
}

    // ===================== NONAKTIFKAN MEMBERSHIP =====================
    public void nonaktifkanMembership(int memberId) {

        String hapusStatusCucian = """
            DELETE sc
            FROM status_cucian sc
            JOIN jadwal_penjemputan jp
                ON sc.jadwal_id = jp.jadwal_id
            WHERE jp.member_id = ?
        """;

        String hapusJadwal = """
            DELETE FROM jadwal_penjemputan
            WHERE member_id = ?
        """;

        String updateMember = """
            UPDATE member
            SET status_membership = 'TIDAK_AKTIF',
                tanggal_update = NOW()
            WHERE member_id = ?
        """;

        try (Connection c = ConnectionFreshy.getConnection()) {
            c.setAutoCommit(false);

            try (PreparedStatement ps = c.prepareStatement(hapusStatusCucian)) {
                ps.setInt(1, memberId);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = c.prepareStatement(hapusJadwal)) {
                ps.setInt(1, memberId);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = c.prepareStatement(updateMember)) {
                ps.setInt(1, memberId);
                ps.executeUpdate();
            }

            c.commit();
            System.out.println("Membership dinonaktifkan & data terkait dihapus.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===================== AJUKAN PERPANJANGAN =====================
    public void ajukanPerpanjanganMembership(int memberId, String paket, String alamat) {

        String sql = """
            UPDATE member
            SET paket_membership = ?,
                alamat = ?,
                status_membership = 'MENUNGGU_PEMBAYARAN',
                masa_berlaku = NULL,
                tanggal_update = NOW()
            WHERE member_id = ?
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, paket);
            ps.setString(2, alamat);
            ps.setInt(3, memberId);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal ajukan perpanjangan: " + e.getMessage());
        }
    }

    // ===================== AKTIFKAN / PERPANJANG MEMBERSHIP =====================
    public void aktifkanMembership(int memberId) {

        String hapusStatusCucian = """
            DELETE sc FROM status_cucian sc
            JOIN jadwal_penjemputan jp ON sc.jadwal_id = jp.jadwal_id
            WHERE jp.member_id = ?
        """;

        String hapusJadwal = """
            DELETE FROM jadwal_penjemputan
            WHERE member_id = ?
        """;

        String updateMember = """
            UPDATE member
            SET status_membership = 'AKTIF',
                masa_berlaku = DATE_ADD(CURDATE(), INTERVAL 1 MONTH),
                tanggal_update = NOW()
            WHERE member_id = ?
        """;

        String getPaket = """
            SELECT paket_membership
            FROM member
            WHERE member_id = ?
        """;

        String insertJadwal = """
            INSERT INTO jadwal_penjemputan
            (member_id, tanggal, hari, waktu, token_ke,
             status_penjemputan, status_jadwal)
            VALUES (?, ?, ?, '09:00:00', ?, 'Menunggu', 'AKTIF')
        """;

        try (Connection c = ConnectionFreshy.getConnection()) {
            c.setAutoCommit(false);

            try (PreparedStatement ps = c.prepareStatement(hapusStatusCucian)) {
                ps.setInt(1, memberId);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = c.prepareStatement(hapusJadwal)) {
                ps.setInt(1, memberId);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = c.prepareStatement(updateMember)) {
                ps.setInt(1, memberId);
                ps.executeUpdate();
            }

            String paket;
            try (PreparedStatement ps = c.prepareStatement(getPaket)) {
                ps.setInt(1, memberId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        c.rollback();
                        System.out.println("Paket membership tidak ditemukan.");
                        return;
                    }
                    paket = rs.getString("paket_membership");
                }
            }

            Set<DayOfWeek> hariPaket =
                    "SENIN_KAMIS".equalsIgnoreCase(paket)
                            ? Set.of(DayOfWeek.MONDAY, DayOfWeek.THURSDAY)
                            : Set.of(DayOfWeek.WEDNESDAY, DayOfWeek.SATURDAY);

            int token = 1;
            LocalDate tanggal = LocalDate.now();

            try (PreparedStatement ps = c.prepareStatement(insertJadwal)) {
                while (token <= 8) {
                    if (hariPaket.contains(tanggal.getDayOfWeek())) {
                        ps.setInt(1, memberId);
                        ps.setDate(2, Date.valueOf(tanggal));
                        ps.setString(3, tanggal.getDayOfWeek().name());
                        ps.setInt(4, token++);
                        ps.addBatch();
                    }
                    tanggal = tanggal.plusDays(1);
                }
                ps.executeBatch();
            }

            c.commit();
            System.out.println("Membership AKTIF & jadwal baru dibuat.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===================== MAPPER =====================
    private Member mapMember(ResultSet rs) throws SQLException {

        Member m = new Member();
        m.setMemberId(rs.getInt("member_id"));
        m.setNama(rs.getString("nama"));
        m.setAlamat(rs.getString("alamat"));
        m.setNoTelepon(rs.getString("no_telepon"));
        m.setPassword(rs.getString("password"));
        m.setJarakKm(rs.getDouble("jarak_km"));
        m.setPaketMembership(rs.getString("paket_membership"));
        m.setStatusMembership(rs.getString("status_membership"));
        m.setMasaBerlaku(rs.getDate("masa_berlaku"));
        m.setTanggalDaftar(rs.getTimestamp("tanggal_daftar"));
        m.setTanggalUpdate(rs.getTimestamp("tanggal_update"));

        return m;
    }
    public Member findById(int memberId) {

    String sql = "SELECT * FROM member WHERE member_id = ?";

    try (Connection c = ConnectionFreshy.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setInt(1, memberId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return mapMember(rs);
        }

    } catch (SQLException e) {
        System.out.println("Gagal ambil member by id: " + e.getMessage());
    }

    return null;
}

}








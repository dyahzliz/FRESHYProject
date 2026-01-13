/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.pegawai;

/**
 *
 * @author Dyah W Sulis T
 */
import java.util.List;
import java.util.Scanner;

import org.itenas.is.oop.project.model.Member;
import org.itenas.is.oop.project.repository.MemberRepository;

public class KelolaMembership {

    private final Scanner sc;
    private final MemberRepository repo = new MemberRepository();

    public KelolaMembership(Scanner sc) {
        this.sc = sc;
    }

    // ================= MENU =================
    public void menu() {
        while (true) {
            System.out.println("\n=== KELOLA MEMBERSHIP ===");
            System.out.println("1. Aktifkan Membership");
            System.out.println("2. Lihat Data Membership");
            System.out.println("3. Kembali");
            System.out.print("Pilih: ");

            int pilih;
            try {
                pilih = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka.");
                continue;
            }

            switch (pilih) {
                case 1 -> aktifkanMembership();
                case 2 -> tampilkanSemuaMembership();
                case 3 -> {
                    return;
                }
                default -> System.out.println("Menu tidak valid!");
            }
        }
    }

    // ================= AKTIFKAN =================
    private void aktifkanMembership() {

        List<Member> nonAktif = repo.findAll().stream()
                .filter(m -> !"AKTIF".equalsIgnoreCase(m.getStatusMembership()))
                .toList();

        if (nonAktif.isEmpty()) {
            System.out.println("Tidak ada membership yang perlu diaktifkan.");
            return;
        }

        System.out.println("\n=== DAFTAR MEMBER BELUM AKTIF ===");
        System.out.printf(
                "%-5s %-15s %-20s %-13s %-7s %-15s %-12s %-20s %-20s%n",
                "ID", "Nama", "Alamat", "No HP", "Jarak",
                "Paket", "Status", "Update Terakhir", "Tanggal Daftar"
        );
        System.out.println("---------------------------------------------------------------------------------------------");

        for (Member m : nonAktif) {
            System.out.printf(
                    "%-5s %-15s %-20s %-13s %-7.1f %-15s %-12s %-20s %-20s%n",
                    "ME" + String.format("%02d", m.getMemberId()),
                    m.getNama(),
                    m.getAlamat(),
                    m.getNoTelepon(),
                    m.getJarakKm(),
                    m.getPaketMembership(),
                    m.getStatusMembership(),
                    m.getTanggalUpdate() != null ? m.getTanggalUpdate() : "-",
                    m.getTanggalDaftar() != null ? m.getTanggalDaftar() : "-"
            );
        }

        System.out.print("\nMasukkan ID Member (contoh: ME01): ");
        String input = sc.nextLine().toUpperCase();

        if (!input.startsWith("ME")) {
            System.out.println("Format ID salah. Gunakan ME01, ME02, dst.");
            return;
        }

        int memberId;
        try {
            memberId = Integer.parseInt(input.substring(2));
        } catch (NumberFormatException e) {
            System.out.println("ID tidak valid.");
            return;
        }

        repo.aktifkanMembership(memberId);
        System.out.println("Membership berhasil diaktifkan.");
    }

    // ================= TAMPILKAN SEMUA =================
    private void tampilkanSemuaMembership() {

        List<Member> members = repo.findAll();

        System.out.println("\n================ DATA MEMBERSHIP ================");
        System.out.printf(
                "%-5s %-15s %-20s %-13s %-7s %-15s %-12s %-20s %-20s%n",
                "ID", "Nama", "Alamat", "No HP", "Jarak",
                "Paket", "Status", "Update Terakhir", "Tanggal Daftar"
        );
        System.out.println("---------------------------------------------------------------------------------------------");

        for (Member m : members) {
            System.out.printf(
                    "%-5s %-15s %-20s %-13s %-7.1f %-15s %-12s %-20s %-20s%n",
                    "ME" + String.format("%02d", m.getMemberId()),
                    m.getNama(),
                    m.getAlamat(),
                    m.getNoTelepon(),
                    m.getJarakKm(),
                    m.getPaketMembership(),
                    m.getStatusMembership(),
                    m.getTanggalUpdate() != null ? m.getTanggalUpdate() : "-",
                    m.getTanggalDaftar() != null ? m.getTanggalDaftar() : "-"
            );
        }
    }
}





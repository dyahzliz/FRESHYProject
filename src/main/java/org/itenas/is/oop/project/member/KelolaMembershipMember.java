/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.member;

import java.util.Scanner;

/**
 *
 * @author Dyah W Sulis T
 */
import java.util.Scanner;
import org.itenas.is.oop.project.model.Member;
import org.itenas.is.oop.project.repository.MemberRepository;

public class KelolaMembershipMember {

    private final MemberRepository memberRepo =
            new MemberRepository();

    private final Scanner sc;

    public KelolaMembershipMember(Scanner sc) {
        this.sc = sc;
    }

    public void menu(Member member) {
        while (true) {
            System.out.println("\n=== DATA & STATUS MEMBERSHIP ===");
            tampilkan(member);

            System.out.println("\n1. Nonaktifkan Membership");
            System.out.println("2. Perpanjang Membership");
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
                case 1 -> nonaktifkan(member);
                case 2 -> perpanjang(member);
                case 3 -> { return; }
                default -> System.out.println("Menu tidak valid.");
            }
        }
    }

    private void tampilkan(Member m) {
        System.out.println("--------------------------------");
        System.out.println("ID Member        : ME" + String.format("%02d", m.getMemberId()));
        System.out.println("Nama             : " + m.getNama());
        System.out.println("No Telepon       : " + m.getNoTelepon());
        System.out.println("Alamat           : " + m.getAlamat());
        System.out.println("Paket            : " + m.getPaketMembership());
        System.out.println("Status Membership: " + m.getStatusMembership());
        System.out.println("Masa Berlaku     : " +
                (m.getMasaBerlaku() == null ? "-" : m.getMasaBerlaku()));
        System.out.println("--------------------------------");
    }

    private void nonaktifkan(Member member) {

        System.out.print("Apakah Anda yakin ingin menonaktifkan membership? (Y/N): ");
        String jawab = sc.nextLine().trim().toUpperCase();

        if (!jawab.equals("Y")) {
            System.out.println("Pembatalan berhasil. Membership tetap AKTIF.");
            return;
        }

        memberRepo.nonaktifkanMembership(member.getMemberId());
        member.setStatusMembership("TIDAK_AKTIF");

        System.out.println("Membership berhasil dinonaktifkan.");
    }

    private void perpanjang(Member m) {

        System.out.println("\n=== PERPANJANG / AKTIFKAN MEMBERSHIP ===");

        System.out.println("Alamat saat ini: " + m.getAlamat());
        System.out.print("Gunakan alamat yang sama? (Y/T): ");
        String jawab = sc.nextLine().trim().toUpperCase();

        String alamatBaru = m.getAlamat();
        if (jawab.equals("T")) {
            System.out.print("Masukkan alamat baru: ");
            alamatBaru = sc.nextLine();
        }

        System.out.println("\nPilih Paket Membership:");
        System.out.println("1. SENIN & KAMIS");
        System.out.println("2. RABU & SABTU");
        System.out.print("Pilih: ");

        int pilih;
        try {
            pilih = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Input tidak valid.");
            return;
        }

        String paket;
        if (pilih == 1) {
            paket = "SENIN_KAMIS";
        } else if (pilih == 2) {
            paket = "RABU_SABTU";
        } else {
            System.out.println("Pilihan paket tidak valid.");
            return;
        }
        memberRepo.ajukanPerpanjanganMembership(
                m.getMemberId(),
                paket,
                alamatBaru
        );

        m.setPaketMembership(paket);
        m.setAlamat(alamatBaru);
        m.setStatusMembership("MENUNGGU_PEMBAYARAN");

        System.out.println("\nPermintaan perpanjangan berhasil disimpan.");
        System.out.println("Silakan lakukan pembayaran:");
        System.out.println("Nominal  : Rp 150.000");
        System.out.println("Rekening : BNI 123-456-789 (Freshy)");
        System.out.println("Membership akan diaktifkan oleh pegawai.");
    }
}




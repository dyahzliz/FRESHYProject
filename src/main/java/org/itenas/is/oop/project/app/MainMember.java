/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package org.itenas.is.oop.project.app;

/**
 *
 * @author Dyah W Sulis T
 */


import java.util.Scanner;

import org.itenas.is.oop.project.model.Member;
import org.itenas.is.oop.project.repository.MemberRepository;

import org.itenas.is.oop.project.member.KelolaMembershipMember;
import org.itenas.is.oop.project.member.KelolaJadwalMember;
import org.itenas.is.oop.project.member.KelolaStatusCucianMember;
import org.itenas.is.oop.project.member.KelolaLaundryTambahanMember;

public class MainMember {

    private static final Scanner sc = new Scanner(System.in);
    private static final MemberRepository memberRepo = new MemberRepository();

    private static final KelolaMembershipMember menuMembership =
            new KelolaMembershipMember(sc);

    private static final KelolaJadwalMember menuJadwal =
            new KelolaJadwalMember();

    private static final KelolaStatusCucianMember menuStatusCucian =
            new KelolaStatusCucianMember();

    private static final KelolaLaundryTambahanMember menuLaundryTambahan =
            new KelolaLaundryTambahanMember(sc);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=== SISTEM LAUNDRY FRESHY ===");
            System.out.println("1. Daftar Member");
            System.out.println("2. Login Member");
            System.out.println("3. Keluar");
            System.out.print("Pilih: ");

            String input = sc.nextLine();

            switch (input) {
                case "1" -> daftarMember();
                case "2" -> loginMember();
                case "3" -> {
                    System.out.println("Terima kasih. Cucian rapi, hidup damai.");
                    return;
                }
                default -> System.out.println("Menu tidak valid.");
            }
        }
    }


    private static void daftarMember() {

        System.out.print("Nama       : ");
        String nama = sc.nextLine();

        System.out.print("Alamat     : ");
        String alamat = sc.nextLine();

        System.out.print("No Telepon : ");
        String noTelp = sc.nextLine();

        System.out.print("Password   : ");
        String password = sc.nextLine();

        double jarak;
        while (true) {
            System.out.print("Jarak (KM) : ");
            try {
                jarak = Double.parseDouble(sc.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Jarak harus angka.");
            }
        }

        System.out.println("\nPaket Membership:");
        System.out.println("1. SENIN & KAMIS");
        System.out.println("2. RABU & SABTU");
        System.out.print("Pilih: ");

        String paketInput = sc.nextLine();
        String paket = paketInput.equals("1")
                ? "SENIN_KAMIS"
                : "RABU_SABTU";

        Member member = new Member(
                nama, alamat, noTelp, password, jarak, paket
        );

        memberRepo.save(member);

        tampilkanInfoPembayaranMembership();
    }


    private static void loginMember() {

        System.out.print("No Telepon : ");
        String noTelp = sc.nextLine();

        System.out.print("Password  : ");
        String password = sc.nextLine();

        Member member = memberRepo.login(noTelp, password);

        if (member == null) {
            System.out.println("Login gagal. Data tidak ditemukan.");
            return;
        }

        System.out.println("Login berhasil. Selamat datang, "
                + member.getNama() + ".");
        menuMember(member);
    }


    private static void menuMember(Member member) {

        while (true) {
            System.out.println("\n=== MENU MEMBER ===");
            System.out.println("1. Data & Status Membership");
            System.out.println("2. Jadwal Penjemputan");
            System.out.println("3. Status Cucian");
            System.out.println("4. Laundry Tambahan");
            System.out.println("5. Logout");
            System.out.print("Pilih: ");

            String pilih = sc.nextLine();

            switch (pilih) {
                case "1" -> menuMembership.menu(member);

                case "2" -> {
                    if (!cekAktif(member)) break;
                    menuJadwal.tampilkan(member);
                }

                case "3" -> {
                    if (!cekAktif(member)) break;
                    menuStatusCucian.tampilkan(member);
                }

                case "4" -> {
                    if (!cekAktif(member)) break;
                    menuLaundryTambahan.menu(member);
                }

                case "5" -> {
                    System.out.println("Logout berhasil.");
                    return;
                }

                default -> System.out.println("Menu tidak valid.");
            }
        }
    }

    private static boolean cekAktif(Member member) {
        if (!"AKTIF".equalsIgnoreCase(member.getStatusMembership())) {
            System.out.println("\n=================================");
            System.out.println("   AKSES DITOLAK");
            System.out.println("=================================");
            System.out.println("Fitur ini hanya untuk member AKTIF.");
            System.out.println("Status Anda : "
                    + member.getStatusMembership());
            System.out.println("=================================");
            return false;
        }
        return true;
    }

    private static void tampilkanInfoPembayaranMembership() {

        System.out.println("\n========================================");
        System.out.println("        REGISTRASI MEMBER BERHASIL");
        System.out.println("========================================");
        System.out.println("Status Membership : TIDAK AKTIF\n");

        System.out.println("Silakan lakukan pembayaran:\n");

        System.out.println("----------------------------------------");
        System.out.println("BANK        : BNI");
        System.out.println("NO REKENING : 123-456-789");
        System.out.println("ATAS NAMA   : FRESHY LAUNDRY");
        System.out.println("NOMINAL     : Rp 150.000");
        System.out.println("----------------------------------------\n");

        System.out.println("Membership akan diaktifkan oleh pegawai.");
        System.out.println("========================================");
    }
}











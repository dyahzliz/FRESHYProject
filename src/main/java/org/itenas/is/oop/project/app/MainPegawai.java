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

import org.itenas.is.oop.project.model.Pegawai;
import org.itenas.is.oop.project.repository.PegawaiRepository;

import org.itenas.is.oop.project.pegawai.KelolaMembership;
import org.itenas.is.oop.project.pegawai.KelolaStatusCucian;
import org.itenas.is.oop.project.pegawai.KelolaJadwalPenjemputan;
import org.itenas.is.oop.project.pegawai.KelolaLaundryTambahanPegawai;
import org.itenas.is.oop.project.pegawai.KelolaRiwayatTransaksi;

public class MainPegawai {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PegawaiRepository repo = new PegawaiRepository();

        System.out.println("=== LOGIN PEGAWAI ===");
        System.out.print("Username : ");
        String username = sc.nextLine();

        System.out.print("Password : ");
        String password = sc.nextLine(); 

        Pegawai pegawai = repo.login(username, password);

        if (pegawai == null) {
            System.out.println("Login gagal!");
            return;
        }

        System.out.println("Login berhasil. Selamat datang di FRESHY " + pegawai.getUsername());

        KelolaMembership kelolaMembership = new KelolaMembership(sc);
        KelolaStatusCucian kelolaStatusCucian = new KelolaStatusCucian(sc);
        KelolaJadwalPenjemputan kelolaJadwal = new KelolaJadwalPenjemputan(sc);
        KelolaLaundryTambahanPegawai kelolaLaundryTambahan =
                new KelolaLaundryTambahanPegawai(sc);
        KelolaRiwayatTransaksi kelolaRiwayat = new KelolaRiwayatTransaksi();

        while (true) {
            System.out.println("\n=== MENU PEGAWAI ===");
            System.out.println("1. Kelola Membership");
            System.out.println("2. Status Cucian");
            System.out.println("3. Jadwal Penjemputan");
            System.out.println("4. Laundry Tambahan");
            System.out.println("5. Riwayat Transaksi");
            System.out.println("6. Logout");
            System.out.print("Pilih: ");

            int pilih;
            try {
                pilih = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka!");
                continue;
            }

            switch (pilih) {
                case 1 -> kelolaMembership.menu();
                case 2 -> kelolaStatusCucian.menu();
                case 3 -> kelolaJadwal.menu();
                case 4 -> kelolaLaundryTambahan.menu();
                case 5 -> kelolaRiwayat.tampilkan();
                case 6 -> {
                    System.out.println("Logout berhasil.");
                    return;
                }
                default -> System.out.println("Menu tidak valid!");
            }
        }
    }
}









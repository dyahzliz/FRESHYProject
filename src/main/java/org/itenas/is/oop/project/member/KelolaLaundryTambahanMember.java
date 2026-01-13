/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.member;

/**
 *
 * @author Dyah W Sulis T
 */

import java.util.List;
import java.util.Scanner;

import org.itenas.is.oop.project.model.Member;
import org.itenas.is.oop.project.model.LaundryTambahan;
import org.itenas.is.oop.project.repository.LaundryTambahanRepository;

import org.itenas.is.oop.project.model.LaundryTambahan;

public class KelolaLaundryTambahanMember {

    private final Scanner sc;
    private final LaundryTambahanRepository repo =
            new LaundryTambahanRepository();

    public KelolaLaundryTambahanMember(Scanner sc) {
        this.sc = sc;
    }

    public void menu(Member member) {

        while (true) {
            System.out.println("\n=== LAUNDRY TAMBAHAN ===");
            System.out.println("1. Tambah Laundry Tambahan");
            System.out.println("2. Lihat Status Laundry Tambahan");
            System.out.println("3. Kembali");
            System.out.print("Pilih: ");

            int pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1 -> tambah(member);
                case 2 -> lihatStatus(member);
                case 3 -> { return; }
                default -> System.out.println("Menu tidak valid.");
            }
        }
    }
    private void tambah(Member member) {

        System.out.println("\n=== TAMBAH LAUNDRY TAMBAHAN ===");
        System.out.println("1. Sepatu (25.000)");
        System.out.println("2. Bedcover (25.000)");
        System.out.println("3. Selimut (20.000)");
        System.out.print("Pilih: ");

        int pilih = sc.nextInt();
        sc.nextLine();

        String jenis;
        double harga;

        switch (pilih) {
            case 1 -> { jenis = "SEPATU"; harga = 25000; }
            case 2 -> { jenis = "BEDCOVER"; harga = 25000; }
            case 3 -> { jenis = "SELIMUT"; harga = 20000; }
            default -> {
                System.out.println("Pilihan tidak valid.");
                return;
            }
        }

        System.out.print("Jumlah: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        LaundryTambahan l = new LaundryTambahan(
                member.getMemberId(),
                jenis,
                jumlah,
                harga
        );

        repo.save(l);

        System.out.println("\nLaundry ditambahkan.");
        System.out.println("Total bayar : Rp " + (int) l.getTotalBiaya());
        System.out.println("\nSilakan melakukan transfer ke:");
        System.out.println("BANK BNI");
        System.out.println("No Rekening : 1234567890");
        System.out.println("Atas Nama   : FRESHY LAUNDRY");
        System.out.println("Status      : MENUNGGU konfirmasi pegawai");
    }
    private void lihatStatus(Member member) {

        List<LaundryTambahan> list =
                repo.findByMemberId(member.getMemberId());

        if (list.isEmpty()) {
            System.out.println("Belum ada laundry tambahan.");
            return;
        }

        System.out.println("\n=== STATUS LAUNDRY TAMBAHAN ===");
        System.out.printf(
            "%-5s %-10s %-5s %-10s %-12s%n",
            "ID", "Layanan", "Qty", "Total", "Status"
        );
        System.out.println("------------------------------------------------");

        for (LaundryTambahan l : list) {
            System.out.printf(
                "%-5s %-10s %-5d %-10.0f %-12s%n",
                l.getKodeTambahan(),
                l.getJenisLayanan(),
                l.getJumlah(),
                l.getTotalBiaya(),
                l.getStatusPembayaran()
            );
        }
    }
}


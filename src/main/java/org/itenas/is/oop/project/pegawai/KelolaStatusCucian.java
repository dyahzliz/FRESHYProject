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
import org.itenas.is.oop.project.repository.StatusCucianRepository;

public class KelolaStatusCucian {

    private final StatusCucianRepository repo =
            new StatusCucianRepository();

    private final Scanner sc;

    public KelolaStatusCucian(Scanner sc) {
        this.sc = sc;
    }

    public void menu() {
        while (true) {
            System.out.println("\n=== KELOLA STATUS CUCIAN ===");
            System.out.println("1. Lihat Data Cucian");
            System.out.println("2. Update Status Cucian");
            System.out.println("3. Kembali");
            System.out.print("Pilih: ");

            String input = sc.nextLine();

            switch (input) {
                case "1" -> tampilkan();
                case "2" -> {
                    if (repo.findAktif().isEmpty()) {
                        System.out.println("Tidak ada data cucian yang bisa diperbarui.");
                    } else {
                        updateStatus();
                    }
                }
                case "3" -> { return; }
                default -> System.out.println("Menu tidak valid.");
            }
        }
    }

    private void tampilkan() {

        List<String[]> list = repo.findAktif();

        if (list.isEmpty()) {
            System.out.println("Tidak ada data cucian yang sedang diproses.");
            return;
        }

        System.out.printf(
                "%-6s %-15s %-12s %-12s%n",
                "ID", "Nama", "Status", "Jadwal"
        );
        System.out.println("---------------------------------------------");

        for (String[] d : list) {
            System.out.printf(
                    "CU%-4s %-15s %-12s %-12s%n",
                    d[0], d[1], d[2], d[3]
            );
        }
    }

    private void updateStatus() {

        tampilkan();

        System.out.print("Masukkan ID Cucian (contoh: CU11 atau 11): ");
        String input = sc.nextLine().toUpperCase();

        int cucianId;
        try {
            cucianId = input.startsWith("CU")
                    ? Integer.parseInt(input.substring(2))
                    : Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("ID cucian tidak valid.");
            return;
        }

        System.out.println("Pilih Status:");
        System.out.println("1. DIPROSES");
        System.out.println("2. DIANTAR");
        System.out.print("Pilih: ");
        String pilih = sc.nextLine();

        String status;
        if ("1".equals(pilih)) status = "DIPROSES";
        else if ("2".equals(pilih)) status = "DIANTAR";
        else {
            System.out.println("Pilihan status tidak valid.");
            return;
        }

        boolean sukses = repo.updateStatus(cucianId, status);

        if (sukses) {
            System.out.println("Status cucian diperbarui.");
        } else {
            System.out.println("Gagal memperbarui status cucian.");
        }
    }
}




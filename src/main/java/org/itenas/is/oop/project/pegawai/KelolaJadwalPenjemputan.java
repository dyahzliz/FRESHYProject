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

import org.itenas.is.oop.project.model.JadwalPenjemputan;
import org.itenas.is.oop.project.repository.JadwalPenjemputanRepository;

public class KelolaJadwalPenjemputan {

    private final JadwalPenjemputanRepository repo =
            new JadwalPenjemputanRepository();

    private final Scanner sc;

    public KelolaJadwalPenjemputan(Scanner sc) {
        this.sc = sc;
    }

    public void menu() {
        while (true) {
            System.out.println("\n=== KELOLA JADWAL PENJEMPUTAN ===");
            System.out.println("1. Lihat Jadwal");
            System.out.println("2. Update Status Penjemputan");
            System.out.println("3. Selesaikan Jadwal");
            System.out.println("4. Kembali");
            System.out.print("Pilih: ");

            String input = sc.nextLine();

            int pilih;
            try {
                pilih = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Pilihan harus angka 1–4.");
                continue;
            }

            switch (pilih) {
                case 1 -> tampilkanJadwal();
                case 2 -> updateStatus();
                case 3 -> selesaikanJadwal();
                case 4 -> {
                    return;
                }
                default -> System.out.println("Menu tidak valid.");
            }
        }
    }

    private void tampilkanJadwal() {

        List<JadwalPenjemputan> list = repo.findAllAktif();

        if (list.isEmpty()) {
            System.out.println("Tidak ada jadwal aktif.");
            return;
        }

        System.out.printf(
            "%-5s %-6s %-12s %-10s %-8s %-6s %-12s %-10s%n",
            "ID", "MID", "Tanggal", "Hari", "Jam",
            "Token", "Penjemputan", "Jadwal"
        );
        System.out.println("------------------------------------------------------------------");

        for (JadwalPenjemputan j : list) {
            System.out.printf(
                "%-5s %-6s %-12s %-10s %-8s %-6d %-12s %-10s%n",
                "JA" + String.format("%02d", j.getJadwalId()),
                "ME" + String.format("%02d", j.getMemberId()),
                j.getTanggal(),
                j.getHari(),
                j.getWaktu(),
                j.getTokenKe(),
                j.getStatusPenjemputan(),
                j.getStatusJadwal()
            );
        }
    }

    private void updateStatus() {

        tampilkanJadwal();

        System.out.print("Masukkan ID Jadwal (contoh: JA37): ");
        String input = sc.nextLine().toUpperCase();

        if (!input.startsWith("JA")) {
            System.out.println("Format ID salah. Contoh: JA01");
            return;
        }

        int jadwalId;
        try {
            jadwalId = Integer.parseInt(input.substring(2));
        } catch (NumberFormatException e) {
            System.out.println("ID jadwal tidak valid.");
            return;
        }

        repo.updateStatusPenjemputan(jadwalId);
        System.out.println("Status penjemputan diperbarui.");
    }

    private void selesaikanJadwal() {

        tampilkanJadwal();

        System.out.print("Masukkan ID Jadwal (contoh: JA37): ");
        String input = sc.nextLine().toUpperCase();

        if (!input.startsWith("JA")) {
            System.out.println("Format ID salah.");
            return;
        }

        int jadwalId;
        try {
            jadwalId = Integer.parseInt(input.substring(2));
        } catch (NumberFormatException e) {
            System.out.println("ID jadwal tidak valid.");
            return;
        }

        repo.hapusJadwalTotal(jadwalId);
        System.out.println("Jadwal SELESAI dan dihapus dari sistem.");
    }
}




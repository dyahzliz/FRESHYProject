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
import org.itenas.is.oop.project.model.LaundryTambahan;
import org.itenas.is.oop.project.repository.JadwalPenjemputanRepository;
import org.itenas.is.oop.project.repository.LaundryTambahanRepository;

public class KelolaLaundryTambahanPegawai {

    private final Scanner sc;
    private final LaundryTambahanRepository repo =
            new LaundryTambahanRepository();
    private final JadwalPenjemputanRepository jadwalRepo =
            new JadwalPenjemputanRepository();

    public KelolaLaundryTambahanPegawai(Scanner sc) {
        this.sc = sc;
    }

    public void menu() {

        List<LaundryTambahan> list = repo.findMenunggu();

        if (list.isEmpty()) {
            System.out.println("Tidak ada laundry tambahan menunggu konfirmasi.");
            return;
        }

        System.out.println("\n=== KONFIRMASI LAUNDRY TAMBAHAN ===");
        System.out.printf(
            "%-5s %-6s %-12s %-6s %-10s%n",
            "ID", "MID", "Layanan", "Qty", "Total"
        );
        System.out.println("---------------------------------------------");

        for (LaundryTambahan l : list) {
            System.out.printf(
                "%-5s %-6s %-12s %-6d %-10.0f%n",
                "LA" + String.format("%02d", l.getTambahanId()),
                "ME" + String.format("%02d", l.getMemberId()),
                l.getJenisLayanan(),
                l.getJumlah(),
                l.getTotalBiaya()
            );
        }

        System.out.print("\nMasukkan ID Laundry Tambahan (contoh: LA02): ");
        String input = sc.nextLine().trim().toUpperCase();

        int id;
        try {
            if (input.startsWith("LA")) {
                id = Integer.parseInt(input.substring(2));
            } else {
                id = Integer.parseInt(input);
            }
        } catch (NumberFormatException e) {
            System.out.println("ID Laundry Tambahan tidak valid.");
            return;
        }

        System.out.println("\nPilih aksi:");
        System.out.println("1. Terima Pembayaran");
        System.out.println("2. Batalkan Pembayaran");
        System.out.print("Pilih: ");

        int aksi;
        try {
            aksi = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Pilihan harus angka.");
            return;
        }

        if (aksi == 1) {
            boolean ok = repo.setDiterima(id);
            if (ok) {
                LaundryTambahan l = repo.findById(id);
                jadwalRepo.buatJadwalTambahan(
                        l.getMemberId(),
                        l.getJenisLayanan()
                );
                System.out.println("Pembayaran diterima.");
                System.out.println("Jadwal penjemputan tambahan dibuat.");
            } else {
                System.out.println("Gagal menerima pembayaran.");
            }

        } else if (aksi == 2) {
            boolean ok = repo.setDibatalkan(id);
            if (ok) {
                System.out.println("Pembayaran dibatalkan.");
            } else {
                System.out.println("Gagal membatalkan pembayaran.");
            }

        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }
}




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
import org.itenas.is.oop.project.repository.RiwayatTransaksiRepository;

public class KelolaRiwayatTransaksi {

    private final RiwayatTransaksiRepository repo =
            new RiwayatTransaksiRepository();

    public void tampilkan() {

        List<String[]> data = repo.findAllSelesai();

        System.out.println("\n=== RIWAYAT TRANSAKSI SELESAI ===");
        System.out.printf(
            "%-6s %-15s %-18s %-15s %-20s %-10s%n",
            "MID", "Nama", "Jenis", "Detail", "Tanggal", "Status"
        );
        System.out.println("--------------------------------------------------------------------------");

        if (data.isEmpty()) {
            System.out.println("Belum ada transaksi selesai.");
            return;
        }

        for (String[] d : data) {
            System.out.printf(
                "%-6s %-15s %-18s %-15s %-20s %-10s%n",
                d[0], d[1], d[2], d[3], d[4], d[5]
            );
        }
    }
}


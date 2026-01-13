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
import org.itenas.is.oop.project.model.Member;
import org.itenas.is.oop.project.repository.StatusCucianRepository;

public class KelolaStatusCucianMember {

    private final StatusCucianRepository repo =
            new StatusCucianRepository();

    public void tampilkan(Member member) {

        if (!"AKTIF".equalsIgnoreCase(member.getStatusMembership())) {
            System.out.println("\nMembership Anda belum aktif.");
            System.out.println("Status cucian hanya tersedia untuk member AKTIF.");
            return;
        }

        List<String[]> data =
                repo.findByMemberId(member.getMemberId());

        System.out.println("\n=== STATUS CUCIAN SAYA ===");

        if (data.isEmpty()) {
            System.out.println("Belum ada cucian yang tercatat.");
            return;
        }

        System.out.println("------------------------------------------------");
        System.out.printf(
            "%-6s %-12s %-12s %-15s%n",
            "ID", "Status", "Tanggal", "Keterangan"
        );
        System.out.println("------------------------------------------------");

        for (String[] d : data) {

            String id = "CU" + d[0];
            String status = d[1];
            String tanggal = d[2];

            String keterangan;
            switch (status) {
                case "DIPROSES" ->
                    keterangan = "Sedang dicuci";
                case "DIJEMPUT" ->
                    keterangan = "Siap diantar";
                case "DIANTAR" ->
                    keterangan = "Sudah diantar";
                default ->
                    keterangan = "-";
            }

            System.out.printf(
                "%-6s %-12s %-12s %-15s%n",
                id, status, tanggal, keterangan
            );
        }

        System.out.println("------------------------------------------------");
    }
}



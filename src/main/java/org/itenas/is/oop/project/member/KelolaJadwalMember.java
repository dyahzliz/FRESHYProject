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
import org.itenas.is.oop.project.model.JadwalPenjemputan;
import org.itenas.is.oop.project.model.JadwalPenjemputan;
import org.itenas.is.oop.project.model.Member;
import org.itenas.is.oop.project.repository.JadwalPenjemputanRepository;
import org.itenas.is.oop.project.service.MembershipViewer;

public class KelolaJadwalMember {

    private final JadwalPenjemputanRepository repo =
            new JadwalPenjemputanRepository();
    private final MembershipViewer viewer = new MembershipViewer();

    public void tampilkan(Member member) {

        if (!viewer.isAktif(member)) {
            System.out.println("Membership Anda belum aktif.");
            return;
        }

        List<JadwalPenjemputan> jadwal =
                repo.findByMemberId(member.getMemberId());

        if (jadwal.isEmpty()) {
            System.out.println("Belum ada jadwal penjemputan.");
            return;
        }

        System.out.println("\n====== JADWAL PENJEMPUTAN ======");
        System.out.printf("%-10s %-10s %-5s%n",
                "Tanggal", "Jam", "Token");

        for (JadwalPenjemputan j : jadwal) {
            System.out.printf("%-10s %-10s %-5d%n",
                    j.getTanggal(),
                    j.getWaktu(),
                    j.getTokenKe());
        }
    }
}


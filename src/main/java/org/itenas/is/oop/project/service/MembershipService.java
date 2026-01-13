/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.service;

/**
 *
 * @author Dyah W Sulis T
 */

import org.itenas.is.oop.project.model.Member;
import org.itenas.is.oop.project.repository.MemberRepository;

public class MembershipService {

    private final MemberRepository memberRepository =
            new MemberRepository();

    // ================= AKTIFKAN MEMBERSHIP =================
    public void aktifkanMembership(Member member) {

        memberRepository.aktifkanMembership(
                member.getMemberId()
        );

        System.out.println(
            "Membership aktif. Jadwal penjemputan otomatis dibuat."
        );
    }

    // ================= NONAKTIF =================
    public void nonaktifkanMembership(Member member) {

        memberRepository.nonaktifkanMembership(
                member.getMemberId()
        );

        System.out.println(
            "Membership berhasil dinonaktifkan."
        );
    }

    // ================= AJUKAN PERPANJANGAN =================
    public void ajukanPerpanjangan(
            Member member,
            String paket,
            String alamat
    ) {

        memberRepository.ajukanPerpanjanganMembership(
                member.getMemberId(),
                paket,
                alamat
        );

        System.out.println(
            "Perpanjangan diajukan. Silakan lakukan pembayaran."
        );
    }
}




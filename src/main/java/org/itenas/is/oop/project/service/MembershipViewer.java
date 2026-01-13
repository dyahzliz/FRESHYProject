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

public class MembershipViewer {

    public void tampilkan(Member member) {
        System.out.println("\n=========== DATA MEMBERSHIP ===========");
        System.out.println("Nama            : " + member.getNama());
        System.out.println("Alamat          : " + member.getAlamat());
        System.out.println("No Telepon      : " + member.getNoTelepon());
        System.out.println("Jarak (KM)      : " + member.getJarakKm());
        System.out.println("Paket           : " + member.getPaketMembership());
        System.out.println("Status          : " + member.getStatusMembership());
        System.out.println("Masa Berlaku    : " +
                (member.getMasaBerlaku() == null ? "-" : member.getMasaBerlaku()));
        System.out.println("======================================");
    }

    public boolean isAktif(Member member) {
        return member.getStatusMembership()
                .equalsIgnoreCase("AKTIF");
    }
}


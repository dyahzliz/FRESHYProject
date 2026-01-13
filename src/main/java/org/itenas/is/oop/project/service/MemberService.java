/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.service;

/**
 *
 * @author Dyah W Sulis T
 */



import java.util.List;
import org.itenas.is.oop.project.model.Member;
import org.itenas.is.oop.project.repository.MemberRepository;

public class MemberService {

    private final MemberRepository repo = new MemberRepository();

    // ================== MEMBER ==================

    public void daftar(Member member) {
        repo.save(member);
    }

    public Member login(String noTelepon, String password) {
        return repo.login(noTelepon, password);
    }

    // ================== MEMBERSHIP ==================

    // Ambil SEMUA member
    public List<Member> getAllMember() {
        return repo.findAll();
    }

    // Ambil member yang BELUM AKTIF (INI YANG KURANG)
    public List<Member> getMemberBelumAktif() {
        return repo.findMemberBelumAktif();
    }

    // Aktifkan membership
    public void aktifkanMembership(int memberId) {
        repo.aktifkanMembership(memberId);
    }
}





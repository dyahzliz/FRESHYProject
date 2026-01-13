/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.model;

/**
 *
 * @author Dyah W Sulis T
 */
import java.util.List;
import java.util.Scanner;
import org.itenas.is.oop.project.model.Member;
import org.itenas.is.oop.project.repository.StatusCucianRepository;

public class LihatStatusCucian {

    private final StatusCucianRepository repo =
            new StatusCucianRepository();

    private final Scanner sc;

    public LihatStatusCucian(Scanner sc) {
        this.sc = sc;
    }

public void tampilkan(Member member) {

    List<String[]> data =
            repo.findByMemberId(member.getMemberId());

    System.out.println("\n=== STATUS CUCIAN SAYA ===");

    if (data.isEmpty()) {
        System.out.println("Belum ada status cucian.");
        return;
    }

    System.out.printf(
        "%-6s %-12s %-12s%n",
        "ID", "Status", "Tanggal"
    );
    System.out.println("----------------------------------");

    for (String[] d : data) {
        System.out.printf(
            "%-6s %-12s %-12s%n",
            "CU" + d[0],
            d[1],
            d[2]
        );
    }
}
}



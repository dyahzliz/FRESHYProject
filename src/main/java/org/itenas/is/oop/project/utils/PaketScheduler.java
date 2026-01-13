/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.utils;

/**
 *
 * @author Dyah W Sulis T
 */

import org.itenas.is.oop.project.model.JadwalPenjemputan;
import org.itenas.is.oop.project.model.StatusJadwal;
import org.itenas.is.oop.project.model.StatusPenjemputan;
import org.itenas.is.oop.project.repository.JadwalPenjemputanRepository;

import java.sql.Date;
import java.sql.Time;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

public class PaketScheduler {

    public static void generateJadwal(int memberId, String paket) {

        DayOfWeek[] days;

        if (paket.equalsIgnoreCase("SENIN_KAMIS")) {
            days = new DayOfWeek[]{
                DayOfWeek.MONDAY,
                DayOfWeek.THURSDAY
            };
        } else {
            days = new DayOfWeek[]{
                DayOfWeek.WEDNESDAY,
                DayOfWeek.SATURDAY
            };
        }

        LocalDate start = LocalDate.now();
        JadwalPenjemputanRepository repo =
                new JadwalPenjemputanRepository();

        int token = 1;

        for (int minggu = 0; minggu < 4; minggu++) {
            for (DayOfWeek day : days) {

                LocalDate tanggal = start.with(day).plusWeeks(minggu);

                if (tanggal.isBefore(start)) {
                    continue;
                }

                JadwalPenjemputan j = new JadwalPenjemputan();
                j.setMemberId(memberId);
                j.setTanggal(Date.valueOf(tanggal));
                j.setHari(day.name());
                j.setWaktu(Time.valueOf(LocalTime.of(9, 0)));
                j.setTokenKe(token++);
                j.setStatusPenjemputan(StatusPenjemputan.Menunggu);
                j.setStatusJadwal(StatusJadwal.AKTIF);

                repo.save(j);
            }
        }
    }
}



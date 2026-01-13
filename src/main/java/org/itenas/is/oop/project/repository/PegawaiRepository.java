/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.repository;

/**
 *
 * @author Dyah W Sulis T
 */

import org.itenas.is.oop.project.model.Pegawai;

public class PegawaiRepository {

    private static final Pegawai petugas =
            new Pegawai("freshy", "fresh&easy");

    public Pegawai login(String username, String password) {
        if (petugas.getUsername().equals(username)
                && petugas.getPassword().equals(password)) {
            return petugas;
        }
        return null;
    }
}


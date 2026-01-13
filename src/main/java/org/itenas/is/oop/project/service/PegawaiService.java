/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.service;

/**
 *
 * @author Dyah W Sulis T
 */
import org.itenas.is.oop.project.model.Pegawai;
import org.itenas.is.oop.project.repository.PegawaiRepository;

public class PegawaiService {

    private final PegawaiRepository repo = new PegawaiRepository();

    public boolean login(String username, String password) {
        return repo.login(username, password) != null;
    }
}



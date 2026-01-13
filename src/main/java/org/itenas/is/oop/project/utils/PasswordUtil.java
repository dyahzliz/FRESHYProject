/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.utils;

/**
 *
 * @author Dyah W Sulis T
 */

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class PasswordUtil {

    public String encrypt(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());

            StringBuilder encrypted = new StringBuilder();
            for (byte b : hash) {
                encrypted.append(String.format("%02x", b));
            }
            return encrypted.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error enkripsi password");
        }
    }

    // Verifikasi password
    public boolean verify(String inputPassword, String encryptedPassword) {
        String inputEncrypted = encrypt(inputPassword);
        return inputEncrypted.equals(encryptedPassword);
    }

}


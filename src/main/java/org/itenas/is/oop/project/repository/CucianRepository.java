/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.itenas.is.oop.project.repository;

/**
 *
 * @author Dyah W Sulis T
 */

import org.itenas.is.oop.project.utils.ConnectionFreshy;
import java.sql.*;

public class CucianRepository {

    public void updateStatus(int cucianId, String status) {
        String sql = """
            UPDATE cucian
            SET status_cucian = ?, tanggal_update = NOW()
            WHERE cucian_id = ?
        """;

        try (Connection c = ConnectionFreshy.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, cucianId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


package com.dao;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.cisco.Participant;


public class ParticipantDAO {

    public void addParticipant(Participant p) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO participant(name, age, batch_id) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setInt(3, p.getBatchId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Participant> getAllParticipants() {
        List<Participant> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM participant");
            while (rs.next()) {
                Participant p = new Participant();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setAge(rs.getInt("age"));
                p.setBatchId(rs.getInt("batch_id"));
                list.add(p);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public void updateParticipant(Participant p) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE participant SET name=?, age=?, batch_id=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setInt(3, p.getBatchId());
            ps.setInt(4, p.getId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void deleteParticipant(int id) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "DELETE FROM participant WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}

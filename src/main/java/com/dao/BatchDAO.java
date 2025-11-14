package com.dao;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.cisco.Batch;


public class BatchDAO {

    public void addBatch(Batch b) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO batch(batch_name, time) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, b.getBatchName());
            ps.setString(2, b.getTime());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Batch> getAllBatches() {
        List<Batch> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM batch");
            while (rs.next()) {
                Batch b = new Batch();
                b.setId(rs.getInt("id"));
                b.setBatchName(rs.getString("batch_name"));
                b.setTime(rs.getString("time"));
                list.add(b);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}
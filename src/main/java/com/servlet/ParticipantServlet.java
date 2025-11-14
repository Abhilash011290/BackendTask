package com.servlet;


import java.io.*;

import com.cisco.Participant;
import com.repository.ParticipantRepository;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class ParticipantServlet extends HttpServlet {

    ParticipantRepository repo = new ParticipantRepository();

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String name = req.getParameter("name");
        int age = Integer.parseInt(req.getParameter("age"));
        int batchId = Integer.parseInt(req.getParameter("batchId"));

        Participant p = new Participant(name, age, batchId);
        repo.add(p);

        res.sendRedirect("listParticipants.jsp");
    }

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.sendRedirect("listParticipants.jsp");
    }

    public void doDelete(HttpServletRequest req, HttpServletResponse res) throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        repo.delete(id);
    }
}

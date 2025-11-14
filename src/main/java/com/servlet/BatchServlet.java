package com.servlet;


import java.io.*;

import com.cisco.Batch;
import com.repository.BatchRepository;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class BatchServlet extends HttpServlet {

    BatchRepository repo = new BatchRepository();

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String name = req.getParameter("name");
        String time = req.getParameter("time");

        Batch b = new Batch(name, time);
        repo.add(b);

        res.sendRedirect("listBatches.jsp");
    }
}

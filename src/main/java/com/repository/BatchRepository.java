package com.repository;


import java.util.List;

import com.cisco.Batch;
import com.dao.BatchDAO;

public class BatchRepository {

    BatchDAO dao = new BatchDAO();

    public void add(Batch b) { dao.addBatch(b); }

    public List<Batch> getAll() { return dao.getAllBatches(); }
}


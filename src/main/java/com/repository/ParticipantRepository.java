package com.repository;


import java.util.List;

import com.cisco.Participant;
import com.dao.ParticipantDAO;

public class ParticipantRepository {

    ParticipantDAO dao = new ParticipantDAO();

    public void add(Participant p) {
        dao.addParticipant(p);
    }

    public List<Participant> getAll() {
        return dao.getAllParticipants();
    }

    public void update(Participant p) {
        dao.updateParticipant(p);
    }

    public void delete(int id) {
        dao.deleteParticipant(id);
    }
}


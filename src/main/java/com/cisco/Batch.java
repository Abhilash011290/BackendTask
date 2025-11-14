package com.cisco;

public class Batch {
    private int id;
    private String batchName;
    private String time;

    public Batch() {}

    public Batch(String batchName, String time) {
        this.batchName = batchName;
        this.time = time;
    }

    // getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getBatchName() { return batchName; }
    public void setBatchName(String batchName) { this.batchName = batchName; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
}

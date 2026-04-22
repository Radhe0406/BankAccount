package model;

import java.sql.Timestamp;

public class Transaction {

    private int id;
    private String senderAcc;
    private String receiverAcc;
    private double amount;
    private String type;
    private Timestamp createdAt;

    public Transaction() {}

    public Transaction(String senderAcc, String receiverAcc, double amount, String type) {
        this.senderAcc = senderAcc;
        this.receiverAcc = receiverAcc;
        this.amount = amount;
        this.type = type;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getSenderAcc() { return senderAcc; }
    public void setSenderAcc(String senderAcc) { this.senderAcc = senderAcc; }

    public String getReceiverAcc() { return receiverAcc; }
    public void setReceiverAcc(String receiverAcc) { this.receiverAcc = receiverAcc; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
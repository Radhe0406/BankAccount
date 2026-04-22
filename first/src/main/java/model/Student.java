package model;

import java.sql.Timestamp;

public class Student {

    private int id;
    private String accountNumber;
    private String name;
    private String email;
    private String password;
    private String pin;
    private double balance;
    private int loginAttempts;
    private int pinAttempts;
    private Timestamp lockUntil;

    public Student() {}

    public Student(String accountNumber, String name, String email,
                   String password, String pin, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.email = email;
        this.password = password;
        this.pin = pin;
        this.balance = balance;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public int getLoginAttempts() { return loginAttempts; }
    public void setLoginAttempts(int loginAttempts) { this.loginAttempts = loginAttempts; }

    public int getPinAttempts() { return pinAttempts; }
    public void setPinAttempts(int pinAttempts) { this.pinAttempts = pinAttempts; }

    public Timestamp getLockUntil() { return lockUntil; }
    public void setLockUntil(Timestamp lockUntil) { this.lockUntil = lockUntil; }
}
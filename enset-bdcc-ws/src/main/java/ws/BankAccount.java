package ws;

import java.util.Date;

public class BankAccount {
    private int accountId;
    private double balance;
    private Date createdAt;

    public BankAccount() {
    }

    public BankAccount(int accountId,double balance, Date createdAt) {
        this.balance = balance;
        this.accountId = accountId;
        this.createdAt = createdAt;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}





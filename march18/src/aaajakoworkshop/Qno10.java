package aaajakoworkshop;

public class Qno10 {
    private double balance; 

    public Qno10(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        Qno10 account = new Qno10(1000);
        System.out.println("Balance: " + account.getBalance());
    }
}
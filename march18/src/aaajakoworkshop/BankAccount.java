package aaajakoworkshop;

public class BankAccount {
    
    int accNum;
    double balance;
    String accHolderName;
    String accHolderAddress;
    
    public double depositMoney(double amount) {
        double balances = amount + balance;
        return balances;
    }
    
    public double withDrawMoney(double amount) {
        if (amount < balance) {
            double balances = balance - amount;
            return balances;
        } else {
            return balance;
        }
    }

    public static void main(String[] args) {
        
        BankAccount bA = new BankAccount();
        
        bA.accNum = 123456789;
        bA.balance = 20000;
        bA.accHolderName = "Sulav";
        bA.accHolderAddress = "Naxal";

        System.out.println("Bank Account Details:");
        System.out.println("Account Number: " + bA.accNum);
        System.out.println("Balance: " + bA.balance);
        System.out.println("Account Holder Name: " + bA.accHolderName);
        System.out.println("Account Holder Address: " + bA.accHolderAddress);
        
        System.out.println("New Balance after deposit: " + bA.depositMoney(5000));
        
        System.out.println("New Balance after withdrawal: " + bA.withDrawMoney(7000));
    }
    }

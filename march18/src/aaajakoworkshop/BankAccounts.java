package aaajakoworkshop;

class BankAccountss {
    private String accountNumber;
    private double balance;

    public BankAccountss(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber + ", Balance: " + balance;
    }
}

// Customer Class
class Customer {
    private int customerId;
    private String name;
    private BankAccountss bankAccount;

    public Customer(int customerId, String name, BankAccountss bankAccount) {
        this.customerId = customerId;
        this.name = name;
        this.bankAccount = bankAccount;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BankAccountss getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(BankAccountss bankAccount) {
        this.bankAccount = bankAccount;
    }

    
    public String toString() {
        return "Customer ID: " + customerId + ", Name: " + name + ", Bank Account: [" + bankAccount + "]";
    }
}


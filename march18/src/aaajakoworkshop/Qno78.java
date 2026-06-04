//Constructors
//Implement a parameterized constructor for the BankAccount class that initializes the account attributes. Create an object using this constructor.

package aaajakoworkshop;

public class Qno78 {

    static class BankAccount {
        int accountNumber;
        String accountHolderName;
        String accountHolderAddress;
        double balance;

        public BankAccount() {
            System.out.println("User created");
        }

        public BankAccount(String accountHolderName, int accountNumber, String accountHolderAddress) {
            this.accountHolderName = accountHolderName;
            this.accountNumber = accountNumber;
            this.accountHolderAddress = accountHolderAddress;
            System.out.println("Account created for: " + accountHolderName);
        }

        public void displayDetail() {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Account Holder Name: " + accountHolderName);
            System.out.println("Account Holder Address: " + accountHolderAddress);
            System.out.println("Balance: " + balance);
        }
    }

    public static void main(String[] args) {
//        BankAccount bA1 = new BankAccount();
        BankAccount bA2 = new BankAccount("Salav", 12345, "Naxal");
        bA2.displayDetail();
    }
}

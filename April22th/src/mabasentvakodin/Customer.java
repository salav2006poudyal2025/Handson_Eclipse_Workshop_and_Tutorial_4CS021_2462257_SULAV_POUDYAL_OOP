package mabasentvakodin;

public class Customer {
 private String firstName;
 private String lastName;

 public Customer(String firstName, String lastName) {
     this.firstName = firstName;
     this.lastName = lastName;
 }

 public String getFullName() {
     return firstName + " " + lastName;
 }
}

class Account extends Customer {
 private String accountNumber;
 private double balance;

 public Account(String firstName, String lastName, String accountNumber, double balance) {
     super(firstName, lastName);
     this.accountNumber = accountNumber;
     this.balance = balance;
 }

 public void deposit(double amount) {
     balance += amount;
     System.out.println("Deposited: " + amount + ", New Balance: " + balance);
 }

 public void withdraw(double amount) {
     if (balance >= amount) {
         balance -= amount;
         System.out.println("Withdrawn: " + amount + ", New Balance: " + balance);
     } else {
         System.out.println("Insufficient funds!");
     }
 }

 public String getAccountNumber() {
     return accountNumber;
 }

 public double getBalance() {
     return balance;
 }
}

class Transaction {
 public static void transfer(Account fromAccount, Account toAccount, double amount) {
     if (fromAccount.getBalance() >= amount) {
         fromAccount.withdraw(amount);
         toAccount.deposit(amount);
         System.out.println("Transferred: " + amount + " from " + fromAccount.getAccountNumber() +
                 " to " + toAccount.getAccountNumber());
     } else {
         System.out.println("Transfer failed: Insufficient funds!");
     }
 }
}

class Test {
 public static void main(String[] args) {
     Account acc1 = new Account("John", "Doe", "12345", 1000);
     Account acc2 = new Account("Jane", "Smith", "67890", 500);

     acc1.deposit(200);
     acc1.withdraw(150);
     Transaction.transfer(acc1, acc2, 300);
 }
}

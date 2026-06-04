package aaajakotutorial;

abstract class Bank {
    abstract int getBalance();
}
class BankA extends Bank {
    private int balance = 100;

    @Override
    int getBalance() {
        return balance;
    }
}
class BankB extends Bank {
    private int balance = 150;

    @Override
    int getBalance() {
        return balance;
    }
}
class BankC extends Bank {
    private int balance = 200;

    @Override
    int getBalance() {
        return balance;
    }
}
public class BankTest {
    public static void main(String[] args) {
        Bank bankA = new BankA();
        Bank bankB = new BankB();
        Bank bankC = new BankC();
        System.out.println("BalanceBank A: " + bankA.getBalance());
        System.out.println("BalanceBank B: " + bankB.getBalance());
        System.out.println("BalanceBank C: " + bankC.getBalance());
    }
}

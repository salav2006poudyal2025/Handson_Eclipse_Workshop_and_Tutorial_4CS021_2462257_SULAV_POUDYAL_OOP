package aaajakoworkshop;
public class BankAccountsss {
    public static void main(String[] args) {
        BankAccountss account1 = new BankAccountss("123456789", 5000.00);
        BankAccountss account2 = new BankAccountss("987654321", 10000.00);

        Customer customer1 = new Customer(1, "Alice", account1);
        Customer customer2 = new Customer(2, "Bob", account2);

        System.out.println("Customer 1 Details:");
        System.out.println(customer1);
        System.out.println("\nCustomer 2 Details:");
        System.out.println(customer2);

        customer1.setName("Alice Johnson");
        customer1.getBankAccount().setBalance(customer1.getBankAccount().getBalance() + 2000);

        System.out.println("\nUpdated Customer 1 Details:");
        System.out.println(customer1);
    }
}


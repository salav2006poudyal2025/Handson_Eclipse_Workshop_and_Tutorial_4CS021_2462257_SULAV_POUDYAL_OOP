package aajakoworkshop;
import java.util.HashMap;
import java.util.Map;

public class ContactManager {
    public static void main(String[] args) {
        // Create a HashMap to store contact information
        HashMap<String, String> contacts = new HashMap<>();

        // Add contacts
        contacts.put("Alice", "123-456-7890");
        contacts.put("Bob", "987-654-3210");
        contacts.put("Charlie", "555-123-4567");

        // Print all contacts
        System.out.println("Contact List:");
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            System.out.println("Name: " + entry.getKey() + ", Phone: " + entry.getValue());
        }

        // Example: Lookup a contact by name
        String searchName = "Alice";
        if (contacts.containsKey(searchName)) {
            System.out.println("\nPhone number for " + searchName + ": " + contacts.get(searchName));
        } else {
            System.out.println("\n" + searchName + " not found in contacts.");
        }
    }
}

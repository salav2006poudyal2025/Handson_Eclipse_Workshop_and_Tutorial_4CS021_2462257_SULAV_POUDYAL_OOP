//You have a text file which contains the information about the Electronic and Computing product separated by ; (semicolon). The text file has the following attributes.
//a. product(String), price(Double)
//Write a program to read the content from the text file, find the average sales of the product and export it to the csv file.
//Make sure you have the multiple products in the text file. For example
//product;price
//Laptop; 40,000.0
//SmartPhone; 50,000.0
//SmartPhone; 60,000.0
//Laptop;80,000
package aaajakoworkshop9;
import java.io.*;
import java.util.*;

public class ProductSalesProcessor {

    public static void main(String[] args) {
        Map<String, Double> totalPriceMap = new HashMap<>();
        Map<String, Integer> countMap = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("products.txt"))) {
            String line = reader.readLine(); 
            line = reader.readLine(); 
            while (line != null) {
                String[] parts = line.split(";");
                if (parts.length == 2) {
                    String product = parts[0].trim();
                    String priceString = parts[1].trim().replace(",", "");
                    double price = Double.parseDouble(priceString);

                    totalPriceMap.put(product, totalPriceMap.getOrDefault(product, 0.0) + price);
                    countMap.put(product, countMap.getOrDefault(product, 0) + 1);
                }
                line = reader.readLine(); 
            }
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
            e.printStackTrace();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("average_sales.csv"))) {
            writer.append("Product,AveragePrice\n");

            for (String product : totalPriceMap.keySet()) {
                double total = totalPriceMap.get(product);
                int count = countMap.get(product);
                double average = total / count;

                writer.append(product)
                      .append(",")
                      .append(String.format("%.2f", average))
                      .append("\n");
            }

            System.out.println("Average sales data written to average_sales.csv");

        } catch (IOException e) {
            System.out.println("Error writing to CSV file: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

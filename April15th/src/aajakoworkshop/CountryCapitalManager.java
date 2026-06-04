package aajakoworkshop;
import java.util.HashMap;
import java.util.Map;
public class CountryCapitalManager {
    public static void main(String[] args) {
        HashMap<String, String> countryCapitals = new HashMap<>();

        countryCapitals.put("USA", "Washington D.C.");
        countryCapitals.put("France", "Paris");
        countryCapitals.put("Japan", "Tokyo");
        countryCapitals.put("India", "New Delhi");
        countryCapitals.put("Australia", "Canberra");

        System.out.println("Country-Capital List:");
        printMap(countryCapitals);

        String country = "Japan";
        String capital = getCapital(countryCapitals, country);
        System.out.println("\nCapital of " + country + ": " + capital);

        String searchCapital = "Paris";
        boolean exists = containsCapital(countryCapitals, searchCapital);
        System.out.println("\nDoes the capital '" + searchCapital + "' exist? " + exists);

        System.out.println("\nManual Iteration of Country-Capital Pairs:");
        for (Map.Entry<String, String> entry : countryCapitals.entrySet()) {
            System.out.println("Country: " + entry.getKey() + ", Capital: " + entry.getValue());
        }
    }

    public static void printMap(HashMap<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println("Country: " + entry.getKey() + ", Capital: " + entry.getValue());
        }
    }

    public static String getCapital(HashMap<String, String> map, String country) {
        return map.getOrDefault(country, "Capital not found");
    }

    public static boolean containsCapital(HashMap<String, String> map, String capital) {
        return map.containsValue(capital);
    }
}

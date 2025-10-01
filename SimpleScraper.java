import java.io.FileWriter;
import java.io.IOException;

public class SimpleScraper {
    public static void main(String[] args) {
        // Fake product data (like we extracted from a website)
        String[] productNames = {"Laptop", "Headphones", "Smartphone"};
        String[] productPrices = {"₹55,000", "₹2,500", "₹30,000"};
        String[] productRatings = {"4.5", "4.0", "4.7"};

        try {
            // Create CSV file
            FileWriter csvWriter = new FileWriter("products.csv");
            csvWriter.append("Name,Price,Rating\n");

            // Write product info
            for (int i = 0; i < productNames.length; i++) {
                csvWriter.append(productNames[i]).append(",");
                csvWriter.append(productPrices[i]).append(",");
                csvWriter.append(productRatings[i]).append("\n");
            }

            csvWriter.flush();
            csvWriter.close();
            System.out.println(" Data saved to products.csv");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
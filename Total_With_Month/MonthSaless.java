import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class MonthSaless {
    public static void main(String[] args) {

        String filePath = "C:\\Users\\Mubashir\\Downloads\\Data_Amount_Total\\EVE01Sales.txt";


        HashMap<String, Integer> products = new HashMap<>();

        try {
            File file = new File(filePath);
            Scanner fileScanner = new Scanner(file);


            if (fileScanner.hasNextLine()) {
                fileScanner.nextLine();
            }

            while (fileScanner.hasNextLine()) 
            {
                String line = fileScanner.nextLine();

                String[] parts = line.split("\t");

                String[] Date = parts[0].split("-");
                String month = Date[1];
                int quantity = Integer.parseInt(parts[4]);
                int unitPrice = Integer.parseInt(parts[5]);

                int totalSale = quantity * unitPrice;


                products.put(month, products.getOrDefault(month, 0) + totalSale);
            }

            fileScanner.close();


            System.out.println("Total Sales by Month:");

            for (String entry: products.keySet()) 
            {
                System.out.println(entry + " : " + products.get(entry));
            }

        } 

        catch (FileNotFoundException e) 
        {
            System.out.println("File not found!");
        } 

        catch (Exception e) 
        {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}


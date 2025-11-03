import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class Challenge {
    public static void main(String[] args) {

        String filePath = "C:\\Users\\Mubashir\\Downloads\\Data_Amount_Total\\EVE01Sales.txt";


        HashMap<String, Integer> products = new HashMap<>();

        try {
            File file = new File(filePath);
            Scanner fileScanner = new Scanner(file);

            String headerline = "";

            if (fileScanner.hasNextLine()) {
                headerline = fileScanner.nextLine();
            }

            System.out.println("Choose your field to print product sales");

            for (int split = 0; split < headerline.split("\t").length -2; split++) {
                System.out.println(split+1 + ". " + headerline.split("\t")[split]);
            }

            Scanner input = new Scanner(System.in);

            int inp = input.nextInt();

            while (inp < 1 || inp > 4) {
                System.out.println("Choose correct option");
                inp = input.nextInt();
            }

            while (fileScanner.hasNextLine()) 
            {
                String line = fileScanner.nextLine();

                String[] parts = line.split("\t");


                String productName = parts[inp-1];
                int quantity = Integer.parseInt(parts[4]);
                int unitPrice = Integer.parseInt(parts[5]);

                int totalSale = quantity * unitPrice;


                products.put(productName, products.getOrDefault(productName, 0) + totalSale);
            }

            fileScanner.close();


            System.out.println("Total Sales by:" + headerline.split("\t")[inp-1]);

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

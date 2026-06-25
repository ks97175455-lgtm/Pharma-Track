package service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CSVStorage {

    // Save Medicine
    public static void saveMedicine(
            int id,
            String name,
            int stock,
            double price,
            String expiry)
    {
        try
        {
            File file =
                    new File("medicines.csv");

            boolean isNewFile =
                    !file.exists();

            FileWriter writer =
                    new FileWriter(
                            file,
                            true);

            // Write header only once
            if(isNewFile)
            {
                writer.write(
                        "ID,Name,Stock,Price,Expiry\n");
            }

            writer.write(
                    id + "," +
                    name + "," +
                    stock + "," +
                    price + "," +
                    expiry + "\n");

            writer.close();
        }
        catch(IOException e)
        {
            System.out.println(
                    "CSV Error: "
                    + e.getMessage());
        }
    }

    // Reset CSV File
    public static void clearCSV()
    {
        try
        {
            FileWriter writer =
                    new FileWriter(
                            "medicines.csv");

            writer.write(
                    "ID,Name,Stock,Price,Expiry\n");

            writer.close();
        }
        catch(IOException e)
        {
            System.out.println(
                    "Reset Failed");
        }
    }
}
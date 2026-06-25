package service;

import java.util.ArrayList;
import model.Medicine;

public class AnalyticsService {

    private ArrayList<Medicine> medicines;

    public AnalyticsService(ArrayList<Medicine> medicines) {

        this.medicines = medicines;
    }

    // ---------------- TOTAL MEDICINES ----------------

    public void totalMedicines() {

        System.out.println("\nTotal Medicines : "
                + medicines.size());
    }

    // ---------------- TOTAL STOCK ----------------

    public void totalStock() {

        int total = 0;

        for (Medicine medicine : medicines) {

            total += medicine.getQuantity();
        }

        System.out.println("Total Stock : "
                + total);
    }

    // ---------------- TOTAL INVENTORY VALUE ----------------

    public void totalInventoryValue() {

        double total = 0;

        for (Medicine medicine : medicines) {

            total += medicine.getPrice()
                    * medicine.getQuantity();
        }

        System.out.println("Inventory Value : ₹"
                + total);
    }

    // ---------------- LOW STOCK ----------------

    public void lowStockReport() {

        System.out.println("\nLow Stock Medicines\n");

        boolean found = false;

        for (Medicine medicine : medicines) {

            if (medicine.getQuantity() < 50) {

                medicine.displayMedicine();

                found = true;
            }
        }

        if (!found) {

            System.out.println("No Low Stock Medicines.");
        }
    }

    // ---------------- EXPIRY REPORT ----------------

    public void expiryReport() {

        System.out.println("\nMedicine Expiry Report\n");

        for (Medicine medicine : medicines) {

            System.out.println(
                    medicine.getMedicineName()
                            + " -> "
                            + medicine.getExpiryDate());
        }
    }

    // ---------------- DISPLAY ----------------

    public void generateReport() {

        System.out.println("\n========== ANALYTICS ==========");

        totalMedicines();

        totalStock();

        totalInventoryValue();

        lowStockReport();

        expiryReport();
    }
}
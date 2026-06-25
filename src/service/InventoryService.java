package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import database.MedicineDAO;
import model.Medicine;

public class InventoryService {

    private MedicineDAO dao;
    private ArrayList<Medicine> medicines;

    public InventoryService() {

        dao = new MedicineDAO();
        medicines = dao.getAllMedicines();
    }

    // ---------------- ADD ----------------

    public void addMedicine(Scanner sc) {

        System.out.print("Medicine ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Medicine Name : ");
        String name = sc.nextLine();

        System.out.print("Quantity : ");
        int qty = sc.nextInt();

        System.out.print("Price : ");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.print("Expiry Date (YYYY-MM-DD) : ");
        LocalDate expiry = LocalDate.parse(sc.nextLine());

        Medicine medicine =
                new Medicine(id, name, qty, price, expiry);

        dao.addMedicine(medicine);

        medicines = dao.getAllMedicines();

        System.out.println("\nMedicine Added Successfully.");
    }

    // ---------------- DISPLAY ----------------

    public void displayMedicines() {

        medicines = dao.getAllMedicines();

        if (medicines.isEmpty()) {

            System.out.println("\nNo Medicines Available.");
            return;
        }

        for (Medicine m : medicines) {

            m.displayMedicine();
        }
    }

    // ---------------- SEARCH ----------------

    public Medicine searchMedicine(int id) {

        return dao.searchMedicine(id);
    }

    // ---------------- UPDATE ----------------

    public void updateMedicine(Scanner sc) {

        System.out.print("Enter Medicine ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        Medicine m = dao.searchMedicine(id);

        if (m == null) {

            System.out.println("Medicine Not Found.");
            return;
        }

        System.out.print("New Name : ");
        m.setMedicineName(sc.nextLine());

        System.out.print("New Quantity : ");
        m.setQuantity(sc.nextInt());

        System.out.print("New Price : ");
        m.setPrice(sc.nextDouble());
        sc.nextLine();

        System.out.print("New Expiry Date (YYYY-MM-DD) : ");
        m.setExpiryDate(LocalDate.parse(sc.nextLine()));

        dao.updateMedicine(m);

        medicines = dao.getAllMedicines();

        System.out.println("Medicine Updated.");
    }

    // ---------------- DELETE ----------------

    public void deleteMedicine(Scanner sc) {

        System.out.print("Medicine ID : ");
        int id = sc.nextInt();

        Medicine m = dao.searchMedicine(id);

        if (m == null) {

            System.out.println("Medicine Not Found.");
            return;
        }

        dao.deleteMedicine(id);

        medicines = dao.getAllMedicines();

        System.out.println("Medicine Deleted.");
    }

    // ---------------- GET LIST ----------------

    public ArrayList<Medicine> getMedicines() {

        medicines = dao.getAllMedicines();

        return medicines;
    }
}
package model;

import java.time.LocalDate;

public class Medicine {

    private int medicineId;
    private String medicineName;
    private int quantity;
    private double price;
    private LocalDate expiryDate;

    public Medicine() {
    }

    public Medicine(int medicineId, String medicineName, int quantity,
                    double price, LocalDate expiryDate) {
        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.quantity = quantity;
        this.price = price;
        this.expiryDate = expiryDate;
    }

    public int getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(int medicineId) {
        this.medicineId = medicineId;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void displayMedicine() {
        System.out.println("--------------------------------");
        System.out.println("Medicine ID   : " + medicineId);
        System.out.println("Medicine Name : " + medicineName);
        System.out.println("Quantity      : " + quantity);
        System.out.println("Price         : ₹" + price);
        System.out.println("Expiry Date   : " + expiryDate);
        System.out.println("--------------------------------");
    }

    @Override
    public String toString() {
        return medicineId + "," +
               medicineName + "," +
               quantity + "," +
               price + "," +
               expiryDate;
    }
}
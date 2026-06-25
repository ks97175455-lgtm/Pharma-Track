package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import model.Medicine;

public class MedicineDAO {

    // ---------------- ADD ----------------

    public void addMedicine(Medicine medicine) {

        String sql = "INSERT INTO medicines(medicine_id, medicine_name, quantity, price, expiry_date) VALUES(?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, medicine.getMedicineId());
            ps.setString(2, medicine.getMedicineName());
            ps.setInt(3, medicine.getQuantity());
            ps.setDouble(4, medicine.getPrice());
            ps.setDate(5, java.sql.Date.valueOf(medicine.getExpiryDate()));

            ps.executeUpdate();

            System.out.println("Medicine Added Successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- VIEW ----------------

    public ArrayList<Medicine> getAllMedicines() {

        ArrayList<Medicine> list = new ArrayList<>();

        String sql = "SELECT * FROM medicines";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Medicine medicine = new Medicine(
                        rs.getInt("medicine_id"),
                        rs.getString("medicine_name"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getDate("expiry_date").toLocalDate()
                );

                list.add(medicine);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ---------------- SEARCH ----------------

    public Medicine searchMedicine(int id) {

        String sql = "SELECT * FROM medicines WHERE medicine_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Medicine(
                        rs.getInt("medicine_id"),
                        rs.getString("medicine_name"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getDate("expiry_date").toLocalDate()
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // ---------------- UPDATE ----------------

    public void updateMedicine(Medicine medicine) {

        String sql = "UPDATE medicines SET medicine_name=?, quantity=?, price=?, expiry_date=? WHERE medicine_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, medicine.getMedicineName());
            ps.setInt(2, medicine.getQuantity());
            ps.setDouble(3, medicine.getPrice());
            ps.setDate(4, java.sql.Date.valueOf(medicine.getExpiryDate()));
            ps.setInt(5, medicine.getMedicineId());

            ps.executeUpdate();

            System.out.println("Medicine Updated Successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- DELETE ----------------

    public void deleteMedicine(int id) {

        String sql = "DELETE FROM medicines WHERE medicine_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Medicine Deleted Successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
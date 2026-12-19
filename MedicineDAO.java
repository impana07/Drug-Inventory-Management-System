import java.time.LocalDate;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MedicineDAO {

    public static ArrayList<Medicine> getAllMedicines()
            throws SQLException {

        ArrayList<Medicine> medicines = new ArrayList<>();

        String sql = "SELECT name, quantity, expiry_date FROM medicines";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery()
        ) {

            while (rs.next()) {

                String name = rs.getString("name");
                int quantity = rs.getInt("quantity");

                java.sql.Date sqlDate = rs.getDate("expiry_date");

                medicines.add(
                    new Medicine(
                        name,
                        quantity,
                        sqlDate.toLocalDate()
                    )
                );
            }
        }

        return medicines;
    }
    public static boolean insertMedicine(
        String name, int quantity, LocalDate expiryDate)
        throws SQLException {

    String sql = "INSERT INTO medicines (name, quantity, expiry_date) VALUES (?, ?, ?)";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement pst = con.prepareStatement(sql)
    ) {
        pst.setString(1, name);
        pst.setInt(2, quantity);
        pst.setDate(3, java.sql.Date.valueOf(expiryDate));

        int rows = pst.executeUpdate();

        return rows > 0;
    }
}
public static boolean updateMedicine(
        String name, int quantity, LocalDate expiryDate)
        throws SQLException {

    String sql = "UPDATE medicines SET quantity = ?, expiry_date = ? WHERE name = ?";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement pst = con.prepareStatement(sql)
    ) {
        pst.setInt(1, quantity);
        pst.setDate(2, java.sql.Date.valueOf(expiryDate));
        pst.setString(3, name);

        int rows = pst.executeUpdate();

        return rows > 0;
    }
}
public static boolean deleteMedicine(String name)
        throws SQLException {

    String sql = "DELETE FROM medicines WHERE name = ?";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement pst = con.prepareStatement(sql)
    ) {
        pst.setString(1, name);

        int rows = pst.executeUpdate();

        return rows > 0;
    }
}
}

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewProducts {

    public static void main(String[] args) {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM products");

            System.out.println("===== PRODUCT LIST =====");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("product_id") + " | " +
                        rs.getString("product_name") + " | " +
                        rs.getDouble("price") + " | " +
                        rs.getInt("quantity")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
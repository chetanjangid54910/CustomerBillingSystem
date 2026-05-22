import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddProduct {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Product Name:");
        String name = sc.nextLine();

        System.out.println("Enter Product Price:");
        double price = sc.nextDouble();

        System.out.println("Enter Product Quantity:");
        int qty = sc.nextInt();

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO products(product_name, price, quantity) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, qty);

            int result = ps.executeUpdate();

            if(result > 0) {
                System.out.println("Product Added Successfully");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
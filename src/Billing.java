import java.util.Scanner;

public class Billing {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== CUSTOMER BILLING SYSTEM =====");

        System.out.println("Enter Customer Name:");
        String customer = sc.nextLine();

        System.out.println("Enter Product Name:");
        String product = sc.nextLine();

        System.out.println("Enter Product Price:");
        double price = sc.nextDouble();

        System.out.println("Enter Quantity:");
        int qty = sc.nextInt();

        double subtotal = price * qty;
        double gst = subtotal * 0.18;
        double discount = 50;

        double total = subtotal + gst - discount;

        System.out.println("\n===== FINAL BILL =====");

        System.out.println("Customer Name : " + customer);
        System.out.println("Product Name  : " + product);
        System.out.println("Price         : " + price);
        System.out.println("Quantity      : " + qty);
        System.out.println("Subtotal      : " + subtotal);
        System.out.println("GST (18%)     : " + gst);
        System.out.println("Discount      : " + discount);
        System.out.println("Total Amount  : " + total);

        System.out.println("=========================");
    }
}
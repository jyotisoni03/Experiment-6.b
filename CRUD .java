import java.sql.*;
import java.util.Scanner;

public class ProductCRUD {
    static final String URL = "jdbc:mysql://localhost:3306/testdb";
    static final String USER = "root";
    static final String PASS = "your_password";

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = DriverManager.getConnection(URL, USER, PASS);

        while (true) {
            System.out.println("\n1. Add Product\n2. View Products\n3. Update Product\n4. Delete Product\n5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct(con, sc);
                    break;
                case 2:
                    viewProducts(con);
                    break;
                case 3:
                    updateProduct(con, sc);
                    break;
                case 4:
                    deleteProduct(con, sc);
                    break;
                case 5:
                    con.close();
                    System.exit(0);
            }
        }
    }

    static void addProduct(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter name: ");
        String name = sc.next();
        System.out.print("Enter price: ");
        double price = sc.nextDouble();
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        PreparedStatement ps = con.prepareStatement("INSERT INTO product(name, price, quantity) VALUES (?, ?, ?)");
        ps.setString(1, name);
        ps.setDouble(2, price);
        ps.setInt(3, qty);
        ps.executeUpdate();
        System.out.println("Product added successfully!");
    }

    static void viewProducts(Connection con) throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM product");
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " +
                    rs.getDouble("price") + " | " + rs.getInt("quantity"));
        }
    }

    static void updateProduct(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter product ID to update: ");
        int id = sc.nextInt();
        System.out.print("Enter new price: ");
        double price = sc.nextDouble();

        PreparedStatement ps = con.prepareStatement("UPDATE product SET price=? WHERE id=?");
        ps.setDouble(1, price);
        ps.setInt(2, id);
        ps.executeUpdate();
        System.out.println("Product updated successfully!");
    }

    static void deleteProduct(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter product ID to delete: ");
        int id = sc.nextInt();
        PreparedStatement ps = con.prepareStatement("DELETE FROM product WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Product deleted successfully!");
    }
}

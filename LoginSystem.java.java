import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class LoginSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== LOGIN AUTHENTICATION SYSTEM =====");

        System.out.print("Enter Username : ");
        String username = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        try {

            Connection conn = DBConnection.createConnection();

            String query = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement pst = conn.prepareStatement(query);

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                System.out.println("Login Successful ✔");

            } else {

                System.out.println("Invalid Username or Password ❌");

            }

        } catch (Exception e) {

            System.out.println("Error : " + e);

        }

        sc.close();
    }
}
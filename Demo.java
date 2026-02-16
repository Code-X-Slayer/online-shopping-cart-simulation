import java.util.Scanner;
import java.sql.*;

public class Demo {

    private static void closeResources(Connection con, Statement st, ResultSet rs) {
        try {
            if (rs != null)
                rs.close();
            if (st != null)
                st.close();
            if (con != null)
                con.close();
            System.out.println("Resources closed");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void dropTable(Statement st) {
        try {
            String sql = "DROP TABLE IF EXISTS Student;";
            st.executeUpdate(sql);
            System.out.println("Table dropped");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void createTable(Statement st) throws Exception {
        try {
            String sql = """
                        CREATE TABLE IF NOT EXISTS Student (
                            sid INT PRIMARY KEY AUTO_INCREMENT,
                            sname VARCHAR(50),
                            srollno INT,
                            saddress VARCHAR(50)
                        )
                    """;
            st.executeUpdate(sql);
            System.out.println("Table created");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void insertData(Statement st) throws Exception {
        try {
            String sql = """
                        INSERT INTO Student VALUES
                        (1, 'John', 123, '123 Main St'),
                        (2, 'Prasad', 234, '234 Main St')
                    """;
            st.executeUpdate(sql);
            System.out.println("Data inserted");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void fetchData(Statement st) throws Exception {
        try {
            String sql = "SELECT * FROM Student";
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + rs.getString(4));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Connection createConnection(String url, String user, String password) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            return con;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private static Statement createStatement(Connection con) {
        try {
            Statement st = con.createStatement();
            return st;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        try {
            con = createConnection("jdbc:mysql://localhost:3306/demo", "root", "Root@123");
            st = createStatement(con);
            dropTable(st);
            createTable(st);
            insertData(st);
            fetchData(st);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(con, st, rs);
            sc.close();
        }
    }
}
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import model.DbConnection;
import model.User;

/** CI smoke test: needs MySQL running with the payroll database imported. */
public class SmokeTest {

    static void check(boolean ok, String name) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
        if (!ok) {
            System.exit(1);
        }
    }

    static boolean login(String name, String password) throws Exception {
        User user = new User();
        user.setUserName(name);
        user.setPassword(password);
        return user.isUser().next();
    }

    public static void main(String[] args) {
        try {
            Connection conn = DbConnection.getDbConnection();
            check(conn != null, "database connection");

            String[] tables = {"employee", "salary_details", "tbl_leave", "user"};
            for (String table : tables) {
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM " + table);
                check(rs.next(), "table " + table);
            }

            check(login("amna", "admin"), "valid login is accepted");
            check(!login("amna", "wrong-password"), "wrong password is rejected");

            System.out.println("All tests passed");
            System.exit(0);
        } catch (Throwable t) {
            // headless mode: a database error dialog ends up here
            t.printStackTrace();
            System.exit(1);
        }
    }
}

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ReadEvents {

    public void showEvents() {
        String sql = "SELECT * FROM events";

        try (Connection conn = DbConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("event_id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("event_date") + " | " +
                                rs.getString("location")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

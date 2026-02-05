import java.sql.Connection;
import java.sql.PreparedStatement;

public class EventDAO {

    public void addEvent(String title, String date, String location) {
        String sql =
                "INSERT INTO events(title, event_date, location) VALUES (?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, date);
            ps.setString(3, location);

            ps.executeUpdate();
            System.out.println("Event added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

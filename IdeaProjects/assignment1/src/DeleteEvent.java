import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteEvent {

    public void deleteEvent(int id) {
        String sql =
                "DELETE FROM events WHERE event_id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Event deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

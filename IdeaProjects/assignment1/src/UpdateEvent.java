import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateEvent {

    public void updateLocation(int id, String newLocation) {
        String sql =
                "UPDATE events SET location = ? WHERE event_id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newLocation);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Event updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

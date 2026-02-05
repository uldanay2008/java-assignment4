public class Main {
    public static void main(String[] args) {

        EventDAO dao = new EventDAO();
        ReadEvents read = new ReadEvents();
        UpdateEvent update = new UpdateEvent();
        DeleteEvent delete = new DeleteEvent();

        dao.addEvent("Tech Conference", "20.05.2026", "Astana");
        read.showEvents();

        update.updateLocation(1, "Almaty");
        read.showEvents();

        delete.deleteEvent(1);
        read.showEvents();
    }
}


import java.util.*;
import java.util.stream.Collectors;

class EventManager {

    private List<Event> events = new ArrayList<>();

    // добавление в data pool
    public void addEvent(Event event) {
        events.add(event);
    }

    // поиск
    public Event findByTitle(String title) {
        for (Event e : events) {
            if (e.getTitle().equalsIgnoreCase(title)) {
                return e;
            }
        }
        return null;
    }

    // фильтрация
    public List<Event> filterByLocation(String location) {
        return events.stream()
                .filter(e -> e.getLocation().equalsIgnoreCase(location))
                .collect(Collectors.toList());
    }

    // сортировка
    public List<Event> sortByTitle() {
        return events.stream()
                .sorted(Comparator.comparing(Event::getTitle))
                .collect(Collectors.toList());
    }
}

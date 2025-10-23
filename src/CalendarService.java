import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class CalendarService {

    @Autowired
    private CalendarRepository calendarRepository;

    /**
     * Fetches all calendar events.
     * @return List of CalendarEvent objects.
     */
    @Transactional(readOnly = true)
    public List<CalendarEvent> getAllEvents() {
        return calendarRepository.findAll();
    }

    /**
     * Fetches a calendar event by its id.
     * @param id The id of the event.
     * @return Optional of CalendarEvent.
     */
    @Transactional(readOnly = true)
    public Optional<CalendarEvent> getEventById(Long id) {
        return calendarRepository.findById(id);
    }

    /**
     * Adds a new calendar event.
     * @param event The CalendarEvent object to be added.
     * @return The added CalendarEvent object.
     */
    @Transactional
    public CalendarEvent addEvent(CalendarEvent event) {
        return calendarRepository.save(event);
    }

    /**
     * Updates an existing calendar event.
     * @param id The id of the event to be updated.
     * @param event The updated CalendarEvent object.
     * @return The updated CalendarEvent object.
     */
    @Transactional
    public CalendarEvent updateEvent(Long id, CalendarEvent event) {
        return calendarRepository.findById(id)
                .map(existingEvent -> {
                    existingEvent.setTitle(event.getTitle());
                    existingEvent.setDescription(event.getDescription());
                    existingEvent.setStartDate(event.getStartDate());
                    existingEvent.setEndDate(event.getEndDate());
                    return calendarRepository.save(existingEvent);
                }).orElseThrow(() -> new RuntimeException("Event not found with id: " + id));
    }

    /**
     * Deletes a calendar event by its id.
     * @param id The id of the event to be deleted.
     */
    @Transactional
    public void deleteEvent(Long id) {
        calendarRepository.deleteById(id);
    }
}
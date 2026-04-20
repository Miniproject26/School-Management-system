package com.school;

// A plain data class to represent a school event.
// No inheritance needed here — it's not a User type.
public class Event {

    private String eventId;
    private String title;
    private String date;        // We store date as a String (e.g. "2025-09-15")
    private String description;
    private String organizer;   // Name of the admin who created it

    public Event(String eventId, String title, String date,
                 String description, String organizer) {
        this.eventId     = eventId;
        this.title       = title;
        this.date        = date;
        this.description = description;
        this.organizer   = organizer;
    }

    // Getters
    public String getEventId()     { return eventId; }
    public String getTitle()       { return title; }
    public String getDate()        { return date; }
    public String getDescription() { return description; }
    public String getOrganizer()   { return organizer; }

    @Override
    public String toString() {
        return "  [" + eventId + "] " + title +
                " | Date: " + date +
                " | Organizer: " + organizer;
    }
}
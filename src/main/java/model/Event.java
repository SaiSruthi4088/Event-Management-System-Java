package model;

import java.sql.Date;
import java.sql.Time;

public class Event {

    private String name;
    private String location;
    private Date date;
    private Time time;
    private String description;

    // Empty constructor (IMPORTANT for setters)
    public Event() {}

    // Getters
    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public Date getDate() {
        return date;
    }

    public Time getTime() {
        return time;
    }

    public String getDescription() {
        return description;
    }

    // ✅ SETTERS (THIS FIXES YOUR ERROR)
    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public void setTime(Time time) {
        this.time = time;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

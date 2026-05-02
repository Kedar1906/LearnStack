package src.com.airtribe.learnstack.entity;

public class Course {
    private int id;
    private String name;
    private String description;
    private String durationinWeeks;
    private boolean active;

    public Course(int id, String name, String description, String durationinWeeks, boolean active) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.durationinWeeks = durationinWeeks;
        this.active = active;
    }





     public void setName(String name) {
        this.name = name;
    }

     public void setDescription(String description) {
        this.description = description;
    }

     public void setDurationinWeeks(String durationinWeeks) {
        this.durationinWeeks = durationinWeeks;
    }

     public void setActive(boolean active) {
        this.active = active;
    }

    public int getId() {
        return this.id;
    }

     public String getName() {
        return this.name;
    }

     public String getDescription() {
        return this.description;
    }

     public String getDurationinWeeks() {
        return this.durationinWeeks;
    }

     public boolean getActive() {
        return this.active;
    }

}

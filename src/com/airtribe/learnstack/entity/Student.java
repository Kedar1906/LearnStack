package src.com.airtribe.learnstack.entity;

public class Student extends Person {

    private String email;
    private String batch;
    private boolean active;

    public Student() {
        super();
    }
    //constructor with email
    public Student(int id, String firstName, String lastName, String email, String batch, boolean active) {
        // Call the parent constructor using Super keyword to initialize id, firstName, and lastName
        super(id, firstName, lastName);
        this.email = email;
        this.batch = batch;
        this.active = active;
    }

    // Overloaded constructor without email
     public Student(int id, String firstName, String lastName, String batch, boolean active) {
        super(id, firstName, lastName);
        this.batch = batch;
        this.active = active;
    }

    @Override
    public void getDisplayName() {
        System.out.print("Student ID: " + super.getId()+"||");
        super.getDisplayName(); // Call the parent method to display the name
        System.out.print("Email: " + this.email+"||"+"Batch: " + this.batch+"||"+"Active: "+ this.active);
        System.out.println();

    }

    public int getId() {
        return super.getId();
    }

     public String getEmail() {
        return this.email;
    }

     public String getBatch() {
        return this.batch;
    }

     public boolean isActive() {
        return this.active;
    }

    public void setFirstName(String firstName) {
        super.setFirstName(firstName);
    }

     public void setLastName(String lastName) {
        super.setLastName(lastName);
    }

     public void setEmail(String email) {
        this.email = email;
    }

     public void setBatch(String batch) {
        this.batch = batch;
    }

     public void setActive(boolean active) {
        this.active = active;
    }
}

package src.com.airtribe.learnstack.entity;

public class Person {
    private int id;
    private String firstName;
    private String lastName;

    public Person() {
    }

    public Person(int id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void getDisplayName() {
        System.out.print("First Name: " + this.firstName + "||" +"Last Name: "+ this.lastName+"||");
    }

    public int getId() {
        return this.id;
    }

     public String getFirstName() {
        return this.firstName;
    }

     public String getLastName() {
        return this.lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

     public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}

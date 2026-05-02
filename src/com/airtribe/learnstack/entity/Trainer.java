package src.com.airtribe.learnstack.entity;

public class Trainer extends Person {
    private String email;
    private String expertise;

    public Trainer(int id, String firstName, String lastName, String email, String expertise) {
        super(id, firstName, lastName);
        this.email = email;
        this.expertise = expertise;
    }

    @Override
    public void getDisplayName() {
        System.out.print("Trainer ID: " + super.getId()+"||");
        super.getDisplayName(); // Call the parent method to display the name
        System.out.print("Email: " + this.email+"||"+"Expertise: "+ this.expertise);
        System.out.println();
    }

    public String getEmail() {
        return this.email;
    }

    public String getExpertise() {
        return this.expertise;
    }
}

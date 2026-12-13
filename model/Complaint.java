package model;

public class Complaint {

    public String name;
    public String email;
    public String mobile;
    public String category;
    public String description;

    public Complaint(String name, String email,
                     String mobile, String category,
                     String description) {

        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.category = category;
        this.description = description;
    }
}
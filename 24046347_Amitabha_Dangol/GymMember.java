import java.io.Serializable;

/**
 * Abstract class representing a gym member.
 *
 * @author Amitabha Dangol
 * @version 2/25/2025
 */
public abstract class GymMember implements Serializable
{
    protected int id, attendance = 0;
    protected String name, location, phone, email, gender, DOB, membershipStartDate;
    protected double loyalty = 0;
    protected boolean activeStatus = false;
    
    public GymMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.DOB = DOB;
        this.membershipStartDate = membershipStartDate;
    }
    
    // Getters
    public int getID() { return this.id; }
    public int get_attendance() { return this.attendance; }
    public String get_name() { return this.name; }
    public String get_location() { return this.location; }
    public String get_phone() { return this.phone; }
    public String get_email() { return this.email; }
    public String get_gender() { return this.gender; }
    public String get_DOB() { return this.DOB; }
    public String get_membership_start() { return this.membershipStartDate; }
    public double get_loyalty() { return this.loyalty; }
    public boolean get_activeStatus() { return this.activeStatus; }
    
    // Setters
    public void set_id(int id) { this.id = id; }
    public void set_attendance(int attendance) { this.attendance = attendance; }
    public void set_name(String name) { this.name = name; }
    public void set_location(String location) { this.location = location; }
    public void set_phone(String phone) { this.phone = phone; }
    public void set_email(String email) { this.email = email; }
    public void set_gender(String gender) { this.gender = gender; }
    public void set_DOB(String DOB) { this.DOB = DOB; }
    public void set_membership_start(String membershipStartDate) { this.membershipStartDate = membershipStartDate; }
    public void set_loyalty(double loyalty) { this.loyalty = loyalty; }
    public void set_status(boolean activeStatus) { this.activeStatus = activeStatus; }
    
    public void activateMembership()
    {   
        if (!this.activeStatus)
        {
            this.activeStatus = true;
            System.out.println("Your membership has been activated\nID number = " + this.id);
        }
        else
        {
            System.out.println("Already activated");
        }
    }
    
    public void deactivateMembership()
    {
        if (this.activeStatus)
        {
            this.activeStatus = false;
            System.out.println("Your membership has been deactivated\nID number = " + this.id);
        }
        else
        {
            System.out.println("Already deactivated");
        }
    }
    
    public void resetMember()
    {
        this.activeStatus = false;
        this.attendance = 0;
        this.loyalty = 0;
        System.out.println("Membership has been reset\nID number = " + this.id);
    }
    
    public void display()
    {
        System.out.println("ID = " + this.id);
        System.out.println("Name = " + this.name);
        System.out.println("Location = " + this.location);
        System.out.println("Phone = " + this.phone);
        System.out.println("Email = " + this.email);
        System.out.println("Gender = " + this.gender);
        System.out.println("DOB = " + this.DOB);
        System.out.println("Membership Start = " + this.membershipStartDate);
        System.out.println("Attendance = " + this.attendance);
        System.out.println("Loyalty = " + this.loyalty);
        System.out.println("Active Status = " + this.activeStatus);
    }
     @Override
    public String toString() {
        return "ID: " + id + "\n" +
               "Name: " + name + "\n" +
               "Location: " + location + "\n" +
               "Phone: " + phone + "\n" +
               "Email: " + email + "\n" +
               "Gender: " + gender + "\n" +
               "Date of Birth: " + DOB + "\n" +
               "Membership Start Date: " + membershipStartDate + "\n" +
               "Membership Active: " + (activeStatus ? "Yes" : "No") + "\n" +
               "Attendance: " + attendance + "\n" +
               "Loyalty Points: " + loyalty;
    }

    public abstract void markAttendance();
}
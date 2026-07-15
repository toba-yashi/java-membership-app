import java.io.Serializable;

/**
 * Class representing a regular gym member.
 *
 * @author Amitabha Dangol
 * @version 3/2/2025
 */
public class RegularMember extends GymMember implements Serializable
{
    private final int attendanceLimit = 30;
    private boolean isEligibleForUpgrade = false;
    private String removalReason = "";
    private String referralSource;
    private String plan = "basic";
    private double price = 6500;

    public RegularMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String referralSource) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.referralSource = referralSource;
    }

    @Override
    public void markAttendance() {
        attendance++;
        loyalty = loyalty + 5;
        if (attendance >= attendanceLimit) isEligibleForUpgrade = true;
    }

    public double getPlanPrice(String plan) {
        switch (plan.toLowerCase()) {
            case "basic":
                price = 6500;
                return this.price;
            case "standard":
                price = 12500;
                return this.price;
            case "deluxe":
                price = 18500;
                return this.price;
            default:
                System.out.println("Enter valid value");
                return -1;
        }
    }

    public String upgradePlan(String newPlan) {
        if (!isEligibleForUpgrade) {
            return "Not eligible for upgrade.";
        }
        if (plan.equalsIgnoreCase(newPlan)) {
            return "Already on this plan.";
        }
        double newPrice = getPlanPrice(newPlan);
        if (newPrice == -1) {
            return "Invalid plan selected.";
        }
        plan = newPlan.toLowerCase();
        price = newPrice;
        return "Plan upgraded to " + newPlan + " successfully.";
    }

    public void revertRegularMember(String removalReason) {
        resetMember();
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = removalReason;
    }

    public String getDisplayInfo() {
    StringBuilder sb = new StringBuilder();
    sb.append("=== Regular Member ===\n");
    
    // Explicitly include basic member information
    sb.append("ID: ").append(id).append("\n");
    sb.append("Name: ").append(name).append("\n");
    sb.append("Location: ").append(location).append("\n");
    sb.append("Phone: ").append(phone).append("\n");
    sb.append("Email: ").append(email).append("\n");
    sb.append("Gender: ").append(gender).append("\n");
    sb.append("Date of Birth: ").append(DOB).append("\n");
    sb.append("Membership Start Date: ").append(membershipStartDate).append("\n");
    sb.append("Membership Active: ").append(activeStatus ? "Yes" : "No").append("\n");
    sb.append("Attendance: ").append(attendance).append("\n");
    sb.append("Loyalty Points: ").append(loyalty).append("\n");
    
    // Regular member specific information
    sb.append("Referral Source: ").append(referralSource != null ? referralSource : "N/A").append("\n");
    sb.append("Current Plan: ").append(plan != null ? plan : "N/A").append("\n");
    sb.append("Plan Price: $").append(price).append("\n");
    sb.append("Eligible for Upgrade: ").append(isEligibleForUpgrade ? "Yes" : "No").append("\n");
    if (removalReason != null && !removalReason.isEmpty()) {
        sb.append("Removal Reason: ").append(removalReason).append("\n");
    }
    return sb.toString();
}

@Override
public void display() {
    System.out.println(getDisplayInfo());
}
   
    // Added getter for debugging
    public String getReferralSource() {
        return referralSource;
    }
}
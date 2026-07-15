import java.io.Serializable;

/**
 * Class representing a premium gym member.
 *
 * @author Amitabha Dangol
 * @version 3/6/2025
 */
public class PremiumMember extends GymMember implements Serializable
{
    final double premiumCharge = 50000;
    double paidAmount = 0, discountAmount = 0;
    String personalTrainer;
    boolean isFullPayment = false;
    
    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String personalTrainer)
    {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
    }
    
    @Override
    public void markAttendance()
    {
        attendance++;
        loyalty = loyalty + 10;
    }
    
    public String payDueAmount(double amount) 
    {
        if (isFullPayment) 
        {
            return "Payment is already completed.";
        }
        if (paidAmount + amount > premiumCharge) 
        {
            return "Amount exceeds total charge.";
        }
        paidAmount = paidAmount + amount;
        isFullPayment = paidAmount == premiumCharge;
        return "Payment successful. Remaining amount: " + (premiumCharge - paidAmount);
    }
    
    public void calculateDiscount() 
    {
        if (isFullPayment) 
        {
            discountAmount = premiumCharge * 0.1;
            System.out.println("Discount applied: " + discountAmount);
        }
    }
    
    public void revertPremiumMember() 
    {
        resetMember();
        personalTrainer = "";
        isFullPayment = false;
        paidAmount = 0;
        discountAmount = 0;
    }
    
    @Override
    public void display() 
    {
        super.display();
        System.out.println("Personal Trainer: " + personalTrainer + ", Paid Amount: " + paidAmount + ", Full Payment: " + isFullPayment);
        System.out.println("Remaining Amount: " + (premiumCharge - paidAmount));
        if (isFullPayment) 
        {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }
    @Override
public String toString() {
    return super.toString() + "\n" +
           "Personal Trainer: " + personalTrainer + "\n" +
           "Paid Amount: " + paidAmount + "\n" +
           "Full Payment: " + isFullPayment + "\n" +
           "Remaining Due: " + (premiumCharge - paidAmount) +
           (isFullPayment ? "\nDiscount: " + discountAmount : "");
}

}
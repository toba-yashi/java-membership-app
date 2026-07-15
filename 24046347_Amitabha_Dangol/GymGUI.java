import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;

public class GymGUI extends JFrame 
{
    private ArrayList<GymMember> members = new ArrayList<>();
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);
    private JPanel regularPanel, premiumPanel;
    
    private JTextField idFieldRegular, idFieldPremium, nameField, locationField, phoneField, emailField;
    private JRadioButton maleRadio, femaleRadio;
    private JComboBox<String> dayDOBBox, monthDOBBox, yearDOBBox;
    private JComboBox<String> dayStartBox, monthStartBox, yearStartBox;
    
    private JTextField referralField, regIDActivateField, regIDDeactivateField, regIDAttendanceField;
    private JTextField regIDUpgradeField;
    private JComboBox<String> planBox;
    
    private JTextField trainerField, premIDActivateField, premIDDeactivateField, premIDAttendanceField;
    private JTextField premIDDiscountField, premIDPaymentField, paymentAmountField;
    
    public GymGUI() 
    {
        setTitle("Gym Management System");
        setSize(700, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        createRegularPanel();
        createPremiumPanel();
        
        mainPanel.add(regularPanel, "regular");
        mainPanel.add(premiumPanel, "premium");
        
        cardLayout.show(mainPanel, "regular");
        add(mainPanel);
        
        setLocationRelativeTo(null);
        setVisible(true);
        setResizable(false);
    }
    
    private void createRegularPanel() 
    {
        regularPanel = new JPanel();
        regularPanel.setLayout(null);
        
        JLabel titleLabel = new JLabel("GymGUI");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBounds(0, 5, 700, 20);
        regularPanel.add(titleLabel);
        
        createCommonFormElements(regularPanel, true);
        
        JLabel referralLabel = new JLabel("Referral Source");
        referralLabel.setBounds(325, 125, 100, 25);
        regularPanel.add(referralLabel);
        
        referralField = new JTextField();
        referralField.setBounds(425, 125, 150, 25);
        regularPanel.add(referralField);
        
        JButton addRegularButton = new JButton("Add Regular Member");
        addRegularButton.setBounds(50, 200, 170, 40);
        addRegularButton.addActionListener(e -> addRegularMember());
        regularPanel.add(addRegularButton);
        
        JButton revertRegularButton = new JButton("Revert Regular Member");
        revertRegularButton.setBounds(400, 200, 180, 40);
        revertRegularButton.addActionListener(e -> revertRegularMember());
        regularPanel.add(revertRegularButton);
        
        JLabel activateLabel = new JLabel("Member ID:");
        activateLabel.setBounds(50, 250, 120, 25);
        regularPanel.add(activateLabel);
        
        regIDActivateField = new JTextField();
        regIDActivateField.setBounds(180, 250, 100, 25);
        regularPanel.add(regIDActivateField);
        
        JButton activateButton = new JButton("Activate");
        activateButton.setBounds(350, 250, 90, 40);
        activateButton.addActionListener(e -> activateMembership(regIDActivateField.getText().trim()));
        regularPanel.add(activateButton);
        
        JLabel deactivateLabel = new JLabel("Member ID:");
        deactivateLabel.setBounds(50, 300, 120, 25);
        regularPanel.add(deactivateLabel);
        
        regIDDeactivateField = new JTextField();
        regIDDeactivateField.setBounds(180, 300, 100, 25);
        regularPanel.add(regIDDeactivateField);
        
        JButton deactivateButton = new JButton("Deactivate");
        deactivateButton.setBounds(350, 300, 100, 40);
        deactivateButton.addActionListener(e -> deactivateMembership(regIDDeactivateField.getText().trim()));
        regularPanel.add(deactivateButton);
        
        JLabel attendanceLabel = new JLabel("Member ID:");
        attendanceLabel.setBounds(50, 350, 120, 25);
        regularPanel.add(attendanceLabel);
        
        regIDAttendanceField = new JTextField();
        regIDAttendanceField.setBounds(180, 350, 100, 25);
        regularPanel.add(regIDAttendanceField);
        
        JButton markAttendanceButton = new JButton("Mark Attendance");
        markAttendanceButton.setBounds(350, 350, 130, 40);
        markAttendanceButton.addActionListener(e -> markAttendance(regIDAttendanceField.getText().trim()));
        regularPanel.add(markAttendanceButton);
        
        JButton displayButton = new JButton("Display");
        displayButton.setBounds(500, 350, 80, 40);
        displayButton.addActionListener(e -> displayRegularMembers());
        regularPanel.add(displayButton);
        
        JLabel upgradeLabel = new JLabel("Member ID:");
        upgradeLabel.setBounds(50, 400, 120, 25);
        regularPanel.add(upgradeLabel);
        
        regIDUpgradeField = new JTextField();
        regIDUpgradeField.setBounds(180, 400, 100, 25);
        regularPanel.add(regIDUpgradeField);
        
        String[] plans = {"Basic", "Standard", "Deluxe"};
        planBox = new JComboBox<>(plans);
        planBox.setBounds(350, 400, 130, 25);
        regularPanel.add(planBox);
        
        JButton upgradeButton = new JButton("Upgrade Plan");
        upgradeButton.setBounds(500, 400, 150, 40);
        upgradeButton.addActionListener(e -> upgradePlan());
        regularPanel.add(upgradeButton);
        
        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(500, 300, 80, 40);
        clearButton.addActionListener(e -> clearFields());
        regularPanel.add(clearButton);
        
        JButton saveButton = new JButton("Save to File");
        saveButton.setBounds(50, 500, 130, 40);
        saveButton.addActionListener(e -> saveToFile());
        regularPanel.add(saveButton);
        
        JButton readButton = new JButton("Read from File");
        readButton.setBounds(250, 500, 130, 40);
        readButton.addActionListener(e -> readFromFile());
        regularPanel.add(readButton);
        
        JButton changeToPremiumButton = new JButton("<html>Change to<br>Premium Member</html>");
        changeToPremiumButton.setBounds(450, 500, 150, 40);
        changeToPremiumButton.addActionListener(e -> cardLayout.show(mainPanel, "premium"));
        regularPanel.add(changeToPremiumButton);
    }
    
    private void createPremiumPanel() 
    {
        premiumPanel = new JPanel();
        premiumPanel.setLayout(null);
        
        JLabel titleLabel = new JLabel("GymGUI");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBounds(0, 5, 700, 20);
        premiumPanel.add(titleLabel);
        
        createCommonFormElements(premiumPanel, false);
        
        JLabel trainerLabel = new JLabel("Personal Trainer");
        trainerLabel.setBounds(325, 125, 100, 25);
        premiumPanel.add(trainerLabel);
        
        trainerField = new JTextField();
        trainerField.setBounds(425, 125, 150, 25);
        premiumPanel.add(trainerField);
        
        JButton addPremiumButton = new JButton("Add Premium Member");
        addPremiumButton.setBounds(50, 200, 170, 40);
        addPremiumButton.addActionListener(e -> addPremiumMember());
        premiumPanel.add(addPremiumButton);
        
        JButton revertPremiumButton = new JButton("<html>Revert Premium<br>Member</html>");
        revertPremiumButton.setBounds(450, 200, 130, 40);
        revertPremiumButton.addActionListener(e -> revertPremiumMember());
        premiumPanel.add(revertPremiumButton);
        
        JLabel activateLabel = new JLabel("Member ID:");
        activateLabel.setBounds(50, 250, 120, 25);
        premiumPanel.add(activateLabel);
        
        premIDActivateField = new JTextField();
        premIDActivateField.setBounds(180, 250, 100, 25);
        premiumPanel.add(premIDActivateField);
        
        JButton activateButton = new JButton("Activate");
        activateButton.setBounds(350, 250, 90, 40);
        activateButton.addActionListener(e -> activateMembership(premIDActivateField.getText().trim()));
        premiumPanel.add(activateButton);
        
        JButton deactivateButton = new JButton("Deactivate");
        deactivateButton.setBounds(450, 250, 100, 40);
        deactivateButton.addActionListener(e -> deactivateMembership(premIDActivateField.getText().trim()));
        premiumPanel.add(deactivateButton);
        
        JLabel attendanceLabel = new JLabel("Member ID:");
        attendanceLabel.setBounds(50, 300, 120, 25);
        premiumPanel.add(attendanceLabel);
        
        premIDAttendanceField = new JTextField();
        premIDAttendanceField.setBounds(180, 300, 100, 25);
        premiumPanel.add(premIDAttendanceField);
        
        JButton markAttendanceButton = new JButton("Mark Attendance");
        markAttendanceButton.setBounds(350, 300, 130, 40);
        markAttendanceButton.addActionListener(e -> markAttendance(premIDAttendanceField.getText().trim()));
        premiumPanel.add(markAttendanceButton);
        
        JButton displayButton = new JButton("Display");
        displayButton.setBounds(500, 300, 80, 40);
        displayButton.addActionListener(e -> displayPremiumMembers());
        premiumPanel.add(displayButton);
        
        JLabel discountLabel = new JLabel("Member ID:");
        discountLabel.setBounds(50, 350, 120, 25);
        premiumPanel.add(discountLabel);
        
        premIDDiscountField = new JTextField();
        premIDDiscountField.setBounds(180, 350, 100, 25);
        premiumPanel.add(premIDDiscountField);
        
        JButton calculateDiscountButton = new JButton("<html>Calculate<br>Discount</html>");
        calculateDiscountButton.setBounds(350, 350, 130, 40);
        calculateDiscountButton.addActionListener(e -> calculateDiscount());
        premiumPanel.add(calculateDiscountButton);
        
        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(500, 350, 80, 40);
        clearButton.addActionListener(e -> clearFields());
        premiumPanel.add(clearButton);
        
        JLabel paymentLabel = new JLabel("Member ID:");
        paymentLabel.setBounds(50, 400, 120, 25);
        premiumPanel.add(paymentLabel);
        
        premIDPaymentField = new JTextField();
        premIDPaymentField.setBounds(180, 400, 100, 25);
        premiumPanel.add(premIDPaymentField);
        
        paymentAmountField = new JTextField();
        paymentAmountField.setBounds(350, 400, 100, 25);
        premiumPanel.add(paymentAmountField);
        
        JLabel amountLabel = new JLabel("Amount");
        amountLabel.setBounds(300, 400, 50, 25);
        premiumPanel.add(amountLabel);
        
        JButton payDueButton = new JButton("<html>Pay Due<br>Amount</html>");
        payDueButton.setBounds(500, 400, 80, 40);
        payDueButton.addActionListener(e -> payDueAmount());
        premiumPanel.add(payDueButton);
        
        JButton saveButton = new JButton("Save to File");
        saveButton.setBounds(50, 500, 130, 40);
        saveButton.addActionListener(e -> saveToFile());
        premiumPanel.add(saveButton);
        
        JButton readButton = new JButton("Read from File");
        readButton.setBounds(250, 500, 130, 40);
        readButton.addActionListener(e -> readFromFile());
        premiumPanel.add(readButton);
        
        JButton changeToRegularButton = new JButton("<html>Change to<br>Regular Member</html>");
        changeToRegularButton.setBounds(450, 500, 130, 40);
        changeToRegularButton.addActionListener(e -> cardLayout.show(mainPanel, "regular"));
        premiumPanel.add(changeToRegularButton);
    }
    
    private void createCommonFormElements(JPanel panel, boolean isRegular) 
    {
        JLabel idLabel = new JLabel("ID");
        idLabel.setBounds(25, 45, 30, 25);
        panel.add(idLabel);
        
        if (isRegular) {
            idFieldRegular = new JTextField();
            idFieldRegular.setBounds(50, 45, 100, 25);
            /*idFieldRegular.getDocument().addDocumentListener(new DocumentListener() {
                public void insertUpdate(DocumentEvent e) {
                    System.out.println("idFieldRegular updated: '" + idFieldRegular.getText() + "'");
                }
                public void removeUpdate(DocumentEvent e) {
                    System.out.println("idFieldRegular updated: '" + idFieldRegular.getText() + "'");
                }
                public void changedUpdate(DocumentEvent e) {
                    System.out.println("idFieldRegular updated: '" + idFieldRegular.getText() + "'");
                }
            });*/
            panel.add(idFieldRegular);
        } else {
            idFieldPremium = new JTextField();
            idFieldPremium.setBounds(50, 45, 100, 25);
            /*idFieldPremium.getDocument().addDocumentListener(new DocumentListener() {
                public void insertUpdate(DocumentEvent e) {
                    System.out.println("idFieldPremium updated: '" + idFieldPremium.getText() + "'");
                }
                public void removeUpdate(DocumentEvent e) {
                    System.out.println("idFieldPremium updated: '" + idFieldPremium.getText() + "'");
                }
                public void changedUpdate(DocumentEvent e) {
                    System.out.println("idFieldPremium updated: '" + idFieldPremium.getText() + "'");
                }
            });*/
            
            //added for debugging
            panel.add(idFieldPremium);
        }
        
        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(325, 45, 40, 25);
        panel.add(nameLabel);
        
        nameField = new JTextField();
        nameField.setBounds(425, 45, 150, 25);
        panel.add(nameField);
        
        JLabel locationLabel = new JLabel("Location");
        locationLabel.setBounds(25, 85, 70, 25);
        panel.add(locationLabel);
        
        locationField = new JTextField();
        locationField.setBounds(100, 85, 150, 25);
        panel.add(locationField);
        
        JLabel phoneLabel = new JLabel("Phone");
        phoneLabel.setBounds(325, 85, 50, 25);
        panel.add(phoneLabel);
        
        phoneField = new JTextField();
        phoneField.setBounds(425, 85, 150, 25);
        panel.add(phoneField);
        
        JLabel emailLabel = new JLabel("Email");
        emailLabel.setBounds(25, 125, 40, 25);
        panel.add(emailLabel);
        
        emailField = new JTextField();
        emailField.setBounds(100, 125, 150, 25);
        panel.add(emailField);
        
        JLabel genderLabel = new JLabel("Gender");
        genderLabel.setBounds(325, 105, 50, 25);
        panel.add(genderLabel);
        
        maleRadio = new JRadioButton("Male");
        maleRadio.setBounds(375, 105, 60, 25);
        panel.add(maleRadio);
        
        femaleRadio = new JRadioButton("Female");
        femaleRadio.setBounds(435, 105, 70, 25);
        panel.add(femaleRadio);
        
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        maleRadio.setSelected(true);
        
        JLabel dobLabel = new JLabel("DOB");
        dobLabel.setBounds(25, 165, 40, 25);
        panel.add(dobLabel);
        
        String[] days = new String[31];
        for (int i = 1; i <= 31; i++) 
        {
            days[i-1] = String.valueOf(i);
        }
        
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        
        String[] years = new String[100];
        int currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
        for (int i = 0; i < 100; i++) 
        {
            years[i] = String.valueOf(currentYear - i);
        }
        
        dayDOBBox = new JComboBox<>(days);
        dayDOBBox.setBounds(70, 165, 50, 25);
        panel.add(dayDOBBox);
        
        monthDOBBox = new JComboBox<>(months);
        monthDOBBox.setBounds(125, 165, 70, 25);
        panel.add(monthDOBBox);
        
        yearDOBBox = new JComboBox<>(years);
        yearDOBBox.setBounds(200, 165, 70, 25);
        panel.add(yearDOBBox);
        
        JLabel startDateLabel = new JLabel("Membership Start Date");
        startDateLabel.setBounds(300, 165, 150, 25);
        panel.add(startDateLabel);
        
        dayStartBox = new JComboBox<>(days);
        dayStartBox.setBounds(450, 165, 50, 25);
        panel.add(dayStartBox);
        
        monthStartBox = new JComboBox<>(months);
        monthStartBox.setBounds(505, 165, 70, 25);
        panel.add(monthStartBox);
        
        yearStartBox = new JComboBox<>(years);
        yearStartBox.setBounds(580, 165, 70, 25);
        panel.add(yearStartBox);
        
        dayDOBBox.setSelectedIndex(0);
    monthDOBBox.setSelectedIndex(0);
    yearDOBBox.setSelectedIndex(0);
    dayStartBox.setSelectedIndex(0);
    monthStartBox.setSelectedIndex(0);
    yearStartBox.setSelectedIndex(0);

    }
    
    private void addRegularMember() {
    try {
        // First, validate all inputs
        /*if (!validateRegularInputs()) {
            return;
        }*/

        int id = Integer.parseInt(idFieldRegular.getText().trim());
        
        // Check for duplicate ID
        if (findMemberById(id) != null) {
            JOptionPane.showMessageDialog(this, 
                "A member with this ID already exists!", 
                "Duplicate ID", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String name = nameField.getText().trim();
        String location = locationField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String gender = maleRadio.isSelected() ? "Male" : "Female";
        
        String dob = dayDOBBox.getSelectedItem() + "-" + 
                  monthDOBBox.getSelectedItem() + "-" + 
                  yearDOBBox.getSelectedItem();
        
        String membershipStartDate = dayStartBox.getSelectedItem() + "-" +
                       monthStartBox.getSelectedItem() + "-" +
                       yearStartBox.getSelectedItem();
        
        String referral = referralField.getText().trim();

        // Debugging - print values before creating member
        /*
        System.out.println("Creating Regular Member with: ");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Gender: " + gender);
        System.out.println("DOB: " + dob);
        System.out.println("Start Date: " + membershipStartDate);
        System.out.println("Referral: " + referral);
        */

        // Create and add the new member
        RegularMember member = new RegularMember(id, name, location, phone, email, gender, dob, membershipStartDate, referral);
        members.add(member);
        
        JOptionPane.showMessageDialog(this, "Regular Member Added Successfully!");
        clearFields();
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, 
            "Please enter a valid ID (numeric values only)!", 
            "Input Error", 
            JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, 
            "Error: " + e.getMessage(), 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
}
    
    private void addPremiumMember() {
    try {
        // Validate inputs first
        if (!validatePremiumInputs()) {
            return;
        }
        
        int id = Integer.parseInt(idFieldPremium.getText().trim());
        
        if (findMemberById(id) != null) {
            JOptionPane.showMessageDialog(this, 
                "A member with this ID already exists!", 
                "Duplicate ID", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String name = nameField.getText().trim();
        String location = locationField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String gender = maleRadio.isSelected() ? "Male" : "Female";
        
        String DOB = dayDOBBox.getSelectedItem() + "-" + 
                     monthDOBBox.getSelectedItem() + "-" + 
                     yearDOBBox.getSelectedItem();
                     
        String membershipStartDate = dayStartBox.getSelectedItem() + "-" + 
                          monthStartBox.getSelectedItem() + "-" + 
                          yearStartBox.getSelectedItem();
                          
        String trainer = trainerField.getText().trim();
        
        PremiumMember member = new PremiumMember(id, name, location, phone, email, gender, DOB, membershipStartDate, trainer);
        members.add(member);
        
        JOptionPane.showMessageDialog(this, "Premium Member Added Successfully!");
        clearFields();
    }
    catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, 
            "Please enter a valid ID (numeric values only)!", 
            "Input Error", 
            JOptionPane.ERROR_MESSAGE);
    }
    catch (Exception e) {
        JOptionPane.showMessageDialog(this, 
            "Error: " + e.getMessage(), 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
}

    
    // Add the validateRegularInputs method that was missing
/*private boolean validateRegularInputs() {
    StringBuilder errors = new StringBuilder();

    // Check ID field
    if (idFieldRegular.getText().trim().isEmpty()) {
        errors.append("- Please enter an ID!\n");
    } else {
        try {
            Integer.parseInt(idFieldRegular.getText().trim());
        } catch (NumberFormatException e) {
            errors.append("- ID must be a valid number!\n");
        }
    }
    
    // Check name field
    if (nameField.getText().trim().isEmpty()) {
        errors.append("- Please enter a name!\n");
    }
    
    // Check location field
    if (locationField.getText().trim().isEmpty()) {
        errors.append("- Please enter a location!\n");
    }
    
    // Check phone field
    if (phoneField.getText().trim().isEmpty()) {
        errors.append("- Please enter a phone number!\n");
    }
    
    // Check email field
    if (emailField.getText().trim().isEmpty()) {
        errors.append("- Please enter an email!\n");
    }
    
    // We don't need to check gender selection since there's a default selection
    
    // For ComboBoxes, they should have default selections, but let's check anyway
    if (dayDOBBox.getSelectedIndex() == -1) {
        errors.append("- Please select a day of birth!\n");
    }
    if (monthDOBBox.getSelectedIndex() == -1) {
        errors.append("- Please select a month of birth!\n");
    }
    if (yearDOBBox.getSelectedIndex() == -1) {
        errors.append("- Please select a year of birth!\n");
    }
    
    if (dayStartBox.getSelectedIndex() == -1) {
        errors.append("- Please select a membership start day!\n");
    }
    if (monthStartBox.getSelectedIndex() == -1) {
        errors.append("- Please select a membership start month!\n");
    }
    if (yearStartBox.getSelectedIndex() == -1) {
        errors.append("- Please select a membership start year!\n");
    }
    
    // Check referral field
    if (referralField.getText().trim().isEmpty()) {
        errors.append("- Please enter a referral source!\n");
    }

    if (errors.length() > 0) {
        JOptionPane.showMessageDialog(this, errors.toString(), "Missing or Invalid Fields", JOptionPane.WARNING_MESSAGE);
        return false;
    }
    return true;
}*/
    
    // Fix: Dedicated validation method for premium members
    private boolean validatePremiumInputs() {
    StringBuilder errors = new StringBuilder();
    
    // Check ID field
    if (idFieldPremium.getText().trim().isEmpty()) {
        errors.append("- Please enter an ID!\n");
    } else {
        try {
            Integer.parseInt(idFieldPremium.getText().trim());
        } catch (NumberFormatException e) {
            errors.append("- ID must be a valid number!\n");
        }
    }
    
    // Check name field
    if (nameField.getText().trim().isEmpty()) {
        errors.append("- Please enter a name!\n");
    }
    
    // Check location field
    if (locationField.getText().trim().isEmpty()) {
        errors.append("- Please enter a location!\n");
    }
    
    // Check phone field
    if (phoneField.getText().trim().isEmpty()) {
        errors.append("- Please enter a phone number!\n");
    }
    
    // Check email field
    if (emailField.getText().trim().isEmpty()) {
        errors.append("- Please enter an email!\n");
    }
    
    // Check gender selection
    if (!maleRadio.isSelected() && !femaleRadio.isSelected()) {
        errors.append("- Please select a gender!\n");
    }
    
    // Check DOB selections
    if (dayDOBBox.getSelectedIndex() == -1) {
        errors.append("- Please select a day of birth!\n");
    }
    if (monthDOBBox.getSelectedIndex() == -1) {
        errors.append("- Please select a month of birth!\n");
    }
    if (yearDOBBox.getSelectedIndex() == -1) {
        errors.append("- Please select a year of birth!\n");
    }
    
    // Check membership start date selections
    if (dayStartBox.getSelectedIndex() == -1) {
        errors.append("- Please select a membership start day!\n");
    }
    if (monthStartBox.getSelectedIndex() == -1) {
        errors.append("- Please select a membership start month!\n");
    }
    if (yearStartBox.getSelectedIndex() == -1) {
        errors.append("- Please select a membership start year!\n");
    }
    
    // Check trainer field
    if (trainerField.getText().trim().isEmpty()) {
        errors.append("- Please enter a personal trainer!\n");
    }

    if (errors.length() > 0) {
        JOptionPane.showMessageDialog(this, errors.toString(), "Missing or Invalid Fields", JOptionPane.WARNING_MESSAGE);
        return false;
    }
    return true;
}
    // made 2 validateInputs() methods one for regular and one for premium
    
    private void activateMembership(String idText) 
    {
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a Member ID!", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try 
        {
            int id = Integer.parseInt(idText);
            GymMember member = findMemberById(id);
            
            if (member != null) 
            {
                member.activateMembership();
                JOptionPane.showMessageDialog(this, "Membership Activated!");
            }
            else 
            {
                JOptionPane.showMessageDialog(this, 
                    "Member not found with ID: " + id, 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
        catch (NumberFormatException e) 
        {
            JOptionPane.showMessageDialog(this, 
                "Please enter a valid ID (numeric values only)!", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deactivateMembership(String idText) 
    {
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a Member ID!", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try 
        {
            int id = Integer.parseInt(idText);
            GymMember member = findMemberById(id);
            
            if (member != null) 
            {
                member.deactivateMembership();
                JOptionPane.showMessageDialog(this, "Membership Deactivated!");
            }
            else 
            {
                JOptionPane.showMessageDialog(this, 
                    "Member not found with ID: " + id, 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
        catch (NumberFormatException e) 
        {
            JOptionPane.showMessageDialog(this, 
                "Please enter a valid ID (numeric values only)!", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void markAttendance(String idText) 
    {
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a Member ID!", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try 
        {
            int id = Integer.parseInt(idText);
            GymMember member = findMemberById(id);
            
            if (member != null) 
            {
                member.markAttendance();
                JOptionPane.showMessageDialog(this, "Attendance Marked Successfully!");
            }
            else 
            {
                JOptionPane.showMessageDialog(this, 
                    "Member not found with ID: " + id, 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
        catch (NumberFormatException e) 
        {
            JOptionPane.showMessageDialog(this, 
                "Please enter a valid ID (numeric values only)!", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void displayRegularMembers() {
    StringBuilder display = new StringBuilder();
    boolean found = false;

    for (GymMember member : members) {
        if (member instanceof RegularMember) {
            found = true;
            RegularMember rm = (RegularMember) member;
            
            // For debugging
            System.out.println("Found Regular Member with ID: " + rm.getID());
            System.out.println("Name: " + rm.get_name());
            System.out.println("Location: " + rm.get_location());
            System.out.println("Email: " + rm.get_email());
            System.out.println("Phone: " + rm.get_phone());
            System.out.println("Referral Source: " + rm.getReferralSource());
            
            // Use the member's getDisplayInfo method which includes all fields
            display.append(rm.getDisplayInfo()).append("\n\n");
        }
    }

    if (!found) {
        JOptionPane.showMessageDialog(this, "No regular members to display!", "Info", JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    JTextArea textArea = new JTextArea(display.toString());
    textArea.setEditable(false);
    JScrollPane scrollPane = new JScrollPane(textArea);
    scrollPane.setPreferredSize(new Dimension(600, 500));
    JOptionPane.showMessageDialog(this, scrollPane, "Regular Member Details", JOptionPane.INFORMATION_MESSAGE);
}


private void displayPremiumMembers() {
    StringBuilder display = new StringBuilder();
    boolean found = false;

    for (GymMember member : members) {
        if (member instanceof PremiumMember) {
            found = true;
            PremiumMember pm = (PremiumMember) member;
            display.append("=== Premium Member ===\n");
            display.append(pm.toString()).append("\n\n");
        }
    }

    if (!found) {
        JOptionPane.showMessageDialog(this, "No premium members to display!", "Info", JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    JTextArea textArea = new JTextArea(display.toString());
    textArea.setEditable(false);
    JScrollPane scrollPane = new JScrollPane(textArea);
    scrollPane.setPreferredSize(new Dimension(600, 500));
    JOptionPane.showMessageDialog(this, scrollPane, "Premium Member Details", JOptionPane.INFORMATION_MESSAGE);
}

    
    private void upgradePlan() 
    {
        String idText = regIDUpgradeField.getText().trim();
        
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a Member ID!", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try 
        {
            int id = Integer.parseInt(idText);
            GymMember member = findMemberById(id);
            
            if (member != null && member instanceof RegularMember) 
            {
                RegularMember regMember = (RegularMember) member;
                String newPlan = planBox.getSelectedItem().toString().toLowerCase();
                
                String result = regMember.upgradePlan(newPlan);
                JOptionPane.showMessageDialog(this, result);
            }
            else if (member != null) 
            {
                JOptionPane.showMessageDialog(this, 
                    "This functionality is only available for Regular Members!", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
            else 
            {
                JOptionPane.showMessageDialog(this, 
                    "Member not found with ID: " + id, 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } 
        catch (NumberFormatException e) 
        {
            JOptionPane.showMessageDialog(this, 
                "Please enter a valid ID (numeric values only)!", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void revertRegularMember() 
    {
        try 
        {
            int id = Integer.parseInt(regIDAttendanceField.getText());
            GymMember member = findMemberById(id);
            
            if (member != null && member instanceof RegularMember)
            {
                RegularMember regMember = (RegularMember) member;
                String reason = JOptionPane.showInputDialog(this, "Enter removal reason:");
                
                if (reason != null && !reason.trim().isEmpty()) 
                {
                    regMember.revertRegularMember(reason);
                    JOptionPane.showMessageDialog(this, "Member reverted successfully!");
                }
            } 
            else 
            {
                JOptionPane.showMessageDialog(this, "Member not found or not a Regular Member!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } 
        catch (NumberFormatException e) 
        {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void revertPremiumMember() 
    {
        try 
        {
            int id = Integer.parseInt(premIDAttendanceField.getText());
            GymMember member = findMemberById(id);
            
            if (member != null && member instanceof PremiumMember) 
            {
                PremiumMember premMember = (PremiumMember) member;
                premMember.revertPremiumMember();
                JOptionPane.showMessageDialog(this, "Member reverted successfully!");
            } 
            else 
            {
                JOptionPane.showMessageDialog(this, "Member not found or not a Premium Member!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } 
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void calculateDiscount()
    {
        try
        {
            int id = Integer.parseInt(premIDDiscountField.getText());
            GymMember member = findMemberById(id);
            
            if (member != null && member instanceof PremiumMember)
            {
                PremiumMember premMember = (PremiumMember) member;
                premMember.calculateDiscount();
                JOptionPane.showMessageDialog(this, "Discount calculated!");
            } 
            else
            {
                JOptionPane.showMessageDialog(this, "Member not found or not a Premium Member!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } 
        catch (NumberFormatException e) 
        {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void payDueAmount() 
    {
        try 
        {
            int id = Integer.parseInt(premIDPaymentField.getText());
            double amount = Double.parseDouble(paymentAmountField.getText());
            
            GymMember member = findMemberById(id);
            
            if (member != null && member instanceof PremiumMember) 
            {
                PremiumMember premMember = (PremiumMember) member;
                String result = premMember.payDueAmount(amount);
                JOptionPane.showMessageDialog(this, result);
            } 
            else 
            {
                JOptionPane.showMessageDialog(this, "Member not found or not a Premium Member!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } 
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for ID and amount!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearFields() 
    {
        //System.out.println("ClearFields called from: " + Thread.currentThread().getStackTrace()[2]);  Debug
        if (regularPanel.isVisible()) {
            idFieldRegular.setText("");
            referralField.setText("");
            regIDActivateField.setText("");
            regIDDeactivateField.setText("");
            regIDAttendanceField.setText("");
            regIDUpgradeField.setText("");
        } else {
            idFieldPremium.setText("");
            trainerField.setText("");
            premIDActivateField.setText("");
            premIDAttendanceField.setText("");
            premIDDiscountField.setText("");
            premIDPaymentField.setText("");
            paymentAmountField.setText("");
        }
        
        nameField.setText("");
        locationField.setText("");
        phoneField.setText("");
        emailField.setText("");
        maleRadio.setSelected(true);
        dayDOBBox.setSelectedIndex(0);
        monthDOBBox.setSelectedIndex(0);
        yearDOBBox.setSelectedIndex(0);
        dayStartBox.setSelectedIndex(0);
        monthStartBox.setSelectedIndex(0);
        yearStartBox.setSelectedIndex(0);
    }
    
    private void saveToFile() 
    {
        try
        {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showSaveDialog(this);
            
            if (result == JFileChooser.APPROVE_OPTION) 
            {
                File file = fileChooser.getSelectedFile();
                FileOutputStream fos = new FileOutputStream(file);
                ObjectOutputStream oos = new ObjectOutputStream(fos);
                
                oos.writeObject(members);
                
                oos.close();
                fos.close();
                
                JOptionPane.showMessageDialog(this, "Members saved to file successfully!");
            }
        } 
        catch (IOException e) 
        {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @SuppressWarnings("unchecked")
    private void readFromFile()
    {
        try
        {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(this);
            
            if (result == JFileChooser.APPROVE_OPTION) 
            {
                File file = fileChooser.getSelectedFile();
                FileInputStream fis = new FileInputStream(file);
                ObjectInputStream ois = new ObjectInputStream(fis);
                
                members = (ArrayList<GymMember>) ois.readObject();
                
                ois.close();
                fis.close();
                
                JOptionPane.showMessageDialog(this, "Members loaded from file successfully!");
            }
        } 
        catch (IOException | ClassNotFoundException e) 
        {
            JOptionPane.showMessageDialog(this, "Error reading file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private GymMember findMemberById(int id) 
    {
        for (GymMember member : members) 
        {
            if (member.getID() == id) 
            {
                return member;
            }
        }
        return null;
    }
    
    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(() -> 
        {
            new GymGUI();
        });
    }
}
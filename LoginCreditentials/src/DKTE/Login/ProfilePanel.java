package DKTE.Login;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProfilePanel extends JPanel {

    private int studentId;
    private JTextField tfFirstName, tfMiddleName, tfLastName, tfEmail, tfAddress, tfPhone, tfDateOfBirth;
    private JTextField tf10thPercent, tf12thPercent, tfInstituteName, tfCourse, tfYear, tfCurrentCGPA;
    private JTextArea taAchievements, taCertificatesDisplay, taProjects;
    private JButton btnUpload, btnSave;
    private JComboBox<String> cbGender;
    private boolean editable = true;
    
    // Reference to parent for button state management
    private HomePage homePage;

    public ProfilePanel(int studentId, HomePage homePage) {
        this.studentId = studentId;
        this.homePage = homePage;
        initializeUI();
        loadProfileData(); // Load existing profile data if any
    }

    private void initializeUI() {
        setLayout(new BorderLayout(24, 24));
        setBorder(new EmptyBorder(22, 22, 22, 22));
        setBackground(new Color(250, 252, 255));

        JScrollPane scrollPane = new JScrollPane(createMainContentPanel(),
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(15);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        add(scrollPane, BorderLayout.CENTER);

        setEditable(false); // Initially not editable
    }

    private JLabel sectionHeader(String title, Color bg) {
        JLabel label = new JLabel("  " + title);
        label.setFont(new Font("Segoe UI Semibold", Font.BOLD, 17));
        label.setOpaque(true);
        label.setBackground(bg);
        label.setBorder(new CompoundBorder(
                new MatteBorder(0, 0, 2, 0, bg.darker()),
                new EmptyBorder(7, 5, 7, 5)
        ));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JPanel createMainContentPanel() {
        JPanel formContentPanel = new JPanel();
        formContentPanel.setLayout(new BoxLayout(formContentPanel, BoxLayout.Y_AXIS));
        formContentPanel.setOpaque(false);

        formContentPanel.add(sectionHeader("Personal Details", new Color(135, 206, 250)));
        formContentPanel.add(createPersonalDetailsPanel());
        formContentPanel.add(Box.createVerticalStrut(18));

        formContentPanel.add(sectionHeader("Educational Details", new Color(186, 238, 180)));
        formContentPanel.add(createEducationalDetailsPanel());
        formContentPanel.add(Box.createVerticalStrut(18));

        formContentPanel.add(sectionHeader("Projects", new Color(255, 182, 193)));
        formContentPanel.add(createProjectsPanel());
        formContentPanel.add(Box.createVerticalStrut(18));

        formContentPanel.add(sectionHeader("Achievements & Certificates", new Color(254, 232, 180)));
        formContentPanel.add(createAchievementsPanel());
        formContentPanel.add(Box.createVerticalStrut(20));

        btnSave = new JButton("Save Profile");
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnSave.setForeground(Color.WHITE);
        btnSave.setBackground(new Color(30, 144, 255));
        btnSave.setFocusable(false);
        btnSave.setBorder(new RoundBorder(18));
        btnSave.addActionListener(e -> saveProfile());

        JPanel savePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        savePanel.setOpaque(false);
        savePanel.add(btnSave);
        formContentPanel.add(savePanel);

        return formContentPanel;
    }

    private JPanel createPersonalDetailsPanel() {
        JPanel panel = createSectionPanel(new Color(180, 220, 250));

        JPanel namePanel = new RowPanel();
        namePanel.add(createFieldLabel("Full Name:"));
        tfFirstName = styledField(12);
        tfMiddleName = styledField(12);
        tfLastName = styledField(12);
        namePanel.add(tfFirstName);
        namePanel.add(new JLabel("-"));
        namePanel.add(tfMiddleName);
        namePanel.add(new JLabel("-"));
        namePanel.add(tfLastName);

        JPanel contactPanel = new RowPanel();
        contactPanel.add(createFieldLabel("Email:"));
        tfEmail = styledField(25);
        contactPanel.add(tfEmail);
        contactPanel.add(Box.createHorizontalStrut(20));
        contactPanel.add(createFieldLabel("Phone:"));
        tfPhone = styledField(15);
        contactPanel.add(tfPhone);

        JPanel personalInfoPanel = new RowPanel();
        personalInfoPanel.add(createFieldLabel("Date of Birth:"));
        tfDateOfBirth = styledField(12);
        personalInfoPanel.add(tfDateOfBirth);
        personalInfoPanel.add(Box.createHorizontalStrut(20));
        personalInfoPanel.add(createFieldLabel("Gender:"));
        cbGender = new JComboBox<>(new String[]{"Select Gender", "Male", "Female", "Other", "Prefer not to say"});
        cbGender.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cbGender.setBackground(new Color(244, 249, 255));
        cbGender.setBorder(new RoundBorder(9, new Color(210, 210, 220)));
        cbGender.setFocusable(false);
        cbGender.setPreferredSize(new Dimension(140, 28));
        personalInfoPanel.add(cbGender);

        JPanel addressPanel = new RowPanel();
        addressPanel.add(createFieldLabel("Address:"));
        tfAddress = styledField(45);
        addressPanel.add(tfAddress);

        panel.add(namePanel);
        panel.add(contactPanel);
        panel.add(personalInfoPanel);
        panel.add(addressPanel);

        return panel;
    }

    private JPanel createEducationalDetailsPanel() {
        JPanel panel = createSectionPanel(new Color(200, 238, 200));

        JPanel secondaryPanel = new RowPanel();
        secondaryPanel.add(createFieldLabel("10th %:"));
        tf10thPercent = styledField(8);
        secondaryPanel.add(tf10thPercent);
        secondaryPanel.add(Box.createHorizontalStrut(20));
        secondaryPanel.add(createFieldLabel("12th %:"));
        tf12thPercent = styledField(8);
        secondaryPanel.add(tf12thPercent);

        JPanel institutePanel = new RowPanel();
        institutePanel.add(createFieldLabel("Institute:"));
        tfInstituteName = styledField(35);
        institutePanel.add(tfInstituteName);

        JPanel coursePanel = new RowPanel();
        coursePanel.add(createFieldLabel("Course:"));
        tfCourse = styledField(15);
        coursePanel.add(tfCourse);
        coursePanel.add(Box.createHorizontalStrut(15));
        coursePanel.add(createFieldLabel("Year:"));
        tfYear = styledField(8);
        coursePanel.add(tfYear);
        coursePanel.add(Box.createHorizontalStrut(15));
        coursePanel.add(createFieldLabel("CGPA:"));
        tfCurrentCGPA = styledField(8);
        coursePanel.add(tfCurrentCGPA);

        panel.add(secondaryPanel);
        panel.add(institutePanel);
        panel.add(coursePanel);

        return panel;
    }

    private JPanel createProjectsPanel() {
        JPanel panel = createSectionPanel(new Color(255, 200, 200));
        taProjects = styledTextArea(4, 40, new Color(255, 245, 245));
        JLabel label = new JLabel("Projects Completed:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(new Color(60, 60, 60));
        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(new JScrollPane(taProjects));
        return panel;
    }

    private JPanel createAchievementsPanel() {
        JPanel panel = createSectionPanel(new Color(244, 225, 160));

        JPanel uploadPanel = new RowPanel();
        uploadPanel.add(createFieldLabel("Certificates:"));
        taCertificatesDisplay = styledTextArea(1, 25, new Color(255, 255, 245));
        taCertificatesDisplay.setEditable(false);
        btnUpload = new JButton("Choose Files");
        btnUpload.setBackground(new Color(255, 215, 40));
        btnUpload.setBorder(new RoundBorder(11));
        btnUpload.setFocusPainted(false);
        btnUpload.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnUpload.addActionListener(e -> uploadCertificates(taCertificatesDisplay));
        uploadPanel.add(taCertificatesDisplay);
        uploadPanel.add(btnUpload);

        JLabel achLabel = new JLabel("Achievements & Awards:");
        achLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        achLabel.setForeground(new Color(60, 60, 60));
        
        taAchievements = styledTextArea(4, 40, new Color(255, 250, 230));
        
        panel.add(uploadPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(achLabel);
        panel.add(Box.createVerticalStrut(5));
        panel.add(new JScrollPane(taAchievements));

        return panel;
    }

    private JPanel createSectionPanel(Color color) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createCompoundBorder(
                new RoundBorder(15, color),
                new EmptyBorder(18, 18, 18, 18)));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI Semibold", Font.BOLD, 13));
        label.setForeground(new Color(60, 60, 60));
        label.setPreferredSize(new Dimension(110, 25));
        return label;
    }

    private JTextField styledField(int cols) {
        JTextField tf = new JTextField(cols);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBorder(new RoundBorder(9, new Color(210, 210, 220)));
        tf.setBackground(new Color(244, 249, 255));
        tf.setMargin(new Insets(2, 8, 2, 8));
        return tf;
    }

    private JTextArea styledTextArea(int rows, int cols, Color bg) {
        JTextArea ta = new JTextArea(rows, cols);
        ta.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        ta.setBackground(bg);
        ta.setBorder(new RoundBorder(9, new Color(220, 220, 220)));
        ta.setLineWrap(true);
        ta.setWrapStyleWord(true);
        ta.setMargin(new Insets(8, 8, 8, 8));
        return ta;
    }

    public void setEditable(boolean editable) {
        this.editable = editable;
        for (Component comp : getAllComponents(this)) {
            if (comp instanceof JTextField)
                ((JTextField) comp).setEditable(editable);
            else if (comp instanceof JTextArea)
                ((JTextArea) comp).setEditable(editable);
            else if (comp instanceof JComboBox)
                comp.setEnabled(editable);
        }
        btnUpload.setEnabled(editable);
        btnSave.setEnabled(editable);
    }

    private java.util.List<Component> getAllComponents(Container c) {
        Component[] comps = c.getComponents();
        java.util.List<Component> compList = new java.util.ArrayList<>();
        for (Component comp : comps) {
            compList.add(comp);
            if (comp instanceof Container)
                compList.addAll(getAllComponents((Container) comp));
        }
        return compList;
    }

    private void uploadCertificates(JTextArea outputArea) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setMultiSelectionEnabled(true);
        fileChooser.setDialogTitle("Select Certificate Files");
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File[] files = fileChooser.getSelectedFiles();
            StringBuilder sb = new StringBuilder();
            for (File f : files) sb.append(f.getName()).append("; ");
            outputArea.setText(sb.toString().trim());
        }
    }

    private void saveProfile() {
        if (tfFirstName.getText().trim().isEmpty() ||
                tfLastName.getText().trim().isEmpty() ||
                tfEmail.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill all required fields: First Name, Last Name, and Email.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (cbGender.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Please select your gender.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql = "INSERT INTO student_profile(student_id, first_name, middle_name, last_name, email, phone, dob, gender," +
                     "address, tenth_percent, twelfth_percent, institute_name, course, year, current_cgpa, achievements, certificates, projects) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE first_name=?, middle_name=?, last_name=?, email=?, phone=?, dob=?, gender=?," +
                     "address=?, tenth_percent=?, twelfth_percent=?, institute_name=?, course=?, year=?, current_cgpa=?," +
                     "achievements=?, certificates=?, projects=?";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // INSERT values
            pstmt.setInt(1, studentId);
            pstmt.setString(2, tfFirstName.getText().trim());
            pstmt.setString(3, tfMiddleName.getText().trim());
            pstmt.setString(4, tfLastName.getText().trim());
            pstmt.setString(5, tfEmail.getText().trim());
            pstmt.setString(6, tfPhone.getText().trim());
            pstmt.setString(7, tfDateOfBirth.getText().trim());
            pstmt.setString(8, cbGender.getSelectedItem().toString());
            pstmt.setString(9, tfAddress.getText().trim());
            pstmt.setString(10, tf10thPercent.getText().trim());
            pstmt.setString(11, tf12thPercent.getText().trim());
            pstmt.setString(12, tfInstituteName.getText().trim());
            pstmt.setString(13, tfCourse.getText().trim());
            pstmt.setString(14, tfYear.getText().trim());
            pstmt.setString(15, tfCurrentCGPA.getText().trim());
            pstmt.setString(16, taAchievements.getText().trim());
            pstmt.setString(17, taCertificatesDisplay.getText().trim());
            pstmt.setString(18, taProjects.getText().trim());

            // UPDATE values
            pstmt.setString(19, tfFirstName.getText().trim());
            pstmt.setString(20, tfMiddleName.getText().trim());
            pstmt.setString(21, tfLastName.getText().trim());
            pstmt.setString(22, tfEmail.getText().trim());
            pstmt.setString(23, tfPhone.getText().trim());
            pstmt.setString(24, tfDateOfBirth.getText().trim());
            pstmt.setString(25, cbGender.getSelectedItem().toString());
            pstmt.setString(26, tfAddress.getText().trim());
            pstmt.setString(27, tf10thPercent.getText().trim());
            pstmt.setString(28, tf12thPercent.getText().trim());
            pstmt.setString(29, tfInstituteName.getText().trim());
            pstmt.setString(30, tfCourse.getText().trim());
            pstmt.setString(31, tfYear.getText().trim());
            pstmt.setString(32, tfCurrentCGPA.getText().trim());
            pstmt.setString(33, taAchievements.getText().trim());
            pstmt.setString(34, taCertificatesDisplay.getText().trim());
            pstmt.setString(35, taProjects.getText().trim());

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                setEditable(false);
                if (homePage != null) {
                    homePage.onProfileSaved(); // Notify homepage to update button states
                }
                JOptionPane.showMessageDialog(this, "Profile saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving profile: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void deleteProfile() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete your profile?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        String sql = "DELETE FROM student_profile WHERE student_id = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0 || true) { // Always clear fields even if no record found
                clearFields();
                setEditable(false);
                if (homePage != null) {
                    homePage.onProfileDeleted(); // Notify homepage to update button states
                }
                JOptionPane.showMessageDialog(this,
                        "Profile deleted successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error deleting profile: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadProfileData() {
        String sql = "SELECT * FROM student_profile WHERE student_id = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                // Load data into fields
                tfFirstName.setText(rs.getString("first_name"));
                tfMiddleName.setText(rs.getString("middle_name"));
                tfLastName.setText(rs.getString("last_name"));
                tfEmail.setText(rs.getString("email"));
                tfPhone.setText(rs.getString("phone"));
                tfDateOfBirth.setText(rs.getString("dob"));
                setGender(rs.getString("gender"));
                tfAddress.setText(rs.getString("address"));
                tf10thPercent.setText(rs.getString("tenth_percent"));
                tf12thPercent.setText(rs.getString("twelfth_percent"));
                tfInstituteName.setText(rs.getString("institute_name"));
                tfCourse.setText(rs.getString("course"));
                tfYear.setText(rs.getString("year"));
                tfCurrentCGPA.setText(rs.getString("current_cgpa"));
                taAchievements.setText(rs.getString("achievements"));
                taCertificatesDisplay.setText(rs.getString("certificates"));
                taProjects.setText(rs.getString("projects"));
                
                // Notify homepage that profile exists
                if (homePage != null) {
                    homePage.onProfileExists();
                }
            } else {
                // No profile exists, notify homepage
                if (homePage != null) {
                    homePage.onNoProfile();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setGender(String gender) {
        for (int i = 0; i < cbGender.getItemCount(); i++) {
            if (cbGender.getItemAt(i).equals(gender)) {
                cbGender.setSelectedIndex(i);
                break;
            }
        }
    }

    public void clearFields() {
        tfFirstName.setText("");
        tfMiddleName.setText("");
        tfLastName.setText("");
        tfEmail.setText("");
        tfPhone.setText("");
        tfDateOfBirth.setText("");
        tfAddress.setText("");
        tf10thPercent.setText("");
        tf12thPercent.setText("");
        tfInstituteName.setText("");
        tfCourse.setText("");
        tfYear.setText("");
        tfCurrentCGPA.setText("");
        taAchievements.setText("");
        taCertificatesDisplay.setText("");
        taProjects.setText("");
        cbGender.setSelectedIndex(0);
    }

    public void createNewProfile() {
        clearFields();
        setEditable(true);
    }

    static class RowPanel extends JPanel {
        RowPanel() {
            super(new FlowLayout(FlowLayout.LEFT, 10, 5));
            setOpaque(false);
        }
    }

    static class RoundBorder implements Border {
        private int radius;
        private Color color;

        public RoundBorder(int radius) { this(radius, new Color(184, 214, 235)); }
        public RoundBorder(int radius, Color color) { this.radius = radius; this.color = color; }

        public Insets getBorderInsets(Component c) { return new Insets(6, 6, 6, 6); }
        public boolean isBorderOpaque() { return false; }

        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            g.setColor(color);
            g.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
    }
}
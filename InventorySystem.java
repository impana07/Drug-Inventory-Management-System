import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.*;

/* ============ MEDICINE ============ */
class Medicine {
    String name;
    int qty;
    LocalDate expiry;

    Medicine(String n,int q,LocalDate e){
        name=n; qty=q; expiry=e;
    }
}

/* ============ BAR CHART PANEL ============ */
class ProfessionalBarChartPanel extends JPanel {

    int total, expired, low;

    void setValues(int t,int e,int l){
        total=t; expired=e; low=l;
        repaint();
    }

    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2=(Graphics2D)g;

        int height=getHeight();
        int base=height-40;

        int max=Math.max(total,Math.max(expired,low));
        if(max==0) max=1;

        int scale=(height-80)/max;

        int tBar=total*scale;
        int eBar=expired*scale;
        int lBar=low*scale;

        g2.setColor(Color.GRAY);
        g2.drawLine(50,20,50,base);
        g2.drawLine(50,base,350,base);

        g2.setColor(new Color(0,120,215));
        g2.fillRect(100,base-tBar,40,tBar);

        g2.setColor(Color.RED);
        g2.fillRect(170,base-eBar,40,eBar);

        g2.setColor(Color.ORANGE);
        g2.fillRect(240,base-lBar,40,lBar);

        g2.setColor(Color.BLACK);
        g2.drawString("Total",100,base+15);
        g2.drawString("Expired",165,base+15);
        g2.drawString("Low",245,base+15);

        g2.drawString(""+total,105,base-tBar-5);
        g2.drawString(""+expired,175,base-eBar-5);
        g2.drawString(""+low,250,base-lBar-5);

        g2.setFont(new Font("Georgia",Font.BOLD,14));
        g2.setColor(new Color(0,70,140));
        FontMetrics fm = g2.getFontMetrics();
String title = "INVENTORY STATISTICAL REPORT ";
int titleWidth = fm.stringWidth(title);

int centerX = (getWidth() - titleWidth) / 2;
g2.drawString(title, centerX, 22);
    }
}

/* ============ LOGIN ============ */
/* ---------- ROUNDED TEXT FIELD ---------- */
class RoundedTextField extends JTextField {
    public RoundedTextField(int columns) {
        super(columns);
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(10,15,10,15));
        setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }
    protected void paintComponent(Graphics g) {
        Graphics2D g2=(Graphics2D)g;
        g2.setColor(new Color(245,245,245));
        g2.fillRoundRect(0,0,getWidth(),getHeight(),25,25);
        super.paintComponent(g);
    }
    protected void paintBorder(Graphics g) {
        g.setColor(new Color(200,200,200));
        g.drawRoundRect(0,0,getWidth()-1,getHeight()-1,25,25);
    }
}
/* ---------- ROUNDED PASSWORD ---------- */
class RoundedPasswordField extends JPasswordField {
    public RoundedPasswordField(int c){
        super(c);
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(10,15,10,15));
        setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }
    protected void paintComponent(Graphics g){
        Graphics2D g2=(Graphics2D)g;
        g2.setColor(new Color(245,245,245));
        g2.fillRoundRect(0,0,getWidth(),getHeight(),25,25);
        super.paintComponent(g);
    }
    protected void paintBorder(Graphics g){
        g.setColor(new Color(200,200,200));
        g.drawRoundRect(0,0,getWidth()-1,getHeight()-1,25,25);
    }
}

/* ---------- ROUNDED BUTTON ---------- */
class RoundedButton extends JButton {

    public RoundedButton(String text){
        super(text);
        setOpaque(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.BOLD, 14));
        setBackground(new Color(60,90,200));
    }

    protected void paintComponent(Graphics g){
        Graphics2D g2=(Graphics2D)g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground());
        g2.fillRoundRect(0,0,getWidth(),getHeight(),30,30);
        super.paintComponent(g);
    }
}
/* ================= LOGIN FRAME ================= */
/* ---------- ROUNDED PANEL ---------- */
class RoundedPanel extends JPanel {
    private int radius;
    private Color bg;

    public RoundedPanel(int radius, Color bg) {
        this.radius = radius;
        this.bg = bg;
        setOpaque(false);
    }

    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(bg);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(),
                radius, radius);
        super.paintComponent(g);
    }
}
class LoginFrame extends JFrame {

    RoundedTextField user;
    RoundedPasswordField pass;

    LoginFrame(){

        setTitle("Pharmacist Login");
        setSize(950,520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

/* ---------------- LEFT PANEL ---------------- */

        JPanel left=new JPanel();
        left.setBackground(Color.WHITE);
        left.setPreferredSize(new Dimension(400,0));
        left.setLayout(new BoxLayout(left,BoxLayout.Y_AXIS));
        left.setBorder(BorderFactory.createEmptyBorder(50,40,50,40));

        JLabel title=new JLabel("Login");
        title.setFont(new Font("Segoe UI",Font.BOLD,30));

        JLabel sub=new JLabel("Welcome to Pharmacist Platform");
        sub.setForeground(Color.GRAY);

        user=new RoundedTextField(15);
        user.setMaximumSize(new Dimension(300,45));

        pass=new RoundedPasswordField(15);
        pass.setMaximumSize(new Dimension(300,45));

        JLabel forgot=new JLabel("Forgot?");
        forgot.setForeground(new Color(70,90,200));

        RoundedButton login=new RoundedButton("Login");
        login.setMaximumSize(new Dimension(300,45));

        left.add(title);
        left.add(Box.createVerticalStrut(10));
        left.add(sub);
        left.add(Box.createVerticalStrut(35));
        left.add(new JLabel("Username or Email"));
        left.add(user);
        left.add(Box.createVerticalStrut(15));
        left.add(new JLabel("Password"));
        left.add(pass);
        left.add(Box.createVerticalStrut(10));
        left.add(forgot);
        left.add(Box.createVerticalStrut(30));
        left.add(login);

/* ---------------- RIGHT PANEL ---------------- */
JPanel right = new JPanel();
right.setLayout(new BorderLayout());

JPanel textPanel = new JPanel();
textPanel.setOpaque(false);
textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
textPanel.setBorder(BorderFactory.createEmptyBorder(170, 20, 20, 20));

JLabel line1 = new JLabel("'EVERY MEDICINE STORED CORRECTLY");
line1.setForeground(Color.WHITE);
line1.setFont(new Font("Segoe UI", Font.BOLD, 26));
line1.setAlignmentX(Component.CENTER_ALIGNMENT);

JLabel line2 = new JLabel("IS A PROMISE OF HOPE'");
line2.setForeground(Color.WHITE);
line2.setFont(new Font("Segoe UI", Font.BOLD, 26));
line2.setAlignmentX(Component.CENTER_ALIGNMENT);

JLabel line3 = new JLabel("ORGANIZATION – The Foundation of Quality Service");
line3.setForeground(Color.WHITE);
line3.setFont(new Font("Georgia", Font.PLAIN, 18));
line3.setAlignmentX(Component.CENTER_ALIGNMENT);

textPanel.add(line1);
textPanel.add(Box.createVerticalStrut(8));
textPanel.add(line2);
textPanel.add(Box.createVerticalStrut(18));
textPanel.add(line3);
right.add(textPanel, BorderLayout.CENTER);
JLabel systemTitle = new JLabel("DRUG INVENTORY SYSTEM");
systemTitle.setForeground(Color.WHITE);
systemTitle.setFont(new Font("Georgia", Font.BOLD, 32));
systemTitle.setHorizontalAlignment(JLabel.CENTER);
systemTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));

right.add(systemTitle, BorderLayout.SOUTH);
right.setBackground(new Color(90,140,255));
        add(left,BorderLayout.WEST);
        add(right,BorderLayout.CENTER);

/* ---------------- LOGIN ACTION ---------------- */

    login.addActionListener(e -> {
    String username = user.getText().trim();
    String password = String.valueOf(pass.getPassword());

    try {
        if (UserDAO.authenticate(username, password)) {
            new InventorySystem().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid username or password.");
        }
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
                "Login error: " + ex.getMessage());
    }
});
    }
}
/* ============ MAIN SYSTEM ============ */
public class InventorySystem extends JFrame {

    ArrayList<Medicine> list=new ArrayList<>();

    JTextField nameField,qtyField,expField,searchField;
    JTable table;
    DefaultTableModel model;

    JLabel totalLbl,expiredLbl,lowLbl;
    JLabel gTotal, gExpired, gLow;

    ProfessionalBarChartPanel chart=new ProfessionalBarChartPanel();

    public InventorySystem(){

        setTitle("Drug Inventory Management System");
        setSize(1100,650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        Color themeBg = new Color(230,240,255);
getContentPane().setBackground(themeBg);

/* SIDEBAR */
        /* ================= SIDEBAR WITH ROUNDED BOX ================= */

JPanel sidebarWrapper = new JPanel(new GridBagLayout());
sidebarWrapper.setPreferredSize(new Dimension(220,0));
sidebarWrapper.setBackground(new Color(230,240,255)); // sky blue

// Inner rounded sidebar (login blue color)
RoundedPanel sidebar = new RoundedPanel(
        40,
        new Color(90,140,255)   // SAME blue as login right panel
);
sidebar.setPreferredSize(new Dimension(180,520));
sidebar.setLayout(new GridLayout(6,1,10,20));
sidebar.setBorder(BorderFactory.createEmptyBorder(40,15,40,15));

JButton dashBtn=menuBtn("Dashboard");
JButton medBtn=menuBtn("Medicines");
JButton expBtn=menuBtn("Expired");
JButton lowBtn=menuBtn("Low Stock");
JButton repBtn=menuBtn("Reports");
JButton logoutBtn=menuBtn("Logout");

sidebar.add(dashBtn);
sidebar.add(medBtn);
sidebar.add(expBtn);
sidebar.add(lowBtn);
sidebar.add(repBtn);
sidebar.add(logoutBtn);

sidebarWrapper.add(sidebar);
add(sidebarWrapper, BorderLayout.WEST);


/* TOP BAR */
        JPanel top=new JPanel(new BorderLayout());
        top.setBackground(themeBg);
        searchField=new JTextField();
        JButton searchBtn=new JButton("Search");

        top.add(new JLabel(" Search Medicine: "),BorderLayout.WEST);
        top.add(searchField,BorderLayout.CENTER);
        top.add(searchBtn,BorderLayout.EAST);
        add(top,BorderLayout.NORTH);

/* CENTER */
        JPanel center=new JPanel(new BorderLayout(8,8));
        center.setBackground(themeBg);
        center.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JPanel stats=new JPanel(new FlowLayout(FlowLayout.LEFT));
        stats.setBackground(themeBg);
        totalLbl=new JLabel("TOTAL: 0");
        expiredLbl=new JLabel("EXPIRED: 0");
        lowLbl=new JLabel("LOW STOCK: 0");

        stats.add(totalLbl);
        stats.add(new JLabel("   "));
        stats.add(expiredLbl);
        stats.add(new JLabel("   "));
        stats.add(lowLbl);
        center.add(stats,BorderLayout.NORTH);

/* TABLE */
        model=new DefaultTableModel(
                new String[]{"Name","Quantity","Expiry Date"},0);
        table=new JTable(model);
        table.setRowHeight(25);

        table.setDefaultRenderer(Object.class,
          new DefaultTableCellRenderer(){
            public Component getTableCellRendererComponent(
              JTable t,Object v,boolean s,boolean f,int r,int c){

                Component cell=super.getTableCellRendererComponent(
                        t,v,s,f,r,c);

                Medicine m=find(t.getValueAt(r,0).toString());

                if(!s && m!=null){
                    if(m.expiry.isBefore(LocalDate.now()))
                        cell.setBackground(new Color(255,200,200));
                    else if(m.qty<=5)
                        cell.setBackground(new Color(255,255,200));
                    else
                        cell.setBackground(Color.WHITE);
                }
                return cell;
            }
          });

/* GRAPH CONTAINER */
chart.setPreferredSize(new Dimension(450,260));
chart.setBackground(themeBg);

JPanel graphArea = new JPanel(new BorderLayout());
graphArea.setBackground(themeBg);
graphArea.add(chart,BorderLayout.CENTER);

/* RIGHT SIDE STATS PANEL */
JPanel statsBox = new JPanel(new GridLayout(3,1,15,15));
statsBox.setPreferredSize(new Dimension(140,220));
statsBox.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));
statsBox.setBackground(themeBg);

/* Small Rounded Boxes */
RoundedPanel totalBox = new RoundedPanel(18, new Color(180,210,255));
RoundedPanel expiredBox = new RoundedPanel(18, new Color(255,180,180));
RoundedPanel lowBox = new RoundedPanel(18, new Color(255,230,160));
totalBox.setPreferredSize(new Dimension(120,55));
expiredBox.setPreferredSize(new Dimension(120,55));
lowBox.setPreferredSize(new Dimension(120,55));
totalBox.setLayout(new FlowLayout(FlowLayout.CENTER,8,12));
expiredBox.setLayout(new FlowLayout(FlowLayout.CENTER,8,12));
lowBox.setLayout(new FlowLayout(FlowLayout.CENTER,8,12));

gTotal = new JLabel("TOTAL\n0", JLabel.CENTER);
gExpired = new JLabel("EXPIRED\n0", JLabel.CENTER);
gLow = new JLabel("LOW STOCK\n0", JLabel.CENTER);

Font f = new Font("Segoe UI", Font.BOLD, 13);
gTotal.setFont(f);
gExpired.setFont(f);
gLow.setFont(f);

totalBox.add(gTotal, BorderLayout.CENTER);
expiredBox.add(gExpired, BorderLayout.CENTER);
lowBox.add(gLow, BorderLayout.CENTER);

statsBox.add(totalBox);
statsBox.add(expiredBox);
statsBox.add(lowBox);

graphArea.add(chart, BorderLayout.CENTER);
graphArea.add(statsBox, BorderLayout.EAST);

/* SPLIT */
JSplitPane split=new JSplitPane(
        JSplitPane.VERTICAL_SPLIT,
        new JScrollPane(table),
        graphArea
);
        split.setDividerLocation(350);
        split.setResizeWeight(0.7);

        center.add(split,BorderLayout.CENTER);
        add(center,BorderLayout.CENTER);

/* FORM */
/* ================= RIGHT FORM PANEL ================= */

JPanel form = new JPanel();
form.setPreferredSize(new Dimension(300,0));   // Wider panel
form.setBackground(new Color(230,240,255));    // Light blue
form.setLayout(new GridBagLayout());

form.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(new Color(210,220,235),1),
        " Medicine Details",
        0,0,new Font("Segoe UI",Font.BOLD,16),new Color(20,60,140)
));
form.setBorder(
    BorderFactory.createCompoundBorder(
        form.getBorder(),
        BorderFactory.createEmptyBorder(2,10,10,10)
    )
);
form.setBorder(
    BorderFactory.createCompoundBorder(
        form.getBorder(),
        BorderFactory.createEmptyBorder(2,10,10,10)
    )
);
JLabel quoteLabel = new JLabel("“You can’t manage what you don’t measure.”");
quoteLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
quoteLabel.setForeground(new Color(90,110,150));
quoteLabel.setHorizontalAlignment(JLabel.CENTER);

GridBagConstraints g = new GridBagConstraints();
g.insets = new Insets(8,20,8,20);
g.fill = GridBagConstraints.HORIZONTAL;

/* ---------- BIG ROUNDED INPUT FIELDS ---------- */

nameField = new RoundedTextField(25);
qtyField  = new RoundedTextField(25);
expField  = new RoundedTextField(25);

Dimension bigField = new Dimension(320,50);
nameField.setPreferredSize(bigField);
qtyField.setPreferredSize(bigField);
expField.setPreferredSize(bigField);
nameField.setText("Enter medicine name");
qtyField.setText("Enter quantity");
expField.setText("yyyy-mm-dd");

/* ---------- BIG BUTTONS ---------- */

RoundedButton addBtn = new RoundedButton("Add");
RoundedButton updBtn = new RoundedButton("Update");
RoundedButton delBtn = new RoundedButton("Delete");

addBtn.setPreferredSize(new Dimension(260,50));
Dimension smallBtn = new Dimension(140,45);
updBtn.setPreferredSize(smallBtn);
delBtn.setPreferredSize(smallBtn);
/* ---------- ROW 1 : ADD ---------- */
/* ---------- ROW 0 : QUOTE ---------- */

g.gridx = 0;
g.gridy = 0;
g.gridwidth = 2;
form.add(quoteLabel, g);
g.insets = new Insets(10,20,10,20);

/* ---------- ROW 1 : ADD ---------- */

g.gridx = 0;
g.gridy = 1;
g.gridwidth = 2;
form.add(addBtn, g);
g.insets = new Insets(12,20,12,20);

/* ---------- NAME ---------- */
g.insets = new Insets(10,20,10,20);
g.gridwidth=1;
g.gridx=0; g.gridy=2;
form.add(new JLabel("Name"),g);

g.gridx=1;
form.add(nameField,g);

/* ---------- QUANTITY ---------- */

g.gridx=0; g.gridy=3;
form.add(new JLabel("Quantity"),g);

g.gridx=1;
form.add(qtyField,g);
g.insets = new Insets(10,20,10,20);

/* ---------- EXPIRY ---------- */

g.gridx=0; g.gridy=4;
form.add(new JLabel("Expiry Date"),g);

g.gridx=1;
form.add(expField,g);
g.insets = new Insets(10,20,13,20);

/* ---------- UPDATE + DELETE ---------- */
g.insets = new Insets(10,20,10,20);
g.gridx=0; g.gridy=5;
form.add(updBtn,g);

g.gridx=1;
form.add(delBtn,g);

/* ---------- ADD PANEL ---------- */

add(form, BorderLayout.EAST);
/* EVENTS */
        addBtn.addActionListener(e->addMedicine());
        updBtn.addActionListener(e->updateMedicine());
        delBtn.addActionListener(e->deleteMedicine());
        searchBtn.addActionListener(e->searchMedicine());

        dashBtn.addActionListener(e->refreshTable());
        medBtn.addActionListener(e->refreshTable());
        expBtn.addActionListener(e->showExpired());
        lowBtn.addActionListener(e->showLowStock());
        repBtn.addActionListener(e->showReport());
        logoutBtn.addActionListener(e->{
            dispose();
            new LoginFrame().setVisible(true);
        });

        loadMedicinesFromDatabase();
        refreshTable();
        checkExpiredSound();
    }

/* METHODS */

    // Load medicine records from MySQL through the DAO.
    void loadMedicinesFromDatabase(){
        try {
            list = MedicineDAO.getAllMedicines();
            System.out.println("Medicines loaded from database: " + list.size());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this,
                "Unable to load medicines from database: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    JButton menuBtn(String t){
    JButton b = new JButton(t);
    b.setBackground(new Color(90,140,255));   // login blue
    b.setForeground(Color.WHITE);
    b.setFocusPainted(false);
    b.setBorderPainted(false);
    b.setFont(new Font("Segoe UI", Font.BOLD, 18));
    return b;
}

    void addMedicine() {
    try {
        String n = nameField.getText().trim();
        int q = Integer.parseInt(qtyField.getText().trim());
        LocalDate d = LocalDate.parse(expField.getText().trim());

        if (n.isEmpty() || q < 0) {
            JOptionPane.showMessageDialog(this, "Enter valid medicine details.");
            return;
        }

        boolean inserted = MedicineDAO.insertMedicine(n, q, d);

        if (inserted) {
            JOptionPane.showMessageDialog(this, "Medicine added successfully!");
            loadMedicinesFromDatabase();
            refreshTable();
        }

    } catch (java.time.format.DateTimeParseException e) {
        JOptionPane.showMessageDialog(this,
                "Enter expiry date in yyyy-mm-dd format.");
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
                "Quantity must be a valid number.");
    } catch (java.sql.SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Database error: " + e.getMessage());
    }
}

    void updateMedicine() {
    try {
        String n = nameField.getText().trim();
        int q = Integer.parseInt(qtyField.getText().trim());
        LocalDate d = LocalDate.parse(expField.getText().trim());

        if (n.isEmpty() || q < 0) {
            JOptionPane.showMessageDialog(this, "Enter valid details.");
            return;
        }

        boolean updated = MedicineDAO.updateMedicine(n, q, d);

        if (updated) {
            JOptionPane.showMessageDialog(this, "Medicine updated successfully!");
            loadMedicinesFromDatabase();
            refreshTable();
        } else {
            JOptionPane.showMessageDialog(this, "Medicine not found!");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage());
    }
}

    void deleteMedicine() {
    String n = nameField.getText().trim();

    if (n.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Enter medicine name.");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete " + n + "?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    try {
        boolean deleted = MedicineDAO.deleteMedicine(n);

        if (deleted) {
            JOptionPane.showMessageDialog(this, "Medicine deleted successfully!");
            loadMedicinesFromDatabase();
            refreshTable();
        } else {
            JOptionPane.showMessageDialog(this, "Medicine not found!");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage());
    }
}

    void searchMedicine(){
        Medicine m=find(searchField.getText());
        if(m!=null){
            JOptionPane.showMessageDialog(this,
                    "Name: "+m.name+
                    "\nStock: "+m.qty+
                    "\nExpiry: "+m.expiry);
        } else {
            JOptionPane.showMessageDialog(this,"Medicine Not Found");
        }
    }

    Medicine find(String name){
        for(Medicine m:list)
            if(m.name.equalsIgnoreCase(name))
                return m;
        return null;
    }

    void refreshTable(){
        model.setRowCount(0);
        int exp=0,low=0;

        for(Medicine m:list){
            model.addRow(new Object[]{m.name,m.qty,m.expiry});
            if(m.expiry.isBefore(LocalDate.now())) exp++;
            if(m.qty<=5) low++;
        }

        totalLbl.setText("Total: "+list.size());
        expiredLbl.setText("Expired: "+exp);
        lowLbl.setText("Low Stock: "+low);
        chart.setValues(list.size(),exp,low);
        chart.revalidate();
        chart.repaint();
        gTotal.setText("TOTAL : " + list.size());
        gExpired.setText("EXPIRED : " + exp);
        gLow.setText("LOW : " + low);
        
    }

    void showExpired(){
        model.setRowCount(0);
        for(Medicine m:list)
            if(m.expiry.isBefore(LocalDate.now()))
                model.addRow(new Object[]{m.name,m.qty,m.expiry});
    }

    void showLowStock(){
        model.setRowCount(0);
        for(Medicine m:list)
            if(m.qty<=5)
                model.addRow(new Object[]{m.name,m.qty,m.expiry});
    }

    void showReport(){
        JOptionPane.showMessageDialog(this,
                totalLbl.getText()+"\n"+
                expiredLbl.getText()+"\n"+
                lowLbl.getText());
    }

    void checkExpiredSound(){
        for(Medicine m:list){
            if(m.expiry.isBefore(LocalDate.now())){
                Toolkit.getDefaultToolkit().beep();
                JOptionPane.showMessageDialog(this,
                        "Warning!\nExpired medicines present!",
                        "Alert",
                        JOptionPane.WARNING_MESSAGE);
                break;
            }
        }
    }
    /* SAMPLE DATA */
    void loadSampleData(){

        list.add(new Medicine("Paracetamol",50,LocalDate.parse("2026-02-10")));
        list.add(new Medicine("Amoxicillin",20,LocalDate.parse("2025-06-15")));
        list.add(new Medicine("Cetirizine",30,LocalDate.parse("2026-08-01")));
        list.add(new Medicine("Aspirin",25,LocalDate.parse("2026-04-05")));
        list.add(new Medicine("Ibuprofen",40,LocalDate.parse("2025-01-12")));
        list.add(new Medicine("Metformin",35,LocalDate.parse("2025-11-20")));
        list.add(new Medicine("Atorvastatin",28,LocalDate.parse("2026-10-10")));
        list.add(new Medicine("Omeprazole",22,LocalDate.parse("2026-05-18")));
        list.add(new Medicine("Salbutamol",4,LocalDate.parse("2026-06-10")));
        list.add(new Medicine("Pantoprazole",2,LocalDate.parse("2026-05-25")));
        list.add(new Medicine("Vitamin C",60,LocalDate.parse("2025-07-22")));
        list.add(new Medicine("Vitamin D",55,LocalDate.parse("2025-09-30")));
        list.add(new Medicine("Insulin",12,LocalDate.parse("2026-04-28")));
        list.add(new Medicine("Calcium",44,LocalDate.parse("2026-03-14")));
        list.add(new Medicine("Clopidogrel",4,LocalDate.parse("2026-08-18")));
        list.add(new Medicine("Antacid",33,LocalDate.parse("2025-06-06")));
        list.add(new Medicine("Dolo 650",70,LocalDate.parse("2026-01-01")));
        list.add(new Medicine("ORS",45,LocalDate.parse("2025-07-11")));
        list.add(new Medicine("Montelukast",26,LocalDate.parse("2026-05-30")));
        list.add(new Medicine("Levocetirizine",32,LocalDate.parse("2025-08-25")));
        list.add(new Medicine("Losartan",5,LocalDate.parse("2026-09-01")));
        list.add(new Medicine("Folic Acid",1,LocalDate.parse("2025-01-05")));
        list.add(new Medicine("Hydroxychloroquine",3,LocalDate.parse("2025-07-15")));
    }

/* MAIN */
    public static void main(String[] args){
        SwingUtilities.invokeLater(()->
            new LoginFrame().setVisible(true)
        );
    }
}
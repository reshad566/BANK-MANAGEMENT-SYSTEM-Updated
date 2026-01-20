package Frame;
import Entity.*;//package for Student class
import java.awt.*;//package for font & coloring
import java.awt.event.*; //package for action listener & mouse listener
import java.io.*; //package for file read and write
import javax.swing.*; //for JFrame, JPanel, JLabel, JTextField, JPasswordField, JButton, JRadioButton, ButtonGroup, JCheckBox, JComboBox, JTextArea, ImageIcon, JOptionPane
//step 1
public class FrameDesign extends JFrame implements ActionListener, MouseListener { 
    private Font f1,f2;
    private Color c1,c2;
    private JPanel panel;
    private JLabel label1,label2,label3,label4,label5,label6,label7,label8;
    private JTextField tf1,tf2;
    private JPasswordField pf1;
    private JButton bt1,bt2,bt3,btDeposit,btWithdraw,btSubmit,btExit;
    private JRadioButton rb1,rb2;
    private ButtonGroup bg1;
    private JCheckBox cb1,cb2,cb3,cb4;
    private JComboBox jb;
    private JTextArea ta,ta2,taDeposit,taWithdraw,taBalance;
    private ImageIcon img;
    private Customer customer;
    private JLabel labelBalance;
    private FileIO fileIO; //to save transaction data to file
    private boolean showPassword = false; //to toggle password visibility
    private JButton btGenerateAccount; //to generate account number
    //step 4

    public FrameDesign(){
         super("Bank Management System");
         super.setBounds(600,200,800,900); //(x,y,width, height)
            super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
      // Initialize Customer object
      customer = new Customer();
      
      panel = new JPanel();
      panel.setLayout(null);
      c2=new Color(43, 138, 119); //(R, G, B)
      panel.setBackground(c2);

      f1=new Font("Cambria",Font.BOLD, 30); //(font name, font style, font size)
      f2=new Font("Cambria",Font.BOLD, 20); //(font name, font style, font size)
      c1=new Color(147, 0, 0); //(R, G, B)

      label1=new JLabel("WBM");
      label1.setBounds(200,10,600,40);//(x,y,width, height)
      label1.setFont(f1);
      label1.setForeground(c1);
      label1.addMouseListener(this);
      label1.setCursor(new Cursor(Cursor.HAND_CURSOR));
      panel.add(label1);
     // super.add(panel);

     label3=new JLabel("Your Name");
     label3.setBounds(10, 70, 120,30);//(x,y,width, height)
     label3.setFont(f2);
      panel.add(label3);

      tf1=new JTextField();
      tf1.setBounds(150, 70, 200,30);//(x,y,width, height)
      panel.add(tf1);
      //super.add(panel);

      label4=new JLabel("Password");
      label4.setBounds(10, 120, 120,30);//(x,y,width, height)
      label4.setFont(f2);
      panel.add(label4);

      pf1=new JPasswordField();
      pf1.setBounds(150, 120, 200,30);//(x,y,width, height)
      pf1.setFont(f1);
      pf1.setEchoChar('*');
      panel.add(pf1);
      //p1.addActionListener(this);
      //super.add(panel);

      bt3=new JButton("Show");
      bt3.setBounds(370, 120, 100,30); //(x,y,width, height)
      bt3.setFont(f2); 
      bt3.setBackground(Color.LIGHT_GRAY); 
      bt3.addActionListener(this);
      panel.add(bt3);
      //super.add(panel);

      label2=new JLabel("Select Account Type:");
      label2.setBounds(10, 170, 200,30);//(x,y,width, height)
      label2.setFont(f2);
      panel.add(label2);
      String accountType[]={"Savings Account","Fixed Deposit Account","Current Account","Recurring Deposit Account"};
      jb=new JComboBox(accountType);
      jb.setBounds(220,170,200,30);//(x,y,width, height)
      jb.setFont(f2);
      panel.add(jb);

      //super.add(panel);
     label2=new JLabel("Your Gender");
      label2.setBounds(10, 220, 120,30);//(x,y,width, height)
      label2.setFont(f2);
      panel.add(label2);

      rb1=new JRadioButton("Male");
      rb1.setBounds(150, 220, 100,30);
      rb1.setFont(f2);
      panel.add(rb1);

      rb2=new JRadioButton("Female");
      rb2.setBounds(270, 220, 100,30);
      rb2.setFont(f2);
      panel.add(rb2);
      super.add(panel);

      label5=new JLabel("Address");
      label5.setBounds(10, 270, 120,30);//(x,y,width, height)
      label5.setFont(f2);
      panel.add(label5);
      ta=new JTextArea();
      ta.setBounds(150, 270, 300,50);//(x,y,width
      ta.setFont(f2);
      panel.add(ta);
      super.add(panel);

      label5=new JLabel("Account Number:");
      label5.setBounds(10, 380, 180,30);//(x,y,width, height)
      label5.setFont(f2);
      panel.add(label5);
      ta2=new JTextArea();
      ta2.setBounds(200, 380, 200,30);//(x,y,width
      ta2.setFont(f2);
      ta2.setEditable(false);
      panel.add(ta2);
      
      btGenerateAccount = new JButton("Generate");
      btGenerateAccount.setBounds(410, 380, 90,30);
      btGenerateAccount.setFont(f2);
      btGenerateAccount.setBackground(Color.CYAN);
      btGenerateAccount.addActionListener(this);
      panel.add(btGenerateAccount);
      super.add(panel);
      
      //default balance hobe 0
      labelBalance=new JLabel("Current Balance: 0.0");
      labelBalance.setBounds(10, 430, 300,30);//(x,y
      labelBalance.setFont(f2);
      labelBalance.setForeground(Color.WHITE);
      panel.add(labelBalance);
      super.add(panel);
      
      //Now add deposit and withdraw method and mechanism here
      label7=new JLabel("Deposit Amount");
      label7.setBounds(10, 480, 180,30);//(x,y,width, height)
      label7.setFont(f2);
      panel.add(label7);
      taDeposit=new JTextArea();
      taDeposit.setBounds(200, 480, 150,30);//(x,y
      taDeposit.setFont(f2);
      panel.add(taDeposit);
      
      btDeposit=new JButton("Deposit");
      btDeposit.setBounds(360, 480, 120,40); //(x,y,width, height)
      btDeposit.setFont(f2); 
      btDeposit.setBackground(Color.GREEN); 
      btDeposit.addActionListener(this);
      panel.add(btDeposit);
      super.add(panel);
       

      label8=new JLabel("Withdraw Amount");
      label8.setBounds(10, 530, 180,30);//(x,y,width, height)
      label8.setFont(f2);
      panel.add(label8);
      taWithdraw=new JTextArea();
      taWithdraw.setBounds(200, 530, 150,30);//(x,y
      taWithdraw.setFont(f2);
      panel.add(taWithdraw);
      
      btWithdraw=new JButton("Withdraw");
      btWithdraw.setBounds(360, 530, 140,40); //(x,y,width, height)
      btWithdraw.setFont(f2); 
      btWithdraw.setBackground(Color.RED); 
      btWithdraw.addActionListener(this);
      panel.add(btWithdraw);
      super.add(panel);
      
      btSubmit=new JButton("Submit");
      btSubmit.setBounds(200, 600, 120,40); //(x,y,width, height)
      btSubmit.setFont(f2); 
      btSubmit.setBackground(Color.BLUE); 
      btSubmit.setForeground(Color.WHITE);
      btSubmit.addActionListener(this);
      panel.add(btSubmit);
      super.add(panel);
      
      btExit=new JButton("Exit");
      btExit.setBounds(360, 600, 120,40); //(x,y,width, height)
      btExit.setFont(f2); 
      btExit.setBackground(Color.DARK_GRAY); 
      btExit.setForeground(Color.WHITE);
      btExit.addActionListener(this);
      panel.add(btExit);
      super.add(panel);

     
}

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btExit) {
            System.exit(0);
        }
        else if(e.getSource() == btSubmit) {
            String customerName = tf1.getText();
            String accountNumber = ta2.getText();
            
            if(customerName.isEmpty() || accountNumber.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Save account creation to file
            try {
                String accountType = (String) jb.getSelectedItem();
                String remarks = "Account created";
                fileIO = new FileIO(customerName, accountNumber, "Account Creation", "0.0", accountType, remarks);
                fileIO.insertInfo();
                JOptionPane.showMessageDialog(this, "Account Information Submitted!\nName: " + customerName + "\nAccount: " + accountNumber + "\n\nData saved to file!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch(Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error saving account data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        else if(e.getSource() == bt3) {
            // Toggle password visibility
            if(showPassword) {
                pf1.setEchoChar('*');
                bt3.setText("Show");
                showPassword = false;
            } else {
                pf1.setEchoChar((char)0);
                bt3.setText("Hide");
                showPassword = true;
            }
        }
        else if(e.getSource() == btGenerateAccount) {
            // Generate random account number
            String accountNum = "ACC" + System.currentTimeMillis();
            ta2.setText(accountNum.substring(0, 15));
            JOptionPane.showMessageDialog(this, "Account Number Generated: " + accountNum.substring(0, 15), "Success", JOptionPane.INFORMATION_MESSAGE);
        }
        else if(e.getSource() == btDeposit) {
            try {
                String depositStr = taDeposit.getText();
                if(depositStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter deposit amount!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double depositAmount = Double.parseDouble(depositStr);
                if(customer.deposit(depositAmount)) {
                    JOptionPane.showMessageDialog(this, "Deposit Successful!\nAmount: " + depositAmount, "Success", JOptionPane.INFORMATION_MESSAGE);
                    taDeposit.setText("");
                    updateBalance();
                    
                    // Save transaction data to file
                    saveTransactionData("Deposit", depositAmount);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid deposit amount!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch(NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        else if(e.getSource() == btWithdraw) {
            try {
                String withdrawStr = taWithdraw.getText();
                if(withdrawStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter withdraw amount!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double withdrawAmount = Double.parseDouble(withdrawStr);
                if(customer.withdraw(withdrawAmount)) {
                    JOptionPane.showMessageDialog(this, "Withdrawal Successful!\nAmount: " + withdrawAmount, "Success", JOptionPane.INFORMATION_MESSAGE);
                    taWithdraw.setText("");
                    updateBalance();
                    
                    // Save transaction data to file
                    saveTransactionData("Withdraw", withdrawAmount);
                } else {
                    JOptionPane.showMessageDialog(this, "Insufficient balance or invalid amount!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch(NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void saveTransactionData(String transactionType, double amount) {
        try {
            String customerName = tf1.getText();
            String accountNumber = ta2.getText();
            String accountType = (String) jb.getSelectedItem();
            String remarks = "Transaction completed";
            
            if(customerName.isEmpty() || accountNumber.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Customer name and account number cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create a FileIO object and save the transaction
            fileIO = new FileIO(customerName, accountNumber, transactionType, 
                                 String.valueOf(amount), accountType, remarks);
            fileIO.insertInfo();
            
            System.out.println("Transaction data saved: " + transactionType + " - " + amount);
        } catch(Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving transaction data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateBalance() {
        labelBalance.setText("Current Balance: " + customer.getBalance());
    }
    
    // MouseListener interface methods
    public void mouseClicked(MouseEvent me) 
    {	
        if(me.getSource() == label1)
        {
            label1.setText("Welcome to the Bank Management System");
        }
        else { }
    }
    
    public void mousePressed(MouseEvent me) 
    { 
        if(me.getSource() == label1)
        {
            label1.setText("WBM");
        }
        else { }
    }
    
    public void mouseReleased(MouseEvent me) 
    { 
        if(me.getSource() == label1)
        {
            label1.setText("Welcome to the Bank Management System");
        }
        else { }
    }
    
    public void mouseEntered(MouseEvent me) 
    { 
        if(me.getSource() == btDeposit)
        {
            btDeposit.setBackground(Color.DARK_GRAY);
            btDeposit.setForeground(Color.WHITE);
        }
        else if(me.getSource() == btWithdraw)
        {
            btWithdraw.setBackground(Color.DARK_GRAY);
            btWithdraw.setForeground(Color.WHITE);
        }
        else { }
    }
    
    public void mouseExited(MouseEvent me) 
    {
        if(me.getSource() == btDeposit)
        {
            btDeposit.setBackground(Color.GREEN);
            btDeposit.setForeground(Color.BLACK);
        }
        else if(me.getSource() == btWithdraw)
        {
            btWithdraw.setBackground(Color.RED);
            btWithdraw.setForeground(Color.BLACK);
        }
        else { }
    }
    
    private void check() {
        try {
            String projectPath = System.getProperty("user.dir");
            File file = new File(projectPath + "\\Data\\userdata.txt");
            if (file.exists()) {
                FileReader fr = new FileReader(file);
                BufferedReader br = new BufferedReader(fr);
                String line;
                while ((line = br.readLine()) != null) {
                    ta2.append(line + "\n");
                }
                br.close();
            }
        }
        catch(IOException ioe) 
        {
            ioe.printStackTrace();
            JOptionPane.showMessageDialog(this,"Error reading file!");
        }
    }

}




package Entity;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime; //package for date and time
import java.time.format.DateTimeFormatter; //for formatting date and time
import javax.swing.*;

public class FileIO 
{
    private String customerName;
    private String accountNumber;
    private String transactionType;
    private String amount;
    private String accountType;
    private String remarks;
    
    private File file;
    private FileWriter fwriter; //for insert or write in the file
    
    public FileIO() {
        this.customerName = "";
        this.accountNumber = "";
        this.transactionType = "";
        this.amount = "";
        this.accountType = "";
        this.remarks = "";
    }
    
    public FileIO(String customerName, String accountNumber, String transactionType, 
                   String amount, String accountType, String remarks)
    {
        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.accountType = accountType;
        this.remarks = remarks;
    }
    
    public void insertInfo()
    {
        try 
        {
            String projectPath = System.getProperty("user.dir");
            file = new File(projectPath + "\\Data\\userdata.txt");
            if (!file.exists()) {
                file.getParentFile().mkdirs(); 
                file.createNewFile(); 
            }
            
            LocalDateTime myDateObj = LocalDateTime.now();
            DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("HH:mm a, dd/MM/yyyy");
            String timeAndDate = myDateObj.format(myFormatObj);
            
            fwriter = new FileWriter(file, true); //ensure to not overwrite the existing text in the file
            fwriter.write("Date and Time: " + timeAndDate + "\n");
            fwriter.write("========================================================" + "\n");
            fwriter.write("Customer Name: " + customerName + "\n");
            fwriter.write("Account Number: " + accountNumber + "\n");
            fwriter.write("Transaction Type: " + transactionType + "\n");
            fwriter.write("Amount: " + amount + "\n");
            fwriter.write("Account Type: " + accountType + "\n");
            fwriter.write("Remarks: " + remarks + "\n");
            fwriter.write("--------------------------------------------------------" + "\n");
            fwriter.flush(); //ensure all the data are written in the file
            fwriter.close(); //close the file
            
            // Display the transaction details in a dialog
            //JOptionPane.showMessageDialog(null, 
                //"Transaction Recorded Successfully!\n\n" +
                //"Customer Name: " + customerName + "\n" +
                //"Account Number: " + accountNumber + "\n" +
                //"Transaction Type: " + transactionType + "\n" +
                //"Amount: " + amount + "\n" +
                //"Account Type: " + accountType + "\n" +
                //"Remarks: " + remarks);
        }
        catch(IOException ioe) 
        {
            ioe.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error writing to file!");
        }
    }
    
    // Getters
    public String getCustomerName() { return customerName; }
    public String getAccountNumber() { return accountNumber; }
    public String getTransactionType() { return transactionType; }
    public String getAmount() { return amount; }
    public String getAccountType() { return accountType; }
    public String getRemarks() { return remarks; }
}

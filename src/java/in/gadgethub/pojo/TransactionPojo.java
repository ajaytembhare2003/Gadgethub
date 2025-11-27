/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub.pojo;

import java.sql.Date;

/**
 *
 * @author HMB-8
 */
public class TransactionPojo {

    private String TransactionId;

    public TransactionPojo(String TransactionId, String useremail, Date Transtime, double amount) {
        this.TransactionId = TransactionId;
        this.useremail = useremail;
        this.Transtime = Transtime;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "TransactionPojo{" + "TransactionId=" + TransactionId + ", useremail=" + useremail + ", Transtime=" + Transtime + ", amount=" + amount + '}';
    }

    public TransactionPojo() {
    }

    public String getTransactionId() {
        return TransactionId;
    }

    public void setTransactionId(String TransactionId) {
        this.TransactionId = TransactionId;
    }

    public String getUseremail() {
        return useremail;
    }

    public void setUseremail(String useremail) {
        this.useremail = useremail;
    }

    public Date getTranstime() {
        return Transtime;
    }

    public void setTranstime(Date Transtime) {
        this.Transtime = Transtime;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
    private String useremail;
    private Date Transtime;
    private double amount;

    public void setTransTime(java.util.Date date) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public void setUserEmail(String username) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public String getUserEmail() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public java.util.Date getTransTime() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}

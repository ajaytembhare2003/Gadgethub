/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub.pojo;

/**
 *
 * @author HMB-8
 */
public class UserPojo {
    private String username;
    private String useremail;
    private String mobile;
    private String address;
    private String password;
     private int pincode;

    public UserPojo() {
    }

    public UserPojo(String username, String useremail, String mobile, String address, String password, int pincode) {
        this.username = username;
        this.useremail = useremail;
        this.mobile = mobile;
        this.address = address;
        this.password = password;
        this.pincode = pincode;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUseremail() {
        return useremail;
    }

    public void setUseremail(String useremail) {
        this.useremail = useremail;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getPincode() {
        return pincode;
    }

    public void setPincode(int pincode) {
        this.pincode = pincode;
    }

    @Override
    public String toString() {
        return "UserPojo{" + "username=" + username + ", useremail=" + useremail + ", mobile=" + mobile + ", address=" + address + ", password=" + password + ", pincode=" + pincode + '}';
    }
    
}

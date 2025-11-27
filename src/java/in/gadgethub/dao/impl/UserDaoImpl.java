/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub.dao.impl;

import in.gadgethub.dao.UserDao;
import in.gadgethub.pojo.UserPojo;
import in.gadgethub.utility.DBUtil;
import in.gadgethub.utility.MailMessage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author HMB-8
 */
public class UserDaoImpl implements UserDao {

  
    @Override
    public boolean isRegistered(String emailId) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection conn = DBUtil.provideConnection();
        boolean flag = false;
        try {
            ps = conn.prepareStatement("selact * from users where email=?");
            ps.setString(1, emailId);
            rs = ps.executeQuery();
            if (rs.next()) {
                flag = true;
            }
        } catch (Exception ex) {
            System.out.println("Error in isRegistered:" + ex);
            ex.printStackTrace();
        }
        DBUtil.closeResultSet(rs);
        DBUtil.closeStatement(ps);
        return flag;
    }

    @Override
    public String registerUser(UserPojo user) {
        String status = "Regitrstion Failed";
        boolean isUserRegistered = isRegistered(user.getUseremail());
        if (isUserRegistered) {
            status = "Email already Registered!. try again";
            return status;

        }
        Connection conn = DBUtil.provideConnection();
        PreparedStatement ps = null;
        try {
            ps = conn.prepareStatement("insert into users values(?,?,?,?,?,?)");
            ps.setString(1, user.getUseremail());
            ps.setString(2, user.getUsername());
            ps.setString(3, user.getMobile());
            ps.setString(4, user.getAddress());
            ps.setInt(5, user.getPincode());
            ps.setString(6, user.getPassword());
            int count = ps.executeUpdate();
            if (count == 1) {
                status = "Registration Successfull";
                MailMessage.registrationSuccess(user.getUseremail(),user.getUsername());
                System.out.println("Mail Sent successfully");
            }
        } catch (Exception ex) {
            System.out.println("Error in registerUser:" + ex);
            ex.printStackTrace();
        }
        DBUtil.closeStatement(ps);
        return status;
    }

      public String isValidCredentials(String emailId, String password) {
        Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        ResultSet rs=null;
        String status="Login Denied!. Invalid password and username";
        try{
            ps=conn.prepareStatement("select 1 from users where useremail=? and password=?");
            ps.setString(1 , emailId);
            ps.setString(2 , password);
            rs=ps.executeQuery();
            if(rs.next()){
                status="Login succesful!";
            }
    }
        catch(SQLException ex){
            System.out.println("Error in isvalidateCredentials()"+ex);
            ex.printStackTrace();
        }
         DBUtil.closeStatement(ps);
         DBUtil.closeResultSet(rs);
               return status;
    }

    public String getUserAddr(String emailId) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String status = null;
        Connection conn = DBUtil.provideConnection();
        try {
            ps = conn.prepareStatement("select address from users where useremail=?");
            ps.setString(1, emailId);
            rs = ps.executeQuery();
            if (rs.next()) {
                status = rs.getString(1);
            }
        } catch (SQLException ex) {
            System.out.println("Error in getUserFirstName");
            ex.printStackTrace();
        }
        DBUtil.closeResultSet(rs);
        DBUtil.closeStatement(ps);
        return status;
    }

    public String getUserFirstName(String emailId) {
        String fname = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection conn = DBUtil.provideConnection();
        try {
            ps = conn.prepareStatement("select username from users where useremail=?");
            ps.setString(1, emailId);
            rs = ps.executeQuery();
            if (rs.next()) {
                String fullName = rs.getString(1);
                fname = fullName.split("")[0];
            }
        } catch (SQLException ex) {
            System.out.println("Error in getFirstName");
            ex.printStackTrace();
        }
        DBUtil.closeResultSet(rs);
        DBUtil.closeStatement(ps);
        return fname;
    }

    @Override
    public UserPojo getuserDetails(String emailId) {

        UserPojo user = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection conn = DBUtil.provideConnection();
        try {

            ps = conn.prepareStatement("selact * from users where email=?");
            ps.setString(1, emailId);
            rs = ps.executeQuery();
            if (rs.next()) {
                user = new UserPojo();
                user.setUseremail(rs.getString("useremail"));
                user.setUsername(rs.getString("username"));
                user.setMobile(rs.getString("mobile"));
                user.setAddress(rs.getString("address"));
                user.setPincode(rs.getInt("Pincode"));
                user.setPassword(rs.getString("password"));
            }

        } catch (Exception ex) {
            System.out.println("Error in getUserDetails:" + ex);
            ex.printStackTrace();
        }
        DBUtil.closeResultSet(rs);
        DBUtil.closeStatement(ps);
        return user;
    }

}

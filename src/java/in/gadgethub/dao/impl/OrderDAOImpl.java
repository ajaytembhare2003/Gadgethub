/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub.dao.impl;

import in.gadgetHub.pojo.OrderPojo;
import in.gadgethub.dao.OrderDAO;
import in.gadgethub.pojo.CartPojo;
import in.gadgethub.pojo.OrderDetailsPojo;
import in.gadgethub.pojo.TransactionPojo;
import in.gadgethub.utility.DBUtil;
import in.gadgethub.utility.IDutil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HMB-8
 */
public class OrderDAOImpl implements OrderDAO{

    @Override
    public Boolean addOrder(OrderPojo order) {
        Boolean status=false;
       Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        try{
            ps=conn.prepareStatement("insert into order values(?,?,?,?,?)");
            ps.setString(1,order.getOrderId() );
            ps.setString(2,order.getProdId());
            ps.setInt(3, order.getQuantity());
            ps.setDouble(4,order.getAmount());
            ps.setInt(5,0);
            
            int count=ps.executeUpdate();
            status=count>0;
                }
        catch(SQLException ex){
               System.out.println("Error in Order:"+ex);
            ex.printStackTrace();
        }
        DBUtil.closeConnection(ps);
        return status;
    }

    @Override
    public boolean addTransaction(TransactionPojo transaction) {
      Boolean status=false;
       Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        try{
            ps=conn.prepareStatement("insert into transactions values(?,?,?,?)");
            ps.setString(1,transaction.getTransactionId() );
            ps.setString(2,transaction.getUseremail());
            java.util.Date d1=transaction.getTranstime();
            java.sql.Date d2=new java.sql.Date(d1.getTime());
            ps.setDate(3,d2);
            ps.setDouble(4,transaction.getAmount());

            
            int count=ps.executeUpdate();
            status=count>0;
                }
        catch(SQLException ex){
               System.out.println("Error in AddTransaction"+ex);
            ex.printStackTrace();
        }
        DBUtil.closeConnection(ps);
        return status;
    }

    @Override
    public List<OrderPojo> getAllOrders() {
      List<OrderPojo> orderList=new ArrayList<>();
      Connection conn=DBUtil.provideConnection();
        Statement st=null;
        ResultSet rs=null;
        try {
            st=conn.createStatement();
            rs=st.executeQuery("select * from orders");
            while(rs.next()){ 
               OrderPojo order=new OrderPojo();
               order.setOrderId(rs.getString("orderId"));
               order.setProdId(rs.getString("prodId"));
               order.setQuantity(rs.getInt("quantity"));
               order.setShipped(rs.getInt("shipped"));
               order.setAmount(rs.getDouble("amount"));
               orderList.add(order);
            }
        } catch (Exception e) {
             System.out.println("Error i get allorders"+ e);
             e.printStackTrace();
        }
        DBUtil.closeResultSet(rs);
        DBUtil.closeResultSet(rs);
        return orderList;
        
    }

    @Override
    public List<OrderDetailsPojo> getAllOrderDetails(String userEmailId) {
      List<OrderDetailsPojo>orderList=new ArrayList<>();
        Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        ResultSet rs=null;
        try{
            ps=conn.prepareStatement("Select p.pid as prodid,o.orderid as orderid,o.shipped as shipped,p.image as image,p.pname as pname,o.quantity as qty,o.amount as amount,t.transtime as time FROM order o,products p,transactions t where o.orderid=t.transid and o.prodid=p.pid and t.useremail=? ");
            ps.setString(1,userEmailId);
            rs=ps.executeQuery();
            while(rs.next()){
                OrderDetailsPojo orderDetails=new OrderDetailsPojo();
                orderDetails.setOrderId(rs.getString("orderid"));
                orderDetails.setProdImage(rs.getAsciiStream("image"));
                orderDetails.setProdId(rs.getString("prodid"));
                orderDetails.setProdName(rs.getString("pname"));
                orderDetails.setQuantity(rs.getInt("qty"));
                orderDetails.setAmount(rs.getDouble("amount"));
                orderDetails.setTime(rs.getTimestamp("time"));
                orderDetails.setShipped(rs.getInt("shipped"));
                orderList.add(orderDetails);
                
            }
        }catch(SQLException ex){
            System.out.println("Error in getAllOrderDetails"+ex);
            ex.printStackTrace();
        } 
        DBUtil.closeStatement(ps);
        DBUtil.closeResultSet(rs);
        return orderList;
    }

    @Override
    public String shipNow(String orderId, String ProdId) {
       String status="Failed";
       Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        try{
            ps=conn.prepareStatement("Update orders set shipped=1 where orderId=? and ProdId=? ");
            ps.setString(1,orderId );
            ps.setString(2,ProdId);
             int count=ps.executeUpdate(); 
            if(count>0){
                status="Order has been shipped Successfully";
            }
        }
        catch(SQLException ex){
               System.out.println("Error in Shipnow:"+ex);
            ex.printStackTrace();
        }
        DBUtil.closeConnection(ps);
        return status;
      
    }

    @Override
    public String paymentSuccess(String username, double paidAmount) {
      String status="Order Placement Failed!!";
        CartDAOImpl cartDao=new CartDAOImpl();
        List <CartPojo>cartList=cartDao.getAllCartItems(username);
        if(cartList.isEmpty()){
            return status;
        }
        String transactionId=IDutil.generateTransId();
        TransactionPojo trPojo=new TransactionPojo();
        trPojo.setTransactionId(transactionId);
        trPojo.setUserEmail(username);        
        trPojo.setAmount(paidAmount);
        trPojo.setTransTime(new java.util.Date());
        boolean result=addTransaction(trPojo);
         if(result==false){
            return status;
        }
        boolean ordered=true;
        ProductDaoImpl productDAO=new ProductDaoImpl();
        for(CartPojo cartPojo:cartList){
            double amount=productDAO.getProductPrice(cartPojo.getProdId())*cartPojo.getQuantity();
            OrderPojo order=new OrderPojo();
            order.setOrderId(transactionId);
            order.setProdId(cartPojo.getProdId());
            order.setQuantity(cartPojo.getQuantity());
            order.setAmount(amount);
            order.setShipped(0);
            ordered=addOrder(order);
            if(!ordered){
                break;
            }
            ordered=cartDao.removeAProduct(cartPojo.getUseremail(),cartPojo.getProdId());
            if(!ordered){
                break;
            }
            ordered=productDAO.sellNProduct(cartPojo.getProdId(), cartPojo.getQuantity());
            if(!ordered){
                break;
            }
            
        }
        if(ordered){
            status="Order Placed Successfully!";
            System.out.println("Transaction successful:"+transactionId);
        }else{
            System.out.println("Transaction failed:"+transactionId);
                    
        }
        return status;
    }

    @Override
    public int getSoldQty(String prodId) {
       Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        ResultSet rs=null;
        int count=0;
        try{
            ps=conn.prepareStatement("Select sum (quantity) from orders where prodid=?");
            ps.setString(1,prodId );
           rs = ps.executeQuery();
            if(rs.next()){
           count=rs.getInt(1);
            }
        }
        catch(SQLException ex){
               System.out.println("Error in Shipnow:"+ex);
            ex.printStackTrace();
        }
        DBUtil.closeConnection(ps);
        DBUtil.closeResultSet(rs);
        return count;
    }
    

    
    
}
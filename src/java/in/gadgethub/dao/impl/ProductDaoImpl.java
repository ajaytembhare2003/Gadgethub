/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub.dao.impl;

import in.gadgethub.dao.ProductDao;
import in.gadgethub.pojo.ProductPojo;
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
public class ProductDaoImpl implements ProductDao {
    
    
    public String addProduct(ProductPojo product){
        String status="Product Registration Failed";
        if(product.getProdId()==null){
            product.setProdId(IDutil.generateProdId());
        }
         Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        try{
            ps=conn.prepareStatement("Insert into products values(?,?,?,?,?,?,?,?)");
            ps.setString(1, product.getProdId());
            ps.setString(2, product.getProdName());
            ps.setString(3, product.getProdType());
            ps.setString(4, product.getProdInfo());
            ps.setDouble(5, product.getProdPrice());
            ps.setInt(6, product.getProdQuantity());
            ps.setBlob(7, product.getProdImage());
            ps.setString(8, "Y");
            int count=ps.executeUpdate();
            if(count==1){
            status="Product Added Successfully with Product Id"+product.getProdId();
            //code of email
        }   
        }
        catch(SQLException ex){
               System.out.println("Error in Addproduct:"+ex);
            ex.printStackTrace();
        }
        DBUtil.closeStatement(ps);
        return status;
        
    }
    
    
    
    public String updateProduct(ProductPojo prevPojo, ProductPojo updateProduct){
        String status="Update Failed";
        if(!prevProduct.getProdId().equals(updateProduct.getProdId())){
            
            status="Product Id do not match";
            return status;
        }
          Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        try{
            ps=conn.prepareStatement("update product set pname=?,ptype=?,pinfo=?,pprice=?,pquantity=?,image=?,where pid=?");          
            ps.setString(1, updateProduct.getProdName());
            ps.setString(2, updateProduct.getProdType());
            ps.setString(3, updateProduct.getProdInfo());
            ps.setDouble(4, updateProduct.getProdPrice());
            ps.setInt(5, updateProduct.getProdQuantity());
            ps.setBlob(6, updateProduct.getProdImage());
            ps.setString(7, updateProduct.getProdId());
            int count=ps.executeUpdate();
            if(count==1){
            status="Product Added Successfully with Product Id"+updateProduct.getProdId();
            //code of email
        }   
        }
        catch(SQLException ex){
               System.out.println("Error in Addproduct:"+ex);
            ex.printStackTrace();
        }
        DBUtil.closeStatement(ps);
        return status;
    }
    
    
    
    public String updateProductPrice(String prodId ,double updatePrice){
        String status="Price Upadtion failed";
          Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        try{
            ps=conn.prepareStatement("update product set pprice=?,where pid=?");          
            ps.setDouble(1, updatePrice);
            ps.setString(2, prodId);
            int count=ps.executeUpdate();
            if(count==1){
            status="Product Added Successfully with Product Id"+updateProductPrice.getProdId();
            //code of email
        }   
        }
        catch(SQLException ex){
               System.out.println("Error in Addproduct:"+ex);
            ex.printStackTrace();
        }
        DBUtil.closeStatement(ps);
        return status;
    }
    
    public List<ProductPojo> getAllProducts(){
        List <ProductPojo> productlist=new ArrayList<>();
        Connection conn=DBUtil.provideConnection();
        Statement st=null;
        ResultSet rs=null;
        try {
            st=conn.createStatement();
            rs= st.executeQuery("select * from products where available='Y'");
            while(rs.next()){
                ProductPojo product =new ProductPojo();
                product.setProdId(rs.getString("pid"));
                product.setProdName(rs.getString("pname"));
                product.setProdPrice(rs.getDouble("pprice"));
                product.setProdType(rs.getString("ptype"));
                product.setProdInfo(rs.getString("pinfo"));
                product.setProdQuantity(rs.getInt("pquantity"));
                product.setProdImage(rs.getAsciiStream("image"));
                productlist.add(product);
            }
            
        } catch (SQLException ex) {
            System.out.println("Error in Update product Price:"+ex);
            ex.printStackTrace();
            
        }
        DBUtil.closeResultSet(rs);
        DBUtil.closeStatement(st);
        return productlist;
    }
    
    public List<ProductPojo> getAllProductByType(String typeString){
     Connection conn=DBUtil.provideConnection();
        List<ProductPojo>plist=new ArrayList<>();
        ResultSet rs=null;
        PreparedStatement ps=null;
        try{
        ps=conn.prepareStatement("select * from products where lower(ptype) like ? and available='Y'");
        ps.setString(1,"%"+typeString.toLowerCase()+"%");
        rs=ps.executeQuery();
        while(rs.next()){
             ProductPojo product=new ProductPojo();
             product.setProdId(rs.getString("pid"));
                product.setProdName(rs.getString("pname"));
                   product.setProdType(rs.getString("ptype"));
                      product.setProdInfo(rs.getString("pinfo"));
                         product.setProdPrice(rs.getDouble("pprice"));
                            product.setProdQuantity(rs.getInt("pquantity"));
                               product.setProdImage(rs.getBinaryStream("image"));
                               plist.add(product);
                               System.out.println("Everything is ok");
        }
        }catch(SQLException ex){
            System.out.println("Error in getAllProducts()"+ex);
            ex.printStackTrace();
        }
         DBUtil.closeResultSet(rs);
         DBUtil.closeStatement(ps);
         return plist;
         
    }

    
    
    
    public List<ProductPojo> SearchAllProducts(String searchTerm){
        List <ProductPojo> productList=new ArrayList<>();
        Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        ResultSet rs=null;
//        searchTerm=searchTerm.toLowerCase();
 try {
            ps=conn.prepareStatement("select * from products where lower(ptype) like ? or lower(pname) like ? or lower(pinfo) like ? and available='Y'");
        ps.setString(1, "%"+searchTerm.toLowerCase()+"%");
        ps.setString(2, "%"+searchTerm.toLowerCase()+"%");
        ps.setString(3, "%"+searchTerm.toLowerCase()+"%");
         rs=ps.executeQuery();
         while(rs.next())
            {
                ProductPojo product=new ProductPojo();
                product.setProdId(rs.getString("pid"));
                product.setProdName(rs.getString("pname"));
                product.setProdPrice(rs.getDouble("pprice"));
                product.setProdType(rs.getString("ptype"));
                product.setProdInfo(rs.getString("pinfo"));
                product.setProdQuantity(rs.getInt("pquantity"));
                product.setProdImage(rs.getAsciiStream("image"));
                productList.add(product);
        }
        }
            catch (SQLException ex) {
            System.out.println("Error in getAll:"+ex);
            ex.printStackTrace();
            
        }
       
        DBUtil.closeResultSet(rs);
        DBUtil.closeStatement(ps);
        return productList;
    }
    
    
    
    public ProductPojo getProductDetails(String ProdId){
        ProductPojo product=null;
        Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        ResultSet rs=null;
        try {
            ps=conn.prepareStatement(" select * from products where pid=?");
            ps.setString(1, ProdId);
            rs=ps.executeQuery();
            if(rs.next()){
                product=new ProductPojo();
                product.setProdId(rs.getString("pid"));
                product.setProdName(rs.getString("pname"));
                product.setProdPrice(rs.getDouble("pprice"));
                product.setProdType(rs.getString("ptype"));
                product.setProdInfo(rs.getString("pinfo"));
                product.setProdQuantity(rs.getInt("pquantity"));
                product.setProdImage(rs.getAsciiStream("image"));
                
            }
        } catch (SQLException ex) {
            System.out.println("Error in getProductDetails:"+ex);
            ex.printStackTrace();
            
        }
        DBUtil.closeResultSet(rs);
        DBUtil.closeStatement(ps);
        return product;
        }
    
    
    
    public int getProductQuantity(String prodId) {
        int quantity=0;
        Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        ResultSet rs=null;
        try {
            ps=conn.prepareStatement("select pquantity from products where pid=?");
            ps.setString(1, prodId);
            rs=ps.executeQuery();
            if(rs.next()){
                quantity=rs.getInt(1);
            }
        }catch(SQLException ex){
             System.out.println("Error in getProductDetails:"+ex);
            ex.printStackTrace();
        }
        DBUtil.closeResultSet(rs);
        DBUtil.closeStatement(ps);
        return quantity;
    
    }
    
    
   public String updateProductWithoutImage(String prevProdId,ProductPojo updatedProduct){
        String status="Updation Failed!";
        int prevQuantity=0;
        if(!prevProdId.equals(updatedProduct.getProdId())){
            status="Product ID's Do Not Match. Updation Failed";
            return status;
        }
        Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        try{
            prevQuantity=getProductQuantity(prevProdId);
            ps=conn.prepareStatement("Update products set pname=?,ptype=?,pinfo=?,pprice=?,pquantity=? where pid=?");
            ps.setString(1,updatedProduct.getProdName());
            ps.setString(2,updatedProduct.getProdType());
            ps.setString(3,updatedProduct.getProdInfo());
            ps.setDouble(4,updatedProduct.getProdPrice());
            ps.setInt(5,updatedProduct.getProdQuantity());
            ps.setString(6,updatedProduct.getProdId());
            int count=ps.executeUpdate();
            if(count==1 && prevQuantity<updatedProduct.getProdQuantity()){
                status="Product Updated Successfully And Mail Sent";
                //code for sending mail               
            }else if(count==1){
                status="Product Updated Successfully";
            }
        }catch(SQLException ex){
            System.out.println("Error in updateProduct:"+ex);
            ex.printStackTrace();
        } 
        DBUtil.closeStatement(ps);
        return status;
   }
   
   
   public Double getProductPrice(String prodId){
       double price=0.0;
       Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        ResultSet rs=null;
        try{
            ps=conn.prepareStatement("Select pprice from products where pid=?");
            ps.setString(1, prodId);
            rs= ps.executeQuery();
            if(rs.next()){
                price=rs.getDouble(1);
            }
        }
        catch(SQLException ex){
         System.out.println("Error in updateProduct:"+ex);
            ex.printStackTrace();
        } 
        DBUtil.closeStatement(ps);
        return price;
   }
   
   
   
   public boolean sellNproduct(String ProdId, int n){
       boolean result=false;
       Connection conn=DBUtil.provideConnection();
        PreparedStatement ps=null;
        try {
           ps=conn.prepareStatement("update products set pquantity=(pquantity-?) where pid=? ");
           ps.setInt(1, n);
           ps.setString(1, ProdId);
           int count=ps.executeUpdate();
           if(count==1){
               result=true;
           }
       } catch (Exception ex) {
        System.out.println("Error in SellnProducts:"+ex);
            ex.printStackTrace();
        } 
        DBUtil.closeStatement(ps);
        return result;
   }
   
   
   public List<String> getAllProductsType(){
      List <String> productTypeList=new ArrayList<>();
        Connection conn=DBUtil.provideConnection();
        Statement st=null;
        ResultSet rs=null;
         try{
            st=conn.createStatement();
            rs=st.executeQuery("Select distinct ptype from products");
            while(rs.next()){
                 productTypeList.add(rs.getString(1));                
            }
        }
        catch(SQLException ex){
            System.out.println("Error in getAllProductsType:"+ex);
            ex.printStackTrace();
        } 
        DBUtil.closeResultSet(rs);
        DBUtil.closeStatement(st);
        return productTypeList;
    } 
   
   
   public byte[] getImage(String prodId){
       byte[]arr=null;
       Connection conn=DBUtil.provideConnection();
       PreparedStatement ps=null;
       ResultSet rs=null;
        try{
            ps=conn.prepareStatement("Select image from products where pid=?");
            ps.setString(1,prodId);
            rs=ps.executeQuery();
            if(rs.next()){
               arr=rs.getBytes(1);
            }
        }catch(SQLException ex){
            System.out.println("Error in getImage:"+ex);
            ex.printStackTrace();
        } 
        DBUtil.closeResultSet(rs);
        DBUtil.closeStatement(ps);
        return arr;
   }
   @Override
   public String removeProduct(String prodId) {
        String status="Product Not Found!";
        Connection conn=DBUtil.provideConnection();
        PreparedStatement ps1=null;
        PreparedStatement ps2=null;
        try{
            ps1=conn.prepareStatement("Update products set available='N' where pid=? and available='Y'");
            ps1.setString(1, prodId);
            int k=ps1.executeUpdate();
            if(k>0){
                status="Product Removed Successfully!";
                ps2=conn.prepareStatement("Delete from usercart where prodid=?");
                ps2.setString(1, prodId);
                k=ps2.executeUpdate();                
            }            
        }catch(SQLException ex){
            status="Error:"+ex.getMessage();
            System.out.println("Error in removeProduct:"+ex);
            ex.printStackTrace();
        } 
        DBUtil.closeStatement(ps1);
        DBUtil.closeStatement(ps2);
        return status;
    }

    @Override
    public Boolean sellNProduct(String Prodid, int n) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<String> getAllProdductsType() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

   
}
   
   

    
    
         

    
    

    
    
    
    
    


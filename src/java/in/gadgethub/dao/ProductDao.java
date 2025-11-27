/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub.dao;

import in.gadgethub.pojo.ProductPojo;
import java.util.List;

/**
 *
 * @author HMB-8
 */
public interface ProductDao {
    public String addProduct(ProductPojo product);
    public String updateProduct(ProductPojo prevpojo, ProductPojo updatedPojo);
    public String updateProductPrice(String prodid, double updatedPrice);
    public List<ProductPojo>getAllProducts();
    public List<ProductPojo>getAllProductByType(String type);
    public List<ProductPojo>SearchAllProducts(String search);
    public ProductPojo getProductDetails(String Productid);
    public int getProductQuantity(String Prodid);
   public String updateProductWithoutImage(String prevProductId,ProductPojo updatedProduct);
   public Double getProductPrice(String Prodid);
   public Boolean sellNProduct(String Prodid,int n);
    public List<String> getAllProdductsType();
    public byte[] getImage(String prodid);
    public String removeProduct(String Prodid);
    
}

package re.edu.business;

import re.edu.model.Product;

import java.util.List;

public interface IProductBusiness {
    List<Product> getAllProducts();
    void addProduct(Product product);
    void updateProduct(Product product);
    void deleteProduct(String id);
    Product getProductById(String id);
}

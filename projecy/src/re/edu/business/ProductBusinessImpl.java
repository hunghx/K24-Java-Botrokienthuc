package re.edu.business;

import re.edu.model.Product;
import re.edu.validate.ShopValidator;

import java.util.ArrayList;
import java.util.List;

public class ProductBusinessImpl {

    private List<Product> productList = new ArrayList<>();
    private ShopValidator validator = new ShopValidator();

    // Thêm sản phẩm mới
    public boolean addProduct(Product product) {
        if (validator.validateId(product.getId()) &&
                validator.validateName(product.getName()) &&
                validator.validatePrice(product.getPrice()) &&
                validator.validateQuantity(product.getQuantity()) &&
                validator.validateDescription(product.getDescription())) {
            productList.add(product);
            return true;
        }
        return false;
    }

    // Cập nhật thông tin sản phẩm
    public boolean updateProduct(String id, String newName, double newPrice, int newQuantity, String newDescription) {
        for (Product p : productList) {
            if (p.getId().equals(id)) {
                if (validator.validateName(newName)) p.setName(newName);
                if (validator.validatePrice(newPrice)) p.setPrice(newPrice);
                if (validator.validateQuantity(newQuantity)) p.setQuantity(newQuantity);
                if (validator.validateDescription(newDescription)) p.setDescription(newDescription);
                return true;
            }
        }
        return false;
    }

    // Xóa sản phẩm
    public boolean removeProduct(String id) {
        return productList.removeIf(p -> p.getId().equals(id));
    }

    // Hiển thị danh sách sản phẩm
    public void displayProducts() {
        System.out.printf("%-10s %-20s %-30s %-10s %-10s\n", "ID", "Name", "Description", "Price", "Quantity");
        for (Product product : productList) {
            System.out.printf("%-10s %-20s %-30s %-10.2f %-10d\n",
                    product.getId(),
                    product.getName(),
                    product.getDescription(),
                    product.getPrice(),
                    product.getQuantity());
        }
    }
}
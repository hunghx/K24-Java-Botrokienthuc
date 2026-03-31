package re.edu.presentation;

import re.edu.business.ProductBusinessImpl;
import re.edu.model.Product;
import re.edu.validate.ShopValidator;

import java.util.Scanner;

import java.util.Scanner;

public class ProductView {

    private Scanner scanner = new Scanner(System.in);
    private ProductBusinessImpl productBusiness = new ProductBusinessImpl();
    private ShopValidator validator = new ShopValidator();

    public void showMenu() {
        int option;
        do {
            System.out.println("\n1. Hiển thị sản phẩm");
            System.out.println("2. Thêm mới sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");
            option = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (option) {
                case 1:
                    productBusiness.displayProducts();
                    break;
                case 2:
                    addProduct();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    removeProduct();
                    break;
                case 5:
                    System.out.println("Thoát khỏi ứng dụng.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (option != 5);
    }

    private void addProduct() {
        String id;
        String name;
        String description;
        double price;
        int quantity;

        // Validate ID
        while (true) {
            System.out.print("Nhập ID: ");
            id = scanner.nextLine();
            if (validator.validateId(id)) break;
        }

        // Validate Name
        while (true) {
            System.out.print("Nhập tên sản phẩm: ");
            name = scanner.nextLine();
            if (validator.validateName(name)) break;
        }

        // Validate Description
        while (true) {
            System.out.print("Nhập mô tả: ");
            description = scanner.nextLine();
            if (validator.validateDescription(description)) break;
        }

        // Validate Price
        while (true) {
            System.out.print("Nhập giá: ");
            price = scanner.nextDouble();
            if (validator.validatePrice(price)) break;
        }

        // Validate Quantity
        while (true) {
            System.out.print("Nhập số lượng: ");
            quantity = scanner.nextInt();
            if (validator.validateQuantity(quantity)) break;
        }

        Product product = new Product(id, name, description, price, quantity);
        if (productBusiness.addProduct(product)) {
            System.out.println("Thêm sản phẩm thành công!");
        } else {
            System.out.println("Thêm sản phẩm thất bại! Vui lòng kiểm tra lại.");
        }
    }

    private void updateProduct() {
        System.out.print("Nhập ID sản phẩm cần cập nhật: ");
        String id = scanner.nextLine();

        String newName;
        double newPrice;
        int newQuantity;
        String newDescription;

        // Validate Name
        while (true) {
            System.out.print("Nhập tên mới: ");
            newName = scanner.nextLine();
            if (validator.validateName(newName)) break;
        }

        // Validate Price
        while (true) {
            System.out.print("Nhập giá mới: ");
            newPrice = scanner.nextDouble();
            if (validator.validatePrice(newPrice))   break;
        }

        // Validate Quantity
        while (true) {
            System.out.print("Nhập số lượng mới: ");
            newQuantity = scanner.nextInt();
            if (validator.validateQuantity(newQuantity)) break;
        }
        scanner.nextLine(); // Clear buffer

        // Validate Description
        while (true) {
            System.out.print("Nhập mô tả mới: ");
            newDescription = scanner.nextLine();
            if (validator.validateDescription(newDescription)) break;
        }

        if (productBusiness.updateProduct(id, newName, newPrice, newQuantity, newDescription)) {
            System.out.println("Cập nhật sản phẩm thành công!");
        } else {
            System.out.println("Không tìm thấy sản phẩm với ID này.");
        }
    }

    private void removeProduct() {
        System.out.print("Nhập ID sản phẩm cần xóa: ");
        String id = scanner.nextLine();
        if (productBusiness.removeProduct(id)) {
            System.out.println("Sản phẩm đã được xóa.");
        } else {
            System.out.println("Không tìm thấy sản phẩm với ID này.");
        }
    }
}
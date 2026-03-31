package re.edu.validate;

public class ShopValidator {

    // Kiểm tra tính hợp lệ của ID (PXXXX, X là số)
    public boolean validateId(String id) {
        if (id == null || !id.matches("P\\d{4}")) {
            System.out.println("ID không hợp lệ. Định dạng: PXXXX (X là số).");
            return false;
        }
        return true;
    }

    // Kiểm tra tính hợp lệ của tên sản phẩm
    public boolean validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Tên sản phẩm không được để trống.");
            return false;
        }
        return true;
    }

    // Kiểm tra tính hợp lệ của giá sản phẩm
    public boolean validatePrice(double price) {
        if (price < 0) {
            System.out.println("Giá sản phẩm không thể âm.");
            return false;
        }
        return true;
    }

    // Kiểm tra tính hợp lệ của số lượng
    public boolean validateQuantity(int quantity) {
        if (quantity < 0) {
            System.out.println("Số lượng sản phẩm không thể âm.");
            return false;
        }
        return true;
    }

    // Kiểm tra tính hợp lệ của mô tả
    public boolean validateDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            System.out.println("Mô tả sản phẩm không được để trống.");
            return false;
        }
        return true;
    }
}
public class DataType {
    // Biến khai báo :

    // Kiểu dữ liệu + tên

    public static void main(String[] args) {
        // Nhóm nguyên thủy : char, boolean, byte, short, int, long , float, double
        char ch = 'A';
        boolean b = true;
        // Nhóm tham chiếu cx xây dựng các Lớp thay thế cho kiểu nguyên thuy :
        // Character, Boolean, Byte, Short, Integer, Long, Float, Double : Wrapper Class - Lớp bao bọc
        // Nhóm tham chiếu (đối tượng) : String, Class, Object, array, Annotation, Enum,Record ,...
        String name = "Hồ Xuan Hung";
        int[] arr = {1,2,3,4};
        // Nối chuỗi
        name = name + " Tuoi : 18";
        // Phương thuc vơi String
        // == (so sánh địa chỉ ô nhớ) khác equals() (so sánh giá tri)
        boolean isMatch = name.equals("Ho Xuan Hung"); // false

        int x = (int) 10.5; // 10
        int y = Integer.valueOf("10");
    }
}

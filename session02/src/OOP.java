public class OOP {
    public static void main(String[] args) {
        // Khởi tạo đối tượng từ lớp Student
        Student st1 = new Student(); // hàm tạo ko tham số
//        st1.name = "Nguyen Thi E"; // truy cập và thay đổi gia trị từ bên ngoài
//        System.out.println("st1 - name: " + st1.name); // nguyen văn a
//        System.out.println("st1 - age: " + st1.age); // 10
//
//        Student st2  =new Student("Nguyen Van B", 20);
//        System.out.println("st2 - name: " + st2.name); // nguyen văn b
//        System.out.println("st3 - age: " + st2.age); // 20

        st1.print();
//        st2.print();

        // st1, st2 gọi là các instance(thể hiện) của lớp Student
    }
}

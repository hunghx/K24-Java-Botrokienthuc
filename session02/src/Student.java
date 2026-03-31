public class Student {
    // Thuộc tính : đặc điểm
    // biến thuộc tính : biến instance
    private String name;
    public int age;

    // getter , setter : phím tắt ALT+ Insert
    public String getName() {
        return name;
    }

    public void setName(String name) {
        // viết logic kiểm tra ai có quyền thay đổi
        // Viết logic kiểm tra tính hợp lệ của dữ liệu
        if (name == null || name.isBlank()){
            return; // cấm thay đổi khi dữ liệu ko hợp lệ
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Phương thức instance : hành vi
    public void print(){
        // khối code
    }
    // Phương thức đặc biệt
    // Constructors
    public Student(){
        // ko tham số
        name = "Nguyen Van A";
        age = 10;
    }

    public Student(String name, int age){
        this.name = name;
        this.age = age;
    }
}



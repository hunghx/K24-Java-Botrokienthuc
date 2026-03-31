public class Teacher extends User{
    // có username và password mà ko cần định nghĩa lại

    private String name;
    private int year;
    private String phone;

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Teacher() {
    }

    public Teacher(String username, String password, String name, int year) {
        super(username, password); // gọi đến constructor của lớp cha
        this.name = name;
        this.year = year;
    }
    // có kế thừa các phương thức setter, getter


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public void login() {
        System.out.println("Phương thức của Teacher");
        // viết lại logic đăng nhập bằng số điện thoại
//        if (phone.equals("0987654321") && getPassword().equals("teacher")){
//            // đăng nhập thành công
//        }
    }
}

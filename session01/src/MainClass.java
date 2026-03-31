public class MainClass {
    // Biến thuộc tính : ko tồn tại vùng nhớ cho đến khi khởi tạo đối tượng
    int x = 10;
    // biến tĩnh ;
    static int y = 100;
    // Lớp bắt dầu chương trình
    // main, psvm
    public static void main(String[] args) {
        // nơi thực thi đầu tiên
        System.out.println();
        // Biến : ko gán giá trị
        // Biến cục bộ
        int a = 0; // ko có giá trí
        System.out.println(a);

        demo(10);

        // gọi tới biến tĩnh
        System.out.println(y);
    }
    public static void demo(int b){ // biến tham số
//        System.out.println(a); // bên ngoài ham main
    }

    public static boolean strongPass(String pass){
        // tối thiểu 8 kí tu
        // ko chứ khoảng trắng
        // chứ chữ hoa, chữ thuong và ki tu dac biet
        boolean isCheck1 = pass.length() >=8;
        if (isCheck1){
            boolean isCheck2 = true;
            for (int i = 0; i < pass.length(); i++) {
                if (pass.charAt(i) == ' '){
                    isCheck2 = false;
                    break;
                }
            }
            if (isCheck2){
                return true;
            }else {
                return false;
            }
        }else {
            return false;
        }
    }
}

public class Array {
    public static void main(String[] args) {
        int[] arrayName = {1, 2, 3, 4}; // 4 phần tử
        // index 0 -> 3
        // truy xuất phàn tử theo vị tri
        System.out.println(arrayName[1]);
        arrayName[1] = 100;
        // phương thức và thuoc tinh array
        System.out.println(arrayName.length);
        // ko sử dụng phương thức nhiều

        // duyệt mảng
        // for i
        for (int i = 0; i < arrayName.length; i++) {
            // làm việc đc voi index
            System.out.println(arrayName[i]);
        }
        // foreach
        for (int value : arrayName) {
            // lam viec đc vơi value
            System.out.println(value);
        }
        boolean b =  isOdd(10);
    }

    // phương thức : chuc năng trong chương trình
    // kiểu trả vể
    // danh sách tham số
    // return

    // kiểm tra chẵn lẻ của 1 so nguyen truyen vao
    public static boolean isOdd(int n) {
        // khối lệnh có return
//        if(n%2 == 0){
//            return  false;
//        }else {
//            return true;
//        }
        return n % 2 != 0;
    }


}

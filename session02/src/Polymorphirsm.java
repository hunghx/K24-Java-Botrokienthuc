public class Polymorphirsm { // tính đa hình
    // 2 cách thể hiện
    // Nạp chồng phương thức : xảy ra tại thời điểm biên dịch

    public int sum(int a, int b){
        return a+b;
    }
    public int sum(int a, int b, int c){
        return a+b+c;
    }
    public int sum(int[] arr){
        int s = 0;
        for (int i = 0; i < arr.length; i++) {
            s+=arr[i];
        }
        return s;
    }

    // Ghi đè phương thức : diễn ra tại thời điểm runtime thông qua kế thừa

    public static void main(String[] args) {
        Polymorphirsm p = new Polymorphirsm();
        p.sum(1,2,3);

        User u = new User();
        u.login(); // gọi login của user hay teacher ????
    }
}

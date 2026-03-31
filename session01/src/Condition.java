public class Condition {

    public static void main(String[] args) {
        // IF - ELSE
        int a = 10;
        if (a > 10) { // biểu thức logic (boolean) : || , &&, !
            // thuc thi nếu điều kiện đứng
            System.out.println("a lon hon 10");
        } else {
            // thuc thi neu dieu kien sai
            System.out.println("a ko lon hon 10");

        }

        // Switch - case
        switch (a) { // bieu thuc tra ve gia trị
            case 1:
                System.out.println("làm gi khi a =1");
                break;
            case 2:
                System.out.println("lam gi khi a =2");
                break;
//                    ...
            default:
                System.out.println("lam gi khi tat ca các case đều sai");
        }
    }
}

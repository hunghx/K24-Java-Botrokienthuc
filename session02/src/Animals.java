public abstract class Animals { // lớp trừu tượng
    // có toàn bộ đặc điểm và hành vi của 1 lớp thông thưởng
    // có thêm phuowng thức trừu tượng
    private String name;
    public void printName(){
        System.out.println(name);
    }

    // phương thức abstract
    public abstract void run(); // động vật có chức năng chạy

}

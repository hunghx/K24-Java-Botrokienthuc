import java.util.*;

public class CollectionFramework {
    // Collection : là interface gốc để định nghĩa danh sách

    // List : danh sách có thứ tự (index) : ArrayList, LinkedList
    // Set : danh sách ko trùng lặp : HashSet, LinkedHashSet , TreeSet
    // Map : dạng <key - value>

    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        // các phương thức làm việc cơ bản : index
        names.add(0,"Nam");
        names.add(1,"Minh");
        names.add(2,"Khanh");
        System.out.println(names);

        System.out.println("name index = 1 "+ names.get(1)); // minh

        // thay đổi giá trị theo index
        names.set(1, "Sơn");
        System.out.println("name index = 1 "+ names.get(1)); // minh
        // xóa theo vị trí
        names.remove(1); // xóa Sơn

        // Set
        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(1); // ko thêm vào
        System.out.println(set);

        // Map <key , value> - Object(thuộc tính- giá trị)
        Map<String , String> dic = new HashMap<>();
        dic.put("apple", "quả táo");
        dic.put("banana", "quả chuỗi");
        dic.put("apple", "quả iphone"); // thay đổi giá trị của apple

        // làm việc với key
        System.out.println("Apple : "+ dic.get("apple"));
        // xóa theo key
        dic.remove("apple");
        // kiểm tra tồn tại

        // Vòng lặp duyêt collection
        for (Map.Entry<String, String> entry  : dic.entrySet()){
            System.out.println("Key : " + entry.getKey() + " Value : " + entry.getValue());
        }

        // List / collection duyệt qua iterator hoặc ListItorator
        Iterator<String> iterator = names.iterator();

        while (iterator.hasNext()){
            String name = iterator.next();
            System.out.println("Name : " + name);
            iterator.remove(); // xóa an toàn
        }
    }
}


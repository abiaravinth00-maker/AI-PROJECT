package set;
  import java.util.HashMap;
   import java.util.Map;

public class Has {
    public static void main(String[] args) {

        Map<Integer,String> map = new HashMap<>();
       map.put(1, "Apple");
           map.put(2, "Banana");
             map.put(3, "Orange");
               map.put (4, "grapes");
                  map.remove(4,"grapes");
                  map.put(1,"Banana");
                          System.out.println(map);
       System.out.println(map.get(1));
    }
}

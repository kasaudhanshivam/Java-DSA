import java.util.HashMap;
import java.util.Set;

public class UsingJCF {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("India", 5000);
        map.put("Nepal", 700);
        map.put("Yuganda", 540);
        map.put("US", 1000);
        map.put("Pakistan", 200);

        System.out.println(map);

        // To iterate in map
        // Store all the keys in Set
        Set<String> keys = map.keySet();
        // Iteration in HashMap
        for (String key : keys) {
            System.out.println(key+": " + map.get(key));
        }
    }
}
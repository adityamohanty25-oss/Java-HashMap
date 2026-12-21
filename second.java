/* Count Student Names */
import java.util.HashMap;

public class second {
    public static void main(String[] args) {

        String[] names = {
            "Rahul", "Aman", "Rahul",
            "Priya", "Rahul", "Aman"
        };

        HashMap<String, Integer> map = new HashMap<>();

        for (String name : names) {
            map.put(name, map.getOrDefault(name, 0) + 1);
        }

        System.out.println(map);
    }
}


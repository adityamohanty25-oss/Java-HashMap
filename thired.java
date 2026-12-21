/* Find the First Repeated Number */
import java.util.HashMap;

public class thired {
    public static void main(String[] args) {

        int[] arr = {4, 2, 7, 2, 5, 4, 8};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {

            if (map.containsKey(num)) {
                System.out.println("First repeated number: " + num);
                return;
            }

            map.put(num, 1);
        }

        System.out.println("No repeated number found");
    }
}

/* Find Students Who Scored More Than 75 */
import java.util.HashMap;
import java.util.Map;

public class four {
    public static void main(String[] args) {

        HashMap<String, Integer> students = new HashMap<>();

        students.put("Rahul", 85);
        students.put("Aman", 60);
        students.put("Priya", 92);
        students.put("Neha", 70);
        students.put("Rohit", 80);

        System.out.println("Students scoring above 75:");

        for (Map.Entry<String, Integer> entry : students.entrySet()) {

            if (entry.getValue() > 75) {
                System.out.println(
                    entry.getKey() + " = " + entry.getValue()
                );
            }
        }
    }
}

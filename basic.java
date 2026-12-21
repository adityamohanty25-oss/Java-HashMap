/* Same Name Multiple Times */
import java.util.HashMap;

public class basic {
    public static void main(String[] args) {

        HashMap<String, Integer> students = new HashMap<>();

        students.put("Rahul", 20);
        students.put("Aman", 21);
        students.put("Rahul", 22);
        students.put("Priya", 19);
        students.put("Rahul", 25);

        System.out.println(students);
    }
}

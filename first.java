/*Employee Salary Analyzer*/

import java.util.HashMap;
import java.util.Map;

public class first {
    public static void main(String[] args) {

        HashMap<String, Integer> employees = new HashMap<>();

        employees.put("Rahul", 30000);
        employees.put("Priya", 45000);
        employees.put("Aman", 25000);
        employees.put("Neha", 50000);
        employees.put("Rohit", 40000);

        int totalSalary = 0;
        int highestSalary = Integer.MIN_VALUE;
        String highestPaid = "";

        for (Map.Entry<String, Integer> entry : employees.entrySet()) {

            String name = entry.getKey();
            int salary = entry.getValue();

            totalSalary += salary;

            if (salary > highestSalary) {
                highestSalary = salary;
                highestPaid = name;
            }
        }

        double averageSalary = (double) totalSalary / employees.size();

        System.out.println("Total Salary: " + totalSalary);
        System.out.println("Average Salary: " + averageSalary);
        System.out.println("Highest Paid: " + highestPaid);
        System.out.println("Highest Salary: " + highestSalary);
    }
}

import java.util.HashMap;
import java.util.Map;

public class MapDemo {
  public static void main(String[] args) {

    Map<Integer, String> students = new HashMap<>();

    students.put(101, "Asha");
    students.put(102, "Rahul");
    students.put(103, "Meera");
    students.put(102, "Rohan"); // replaces Rahul

    System.out.println(students.get(101));
    System.out.println(students.containsKey(103));
    System.out.println(students.size());

    for (Map.Entry<Integer, String> entry : students.entrySet()) {
      System.out.println(entry.getKey() + " -> " + entry.getValue());
    }
  }
}

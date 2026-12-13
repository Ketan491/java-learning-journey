import java.util.ArrayList;
import java.util.List;

public class ListDemo {
  public static void main(String[] args) {
    List<String> names = new ArrayList<>();
    names.add("Vedant");
    names.add("Deepesh");
    names.add("Nishant");
    names.add("Rahul");
    System.out.println(names);
    System.out.println("First: " + names.get(0));
    System.out.println("Size: " + names.size());
    names.set(1, "Rohan");
    names.remove("Vedant");
    System.out.println(names);
    System.out.println("Has Vedant?" + names.contains("Vedant"));
  }
}

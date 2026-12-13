import java.util.HashSet;
import java.util.Set;

public class SetAndHashset {
  public static void main(String[] args) {
    Set<String> cources = new HashSet<>();
    System.out.println(cources.add("Java"));
    System.out.println(cources.add("Python"));
    System.out.println(cources.add("Java"));
    System.out.println("Set: " + cources);
    System.out.println("Cotains Java?" + cources.contains("Java"));
    System.out.println("Count" + cources.size());

  }
}

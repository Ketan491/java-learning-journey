class Animal {
  void sound() {
    System.out.println("Animal sound");
  }

}

class Dog extends Animal {
  @Override
  void sound() {
    System.out.println("Dog barks");
  }

}

class cat extends Animal {
  @Override
  void sound() {
    System.out.println("cat sound");
  }

  public class RuntimePolymorphism {
    public static void main(String[] args) {
      Animal al = new Dog();
      Animal a2 = new cat();
      al.sound();
      a2.sound();
    }
  }
}

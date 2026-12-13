class LivingThing {
  void breathe() {
    System.out.println("Breathing");
  }
}

class Animal extends LivingThing {
  void eat() {
    System.out.println("Eating");
  }
}

class dog extends Animal {
  void bark() {
    System.out.println("Bark");
  }
}

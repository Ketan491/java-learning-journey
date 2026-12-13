class ThrowExample {
  public static void main(String[] args) {
      int age = 15;
      if (age < 18){
        throw new IllegalArgumentException("age must me 18 or above");
      }
  }
}

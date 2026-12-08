public class MyHashing {

  private int seed;

  public static final int MODULO = 42;

  public MyHashing() {
    this.seed = 0;
  }

  public MyHashing(int seed) {
    this.seed = seed;
  }

  public int hash(int value) {
    int previousSeed = seed;
    seed = value;
    return previousSeed;
  }

  public int hash(char value) {
    int previousSeed = seed;
    seed = value;
    return (previousSeed + value) % MODULO;
  }

  public static int hash(String value) {
    int sum = 0;

    for (char character : value.toCharArray()) {
      sum += character;
    }

    return sum;
  }
}
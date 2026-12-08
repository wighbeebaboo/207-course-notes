/**
 * Exercise (Chapter 2: Classes) — overloading, constructors,
 * and static methods.
 */
public class MyHashing {

  /** The seed carried by this object. */
  private int seed;

  /** A shared constant used by the char-based hash. */
  public static final int MODULO = 42;

  /** Creates a MyHashing whose seed starts at 0. */
  public MyHashing() {
  }

  /**
   * Creates a MyHashing with the given starting seed.
   *
   * @param seed the initial seed value
   */
  public MyHashing(int seed) {
    this.seed = seed;
  }

  /**
   * Stores value as the new seed and returns the previous seed.
   *
   * @param value the new seed
   * @return the previous seed
   */
  public int hash(int value) {
    int previous = seed;
    seed = value;
    return previous;
  }

  /**
   * Stores value as the new seed and returns the sum of
   * the previous seed and value modulo MODULO.
   *
   * @param value the new seed, as a character
   * @return (previous seed + value) % MODULO
   */
  public int hash(char value) {
    int previous = seed;
    seed = value;
    return (previous + value) % MODULO;
  }

  /**
   * Returns the sum of the numeric codes of the characters.
   *
   * @param value the string to hash
   * @return the sum of the characters' numeric codes
   */
  public static int hash(String value) {
    int sum = 0;
    for (char c : value.toCharArray()) {
      sum += c;
    }
    return sum;
  }
}

/**
 * Demonstrates shadowing, array copying, and autoboxing.
 */
public class Gotchas {

  private String name = "";

  /**
   * Returns this object's name.
   *
   * @return the current name
   */
  public String getName() {
    return name;
  }

  /**
   * Sets this object's name.
   *
   * @param name the new name
   */
  public void setName(String name) {
    this.name = name;
  }

  /**
   * Returns an independent deep copy of a 2-D array.
   *
   * @param grid a 2-D array
   * @return a copy whose inner arrays are also copies
   */
  public static int[][] deepCopy(int[][] grid) {
    int[][] copy = new int[grid.length][];

    for (int i = 0; i < grid.length; i++) {
      copy[i] = grid[i].clone();
    }

    return copy;
  }

  /**
   * Returns whether two Integers represent the same int value.
   *
   * @param a the first value
   * @param b the second value
   * @return true if a and b hold the same int value
   */
  public static boolean sameValue(Integer a, Integer b) {
    return a.equals(b);
  }
}

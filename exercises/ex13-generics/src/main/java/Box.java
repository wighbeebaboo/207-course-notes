/**
 * Represents a generic box that stores a value of type T.
 *
 * @param <T> the type of value stored in the box
 */
public class Box<T> {

  private T item;

  /**
   * Stores item in this box.
   *
   * @param item the value to store
   */
  public void set(T item) {
    this.item = item;
  }

  /**
   * Returns the value currently stored in this box.
   *
   * @return the stored value
   */
  public T get() {
    return item;
  }

  /**
   * Returns whether this box is empty.
   *
   * @return true if no item is stored
   */
  public boolean isEmpty() {
    return item == null;
  }

  /**
   * Returns the larger of a and b.
   *
   * @param a the first value
   * @param b the second value
   * @param <T> a type that is comparable with itself
   * @return the greater value, or a if they are equal
   */
  public static <T extends Comparable<T>> T max(T a, T b) {
    if (a.compareTo(b) >= 0) {
      return a;
    }
    return b;
  }
}

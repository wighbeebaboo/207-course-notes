import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Represents a triangle of numbers with shared child nodes.
 */
public class NumberTriangle {

  private final int root;

  private NumberTriangle left;
  private NumberTriangle right;

  /**
   * Constructs a NumberTriangle with no children.
   *
   * @param root the value at the root
   */
  public NumberTriangle(int root) {
    this.root = root;
  }

  /**
   * Sets the left child.
   *
   * @param left the left child
   */
  public void setLeft(NumberTriangle left) {
    this.left = left;
  }

  /**
   * Sets the right child.
   *
   * @param right the right child
   */
  public void setRight(NumberTriangle right) {
    this.right = right;
  }

  /**
   * Returns the root value.
   *
   * @return the root value
   */
  public int getRoot() {
    return root;
  }

  /**
   * Reports whether this NumberTriangle has no children.
   *
   * @return true if both children are null
   */
  public boolean isLeaf() {
    return right == null && left == null;
  }

  /**
   * Follows the given path and returns the value at its end.
   *
   * @param path the path to follow
   * @return the root value at the end of the path
   */
  public int retrieve(String path) {
    NumberTriangle current = this;

    for (int i = 0; i < path.length(); i++) {
      if (path.charAt(i) == 'l') {
        current = current.left;
      } else {
        current = current.right;
      }
    }

    return current.root;
  }

  /**
   * Reads a NumberTriangle structure from a file.
   *
   * @param fname the file to load
   * @return the topmost NumberTriangle object
   * @throws IOException if an issue occurs while reading the file
   */
  public static NumberTriangle loadTriangle(String fname) throws IOException {
    NumberTriangle top = null;
    NumberTriangle[] previous = null;

    try (BufferedReader br = Files.newBufferedReader(Path.of(fname))) {
      String line = br.readLine();

      while (line != null) {
        String[] numbers = line.trim().split("\\s+");
        NumberTriangle[] current = new NumberTriangle[numbers.length];

        for (int i = 0; i < numbers.length; i++) {
          current[i] = new NumberTriangle(
                  Integer.parseInt(numbers[i]));
        }

        if (previous == null) {
          top = current[0];
        } else {
          for (int i = 0; i < previous.length; i++) {
            previous[i].setLeft(current[i]);
            previous[i].setRight(current[i + 1]);
          }
        }

        previous = current;
        line = br.readLine();
      }
    }

    return top;
  }

  /**
   * Loads the example triangle and prints its root value.
   *
   * @param args unused
   * @throws IOException if the file cannot be read
   */
  public static void main(String[] args) throws IOException {
    NumberTriangle mt = NumberTriangle.loadTriangle("input_tree.txt");
    System.out.println("Root of the triangle: " + mt.getRoot());
  }
}

/**
 * Represents a robot with a unique id and a name.
 */
public class Robot {

  /** Shared by all Robots: how many have been created so far. */
  private static int count = 0;

  /** This Robot's own id. */
  private final int id;

  /** This Robot's own name. */
  private final String name;

  /**
   * Creates a Robot with the given name and assigns it the next id.
   *
   * @param name this Robot's name
   */
  public Robot(String name) {
    this.name = name;
    this.id = count;
    count++;
  }

  /**
   * Returns how many Robots have been created so far.
   *
   * @return the shared Robot count
   */
  public static int getCount() {
    return count;
  }

  /**
   * Returns this Robot's id.
   *
   * @return this Robot's id
   */
  public int getId() {
    return id;
  }

  /**
   * Returns this Robot's name.
   *
   * @return this Robot's name
   */
  public String getName() {
    return name;
  }
}

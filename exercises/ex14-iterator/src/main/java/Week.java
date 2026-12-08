import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Represents a week that can be iterated over.
 */
public class Week implements Iterable<String> {

  private final String[] days = {
          "Sunday", "Monday", "Tuesday", "Wednesday",
          "Thursday", "Friday", "Saturday"
  };

  /**
   * Returns the day at the given index.
   *
   * @param i the index
   * @return the day name at that index
   */
  public String getDay(int i) {
    return days[i];
  }

  @Override
  public Iterator<String> iterator() {
    return new WeekIterator();
  }

  private class WeekIterator implements Iterator<String> {

    private int index = 0;

    @Override
    public boolean hasNext() {
      return index < days.length;
    }

    @Override
    public String next() {
      if (!hasNext()) {
        throw new NoSuchElementException();
      }

      return days[index++];
    }
  }

  /** Prints each day of the week, one per line. */
  public static void main(String[] args) {
    Week week = new Week();
    for (String day : week) {
      System.out.println(day);
    }
  }
}

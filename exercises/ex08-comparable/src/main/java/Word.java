/**
 * Represents a word that can be compared by length.
 */
public class Word implements Comparable<Word> {

  private final String text;

  /**
   * Creates a word.
   *
   * @param text the word's text
   */
  public Word(String text) {
    this.text = text;
  }

  public String getText() {
    return text;
  }

  /**
   * Compares this word with another word by length.
   *
   * @param other the word to compare with
   * @return negative, zero, or positive based on their lengths
   */
  @Override
  public int compareTo(Word other) {
    return this.text.length() - other.text.length();
  }
}

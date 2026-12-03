package counter;

/**
 * WordProcessor implementation of the {@link Counter} interface.
 *
 * <p>Provides sentence-analysis operations and keeps an encapsulated fallback
 * sentence for calls that supply {@code null}.</p>
 */
public class WordProcessor implements Counter {

    /** Text used when an analysis method receives a null argument. */
    private String text = "";

    /**
     * Returns the currently stored fallback text.
     *
     * @return the stored fallback text
     */
    public String getText() {
        return this.text;
    }

    /**
     * Updates the text used as the fallback input.
     *
     * @param text the new fallback text
     */
    public void setText(String text) {
        this.text = text;
    }

    /**
     * Counts the words in the supplied sentence.
     *
     * <p>Words are separated by whitespace. An empty or whitespace-only
     * sentence contains no words. If the argument is {@code null}, the
     * stored fallback text is used.</p>
     *
     * @param sentence the sentence whose words are to be counted, or
     *                 {@code null} to use the stored fallback text
     * @return the number of words in the sentence
     */
    @Override
    public int countWords(String sentence) {
        if (sentence == null) {
            sentence = this.text;
        }
        if (sentence == null || sentence.isBlank()) {
            return 0;
        }
        return sentence.trim().split("\\s+").length;
    }

    /**
     * Counts alphabetic letters only, ignoring spaces, punctuation, and digits.
     * If the argument is {@code null}, the stored fallback text is used.
     *
     * @param sentence the sentence whose alphabetic letters are to be counted,
     *                 or {@code null} to use the stored fallback text
     * @return the number of alphabetic letters in the sentence
     */
    @Override
    public int countLetters(String sentence) {
        if (sentence == null) {
            sentence = this.text;
        }
        if (sentence == null) {
            return 0;
        }

        int letters = 0;
        for (int i = 0; i < sentence.length(); i++) {
            if (Character.isLetter(sentence.charAt(i))) {
                letters++;
            }
        }

        return letters;
    }

    /**
     * Returns the total character length of the sentence, including spaces
     * and punctuation. If the argument is {@code null}, the stored fallback
     * text is used.
     *
     * @param sentence the sentence whose total length is to be calculated,
     *                 or {@code null} to use the stored fallback text
     * @return the total number of characters in the sentence
     */
    @Override
    public int getLength(String sentence) {
        if (sentence == null) {
            sentence = this.text;
        }
        return sentence == null ? 0 : sentence.length();
    }
}

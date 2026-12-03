package counter;

/**
 * WordProcessor implementation of the {@link Counter} interface.
 *
 * <p>Provides the sentence-analysis operations declared by {@link Counter}.
 * The stored text is used as fallback input in Step 3 when a method receives
 * {@code null}.</p>
 */
public class WordProcessor implements Counter {

    // =========================================================================
    // STEP 3: Encapsulated Fallback State
    // =========================================================================

    /** Text used when an analysis method receives a null argument. */
    private String text = "";

    /**
     * Returns the currently stored fallback text.
     *
     * @return the stored fallback text
     */
    public String getText() {
        return text;
    }

    /**
     * Updates the text used as the fallback input.
     *
     * @param text the new fallback text
     */
    public void setText(String text) {
        this.text = text;
    }

    // =========================================================================
    // STEP 2: Core Sentence Analysis Methods
    // =========================================================================

    /**
     * Counts the words in the supplied sentence.
     *
     * <p>Words are separated by whitespace. An empty or whitespace-only
     * sentence contains no words.</p>
     *
     * @param sentence the sentence whose words are to be counted
     * @return the number of words in the sentence
     */
    @Override
    public int countWords(String sentence) {
        if (sentence.isBlank()) {
            return 0;
        }
        return sentence.trim().split("\\s+").length;
    }

    /**
     * Counts alphabetic letters only, ignoring spaces, punctuation, and digits.
     *
     * @param sentence the sentence whose alphabetic letters are to be counted
     * @return the number of alphabetic letters in the sentence
     */
    @Override
    public int countLetters(String sentence) {
        int letters = 0;

        for (int i = 0; i < sentence.length(); i++) {
            char character = sentence.charAt(i);
            if (Character.isLetter(character)) {
                letters++;
            }
        }

        return letters;
    }

    /**
     * Returns the total character length of the sentence, including spaces
     * and punctuation.
     *
     * @param sentence the sentence whose total length is to be calculated
     * @return the total number of characters in the sentence
     */
    @Override
    public int getLength(String sentence) {
        return sentence.length();
    }
}

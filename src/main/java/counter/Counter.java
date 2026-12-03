package counter;

/**
 * Defines the operations available for analysing a sentence.
 *
 * <p>Implementations of this interface provide the logic for counting words,
 * counting alphabetic letters, and measuring the total character length
 * of a sentence. The interface keeps the analysis contract separate from
 * the implementation.</p>
 */
public interface Counter {

    /**
     * Counts the words in the supplied sentence.
     *
     * @param sentence the sentence whose words are to be counted
     * @return the number of words in the sentence
     */
    int countWords(String sentence);

    /**
     * Counts the alphabetic letters in the supplied sentence.
     *
     * @param sentence the sentence whose letters are to be counted
     * @return the number of alphabetic letters in the sentence
     */
    int countLetters(String sentence);

    /**
     * Calculates the total character length of the supplied sentence,
     * including spaces and punctuation.
     *
     * @param sentence the sentence whose total length is to be calculated
     * @return the total number of characters in the sentence
     */
    int getLength(String sentence);
}

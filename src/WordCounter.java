
/**
 * WordCounter.java
 * CS 315 - Milestone 3
 *
 * Performs a keyword / word frequency analysis on a text file using
 * two linear probing hash tables:
 *   - StopWordHashTable: stores stop words for fast lookup.
 *   - WordCountHashTable: stores each non-stop word and its frequency.
 *
 * The program:
 *   1. Loads stop words from a stopword file.
 *   2. Loads all words from a text file.
 *   3. Skips stop words.
 *   4. Counts how many times each remaining word appears.
 *   5. Prints the word count hash table.
 *
 * Usage (from project root, where txt files are):
 *   javac src/*.java
 *   java -cp src WordCounter stopwords.txt text.txt
 *
 * If filenames are not provided as command-line arguments, the program
 * will default to "stopwords.txt" and "text.txt".
 *
 * @author Tayan Benson
 */

import java.util.Scanner;

public class WordCounter {

    private ProbingHashTable<Integer> stopWordsHashTable;
    private ProbingHashTable<Integer> wordCountHashTable;

    /**
     * Constructor. Builds both hash tables and processes the text.
     *
     * @param stopwordsFilename name of the stopword file (e.g., "stopwords.txt")
     * @param textFilename      name of the text file to analyze (e.g., "text.txt")
     */
    public WordCounter(String stopwordsFilename, String textFilename) {
        loadStopWords(stopwordsFilename);
        processText(textFilename);
    }

    /**
     * Loads stop words from the given file into the StopWordsHashTable.
     *
     * @param filename stopword file name
     */
    private void loadStopWords(String filename) {
        String[] stopWords = FileLoader.loadText(filename);

        if (stopWords == null) {
            System.out.println("Error loading stop words from file: " + filename);
            return;
        }

        int tableSize = stopWords.length * 3;
        if (tableSize == 0) {
            tableSize = 3;
        }

        stopWordsHashTable = new ProbingHashTable<Integer>(tableSize);

        for (int i = 0; i < stopWords.length; i++) {
            String word = stopWords[i];

            KeyedItem<Integer> item = new KeyedItem<Integer>(word, i);
            stopWordsHashTable.add(item);
        }
    }

    /**
     * Processes the text file:
     * - Loads all words via FileLoader
     * - For each word, skips it if it is a stop word
     * - Otherwise, increments the count in WordCountHashTable
     *
     * @param filename text file name to analyze
     */
    private void processText(String filename) {
        String[] words = FileLoader.loadText(filename);

        if (words == null) {
            System.out.println("Error loading text from file: " + filename);
            return;
        }

        int tableSize = words.length * 3;
        if (tableSize == 0) {
            tableSize = 3;
        }

        wordCountHashTable = new ProbingHashTable<Integer>(tableSize);

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            // Skip this word if it is a stop word
            if (isStopWord(word)) {
                continue;
            }

            KeyedItem<Integer> result = wordCountHashTable.get(word);

            if (result == null) {
                KeyedItem<Integer> newItem = new KeyedItem<Integer>(word, 1);
                wordCountHashTable.add(newItem);
            } else {
                result.item = result.item + 1;
            }
        }
    }

    /**
     * Returns true if the given word is in the stop word hash table.
     *
     * @param word word to check
     * @return true if the word is a stop word, false otherwise
     */
    private boolean isStopWord(String word) {
        if (stopWordsHashTable == null || word == null) {
            return false;
        }

        KeyedItem<Integer> result = stopWordsHashTable.get(word);
        return (result != null);
    }

    /**
     * Prints the word count table.
     *
     * For this milestone, we are allowed to simply call printTable()
     * on the WordCountHashTable without sorting.
     */
    public void printWordCount() {
        if (wordCountHashTable == null) {
            System.out.println("Word count table is empty or not initialized.");
            return;
        }

        wordCountHashTable.printTable();
    }

    /**
     * Main entry point for the WordCounter program.
     *
     * Expected usage:
     * java WordCounter stopwords.txt text.txt
     */
    public static void main(String[] args) {
        String stopwordsFile;
        String textFile;

        if (args.length >= 2) {
            stopwordsFile = args[0];
            textFile = args[1];
        } else {
            System.out.println("No filenames provided as command-line arguments.");
            System.out.println("Defaulting to stopwords.txt and text.txt.");

            stopwordsFile = "stopwords.txt";
            textFile = "text.txt";

            Scanner scanner = new Scanner(System.in);
            System.out.print("Use defaults? (Y/n): ");
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("n") || answer.equals("no")) {
                System.out.print("Enter stopwords filename: ");
                stopwordsFile = scanner.nextLine().trim();

                System.out.print("Enter text filename: ");
                textFile = scanner.nextLine().trim();
            }

            scanner.close();
        }

        WordCounter wc = new WordCounter(stopwordsFile, textFile);
        wc.printWordCount();
    }
}

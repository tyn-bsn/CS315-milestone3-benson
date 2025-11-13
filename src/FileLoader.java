/**
 * FileLoader.java
 * @author Richard S. Stanbury
 * @version 1.0
 * 
 * Project: CS 315
 * 
 * Loads text from a file into a string array. It filters out characters that are not
 * letters or numbers with all strings in lowercase.
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;


public class FileLoader {


    /**
     * Loads text from a file into a string array.
     * Filters out non-alphanumeric characters and converts to lowercase.
     * @param filename - name of the file to load
     * @return array of strings that were found in the file.
     */
    public static String [] loadText(String filename) {
         try {
            BufferedReader in = new BufferedReader(new FileReader(filename));	
            ArrayList<String> wordList = new ArrayList<String>();
            String tmpStr; 
            
            //Read the next line from the file.
            while ((tmpStr = in.readLine()) != null) {			
                
                //Filter out non-alphanumeric characters
                String filteredString = tmpStr.replaceAll("[^a-zA-Z0-9 ]", " ");

                //Split line into words based on whitespace
                String[] newWords = filteredString.split("\\s+");

                //Add words to list if longer than 2 characters
                for (String word : newWords) {
                    if (word != null && word.length() > 2) 
                    {
                         wordList.add(word.toLowerCase().trim());                         
                    }
                }              
            }            	
            in.close();  //close buffer

            //Convert to array and return
            return wordList.toArray(new String[0]);

        } catch(Exception e) {
            e.printStackTrace();
            return null;
        }        
    }   

    
    public static void main(String[] args) 
    {
        //Test FileLoader for the stopwords.txt            
        System.out.println("Loading stopwords.txt...");
        String [] words = FileLoader.loadText("stopwords.txt");
        for (String word : words) {            
            System.out.println(word);            
        }
        System.out.println("Words from stopwords.txt:" + words.length);
        
        //Test FileLoader for text.txt
        System.out.println("Loading text.txt...");
        words = FileLoader.loadText("text.txt");
        for (String word : words) {
            System.out.println(word);
        }
        
        System.out.println("Words from text.txt:" + words.length); 	    
    }
    
}

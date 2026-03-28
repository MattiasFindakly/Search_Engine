package com.searchengine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

public class Indexer {

    public Indexer (List<SearchDocument> docs){
        documents = docs;
    }
    //Used to get the list with all of the documents
    List<SearchDocument> documents;
    LinkedList <String> tokens = new LinkedList<String>();
    HashMap<String, List<String>> inverted_index = new HashMap<String, List<String>>();
    ArrayList<String> term_list = new ArrayList<String>();
    HashSet<String> terms = new HashSet<String>();
   
    public void tokenize (){
         //do a for all loop that goes through each document, turns it into lower case characters and splits all words
        //turns them into tokens and into a list.
        for(SearchDocument doc : documents){
            String[] words = doc.getContent().toLowerCase().split("\\s+");// ("\\s+") is used to split when there is a space and line change
            for(String word : words){
                tokens.add(word);

            }
        }
    }

    // Combine the tokens into a list of unique terms
    public void Terms(){
        for(String token : tokens){
            terms.add(token);//remove duplicates and put into a list

        }
    }

   public void buildIndex(){
        /**
        * loop through each term then loop through each document to see if the term is a part of the doc.
        * if it is then add the docs URL to term_list
        */
        for(String term : terms){
            for(SearchDocument doc : documents){
                if(doc.getContent().contains(term)){
                term_list.add(doc.getPath());
                }
            } 
            // add the term and it's list of URL's to the list inverted_index
            inverted_index.put(term, term_list);
            term_list = new ArrayList<>(); //reset term_list so that it can go through the for loop again. 
        }
    }    

}

package com.searchengine;

import java.io.IOException;
import java.util.*;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
//class for website 
public class Crawler {
    //LinkedList for queue system
    Queue <String> toVisit = new LinkedList<String>();
    //HashSet for zero duplication
    Set <String> visited = new HashSet<>();
    //For saved documents
    List <SearchDocument> documents = new ArrayList<>();

    public List<SearchDocument> getDocument(){
        return documents;
    }

    //Constructor for crawler
    public Crawler(String startURL){
        toVisit.add(startURL);
    }
    //Method declaration 
    public void crawl(int maxPages){
        int count = 0;
        //loop as long as there is a URL to visit and the maxPages isn't reached
        while (!toVisit.isEmpty() && count != maxPages){
            //poll() is used to retrieve and remove head of a list
            String URL = toVisit.poll(); //saved in String called URL
            visited.add(URL); //Saved URL added to visited 

            //IOException is thrown if a website was not found
            try{
                //Using jsoup to extract title and text in website 
                Document doc = Jsoup.connect(URL).get();
                String title = doc.title();
                String text = doc.text();

                // Create a SearchDocument and add it to the list
                SearchDocument newDoc = new SearchDocument(title, URL, text);
                documents.add(newDoc);
                count++;
                Elements links = doc.select("a[href]"); //Used to extract links from a page
                
                //for each loop that goes through each link in a website 
                for (Element link : links){
                    String abshref = link.attr("abs:href"); // Extract URL with .attr("abs:href")
                    // only add to toVisit if the link starts with http and isn't already visited
                    if(abshref.startsWith("http") && !visited.contains(abshref)){ 
                        toVisit.add(abshref);
                    }
                    
                }

                
            }catch (IOException ex) {
                System.out.println("Site not found.");
            }
        }
    }

}



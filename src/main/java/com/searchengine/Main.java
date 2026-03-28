package com.searchengine;


public class Main 
{
    public static void main( String[] args ){
        Crawler crawler = new Crawler ("https://sv.wikipedia.org/wiki/Nicaragua");
        crawler.crawl(50);
        System.out.println(crawler.getDocument().size());
    

        Indexer indexer = new Indexer(crawler.getDocument());
        indexer.tokenize();
        indexer.Terms();
        indexer.buildIndex();
        System.out.println(indexer.inverted_index.size());
    }
}

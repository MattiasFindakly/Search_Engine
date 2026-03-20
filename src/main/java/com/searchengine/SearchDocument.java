package com.searchengine;

public class SearchDocument {
    String name; 
    String path; 
    String content; 
    
    public SearchDocument (String name, String path, String content){
        this.name = name;
        this.path = path;
        this.content = content;
    }

    public String getName(){
        return name;
    }

    public String getPath(){
       return path;
    }

    public String getContent(){
        return content;
    }
}

package com.example.moviedescription.model;

public class MovieResponse {

    private String title;
    private Integer releaseYear;
    private String description;

    public MovieResponse(String title, Integer releaseYear, String description){
        this.title = title;
        this.releaseYear = releaseYear;
        this.description = description;
    }

    public String getTitle(){
        return title;
    }

    public Integer getReleaseYear(){
        return releaseYear;
    }

    public String getDescription(){
        return description;
    }


}

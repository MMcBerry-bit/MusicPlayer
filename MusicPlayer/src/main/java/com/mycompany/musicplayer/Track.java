package com.mycompany.musicplayer;
        
public class Track {
    private String title;
    private String artist;
    private String streamUrl;
    private String artworkUrl;
    private int duration;
    
    public Track(String title, String artist, String streamUrl, String artworkUrl, int duration){
        this.title = title;
        this.artist = artist;
        this.streamUrl = streamUrl;
        this.artworkUrl = artworkUrl;
        this.duration = duration;
    }
    
    public String getTitle()        { return title; }
    public String getArtist()       { return artist; }
    public String getStreamUrl()    { return streamUrl; }
    public String getArtworkUrl()   { return artworkUrl; }
    public int getDuration()        { return duration; }   
    
    @Override
    public String toString() { return artist + " - " + title; }
}
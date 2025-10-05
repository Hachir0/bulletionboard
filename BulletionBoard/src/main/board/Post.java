package main.board;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Post {
    private static int counter = 0;
    private int id;
    private String title;
    private String text;
    private String author;
    // private String user;
    private String time;

    public Post(String title, String text, String author) {
        this.id = ++counter;
        this.title = title;
        this.text = text;
        this.author = author;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        this.time = LocalDateTime.now().format(formatter);
        
    }
    public int getId(){return id;}
    // public String getUser(){return user;}
    public String getTitle() { return title; }
    public String getText() { return text; }
    public String getAuthor() { return author; }
    public String getTime() { return time; }
}

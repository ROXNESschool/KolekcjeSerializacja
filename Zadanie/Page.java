package org.example;

import java.io.Serializable;

public class Page implements Serializable {
    String title;
    String url;
    String timestamp;

    Page(String title, String url, String timestamp) {
        this.title = title;
        this.url = url;
        this.timestamp = timestamp;
    }

    public String toString() {
        return "Title: " + title + "\nURL: " + url + "\ntimestamp: " + timestamp;
    }
}

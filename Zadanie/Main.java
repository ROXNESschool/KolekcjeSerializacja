package org.example;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Stack;

public class Main {
    private static Stack<Page> history = new Stack<>();

    public static void main(String[] args) {
        goToPage("test", "test", LocalDateTime.now().toString());
        goToPage("test2", "test2", LocalDateTime.now().toString());
        goBack();
        save();
        load();
    }

    private static void goToPage(String title, String url, String timestamp) {
        history.add(new Page(title, url, timestamp));
    }

    private static void goBack() {
        history.pop();
        System.out.println(history.peek().toString());
    }

    private static void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("session.ser"))) {
            oos.writeObject(history);
            System.out.println("History saved");
        } catch (IOException e) {
            System.out.println("error while writing to a file");
        }
    }

    private static void load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("session.ser"))) {
            history = (Stack<Page>) ois.readObject();
            System.out.println("History loaded");
            System.out.println("Current Page:\n" + history.peek().toString());
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("error while reading from a file");
        }
    }
}

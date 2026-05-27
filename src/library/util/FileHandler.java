package library.util;

import library.model.Book;

import java.io.*;
import java.util.Map;

public class FileHandler {

    private static final String FILE_PATH = "library_data.txt";

    public static void saveBooks(Map<String, Book> books) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Book book : books.values()) {
                writer.write(book.getBookId() + "," +
                        book.getTitle() + "," +
                        book.getAuthor() + "," +
                        book.getGenre() + "," +
                        book.isAvailable());
                writer.newLine();
            }
            System.out.println("  [Info] Data saved to file successfully.");
        } catch (IOException e) {
            System.out.println("  [Error] Failed to save data: " + e.getMessage());
        }
    }

    public static void loadBooks(Map<String, Book> books) {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    Book book = new Book(parts[0], parts[1], parts[2], parts[3]);
                    book.setAvailable(Boolean.parseBoolean(parts[4]));
                    books.put(parts[0], book);
                }
            }
            System.out.println("  [Info] Data loaded from file.");
        } catch (IOException e) {
            System.out.println("  [Error] Failed to load data: " + e.getMessage());
        }
    }
}

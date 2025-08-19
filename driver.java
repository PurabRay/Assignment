import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class driver {
    public static void main(String[] args) {
        String filePath = "data.csv"; 
        List<Book> books = DatasetReader.readDataset(filePath);

        
        for (Book book : books) {
            book.printDetails();
        }
    }


    public static int getTotalBooksByAuthor(List<Book> books, String author) {
        int count = 0;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                count++;
            }
        }
        return count;
    }

    public static void printAllAuthors(List<Book> books) {
        Set<String> authors = new HashSet<>();
        for (Book book : books) {
            authors.add(book.getAuthor());
        }
        System.out.println("All authors:");
        for (String author : authors) {
            System.out.println(author);
        }
    }


    public static List<String> getBookNamesByAuthor(List<Book> books, String author) {
        List<String> bookNames = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                bookNames.add(book.getTitle());
            }
        }
        return bookNames;
    }


    public static List<Book> getBooksByUserRating(List<Book> books, double rating) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getUserRating() == rating) {
                result.add(book);
            }
        }
        return result;
    }

    public static Map<String, Integer> getBookPricesByAuthor(List<Book> books, String author) {
        Map<String, Integer> bookPrices = new HashMap<>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                bookPrices.put(book.getTitle(), book.getPrice());
            }
        }
        return bookPrices;
    }
}
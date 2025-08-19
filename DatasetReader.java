import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DatasetReader {
    public static List<Book> readDataset(String filePath) {
        List<Book> books = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(filePath))) {
            if (sc.hasNextLine()) {
                sc.nextLine(); 
            }
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = parseCsvLine(line);
                if (data.length == 7) {
                    try {
                        String title = data[0];
                        String author = data[1];
                        double userRating = Double.parseDouble(data[2]);
                        int reviews = Integer.parseInt(data[3]);
                        int price = Integer.parseInt(data[4]);
                        int year = Integer.parseInt(data[5]);
                        String genre = data[6].trim();
                        books.add(new Book(title, author, userRating, reviews, price, year, genre));
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format in line: " + line);
                    }
                } else {
                    System.out.println("Malformed line skipped: " + line);
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return books;
    }

    private static String[] parseCsvLine(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder curVal = new StringBuilder();
        boolean inQuotes = false;
        for (char ch : line.toCharArray()) {
            if (ch == '"') {
                inQuotes = !inQuotes;
            } else if (ch == ',' && !inQuotes) {
                result.add(curVal.toString().trim());
                curVal = new StringBuilder();
            } else {
                curVal.append(ch);
            }
        }
        result.add(curVal.toString().trim());
        return result.toArray(new String[0]);
    }
}
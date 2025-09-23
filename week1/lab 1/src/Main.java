import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Nhập dữ liệu
        try (Scanner sc = new Scanner(System.in)) {
            // Nhập dữ liệu
            System.out.println("Enter your content:");
            String input = sc.nextLine().toLowerCase().trim();
            
            // Gọi hàm xử lý
            Map<String, Integer> wordCount = LetterCharacterCount.countWords(input);
            Map<Character, Integer> charCount = LetterCharacterCount.countCharacters(input);
            
            // Xuất kết quả
            System.out.println(wordCount);
            System.out.println(charCount);
        }
    }
}

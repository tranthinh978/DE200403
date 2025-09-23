import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class LetterCharacterCount {

    // Đếm từ
    public static Map<String, Integer> countWords(String text) {
        Map<String, Integer> wordMap = new HashMap<>();
        StringTokenizer tokenizer = new StringTokenizer(text, " ");
        while (tokenizer.hasMoreTokens()) {
            String word = tokenizer.nextToken();
            wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
        }
        return wordMap;
    }

    // Đếm ký tự
    public static Map<Character, Integer> countCharacters(String text) {
        Map<Character, Integer> charMap = new HashMap<>();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                charMap.put(c, charMap.getOrDefault(c, 0) + 1);
            }
        }
        return charMap;
    }
}

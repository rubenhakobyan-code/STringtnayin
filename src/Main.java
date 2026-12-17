import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String line = "We are living in an yellow submarine. We don't  have anything";

        System.out.println(concat("hello", "world"));
        System.out.println(concat(1, 2, "hello"));
        System.out.println(concat("1", 2, "hello"));
        System.out.println(concat("hello", 1, 2, "world"));

        printWords("We are living in");

        System.out.println(reverse("sample"));

        System.out.println(countSubString(line, "in"));

        System.out.println(toUpper("hello world"));
        System.out.println(toUpper(new StringBuilder("hello world")));

        System.out.println(removeA(line));
        System.out.println(removeA(new StringBuilder(line)));

        System.out.println(replaceA(line));

        System.out.println(longestWord(line));

        System.out.println("index " + firstIndex(line, "a"));

        printSubLine("hello world", 4);
        printSubLine(new StringBuilder("hello world"), 4);

        System.out.println(isNotEmpty("hello"));
        System.out.println(isNotEmpty(""));
        System.out.println(isNotEmpty(null));

        System.out.println(longestPart("We, are, living, in an, yellow, submarine, We don't,  have anything"));

        readAndFill();
    }

    // 1. String concatenation
    static String concat(String a, String b) {
        return a + b;
    }

    static String concat(int a, int b, String text) {
        return a + b + text;
    }

    static String concat(String a, int b, String text) {
        return a + b + text;
    }

    static String concat(String a, int b, int c, String d) {
        return a + b + c + d;
    }

    // 2. amen bar nor toghic
    static void printWords(String text) {
        System.out.println(text.replace(" ", "\n"));
    }

    // 3. shur tal tox@
    static String reverse(String text) {
        String result = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            result = result + text.charAt(i);
        }
        return result;
    }

    // 4. qani angam e handipum token-@
    static int countSubString(String line, String token) {
        int count = 0;
        int index = line.indexOf(token);
        while (index != -1) {
            count++;
            index = line.indexOf(token, index + 1);
        }
        return count;
    }

    // 5. mecatar String-ov
    static String toUpper(String text) {
        return text.toUpperCase();
    }

    // 5. mecatar StringBuilder-ov
    static StringBuilder toUpper(StringBuilder text) {
        for (int i = 0; i < text.length(); i++) {
            text.setCharAt(i, Character.toUpperCase(text.charAt(i)));
        }
        return text;
    }

    // 6. kardal tox@, ete 20-ic karch e, lracnel *-ov
    static void readAndFill() {
        System.out.print("text: ");
        String text = scanner.nextLine();
        while (text.length() < 20) {
            text = text + "*";
        }
        System.out.println(text);
    }

    // 7. hanel bolor "a"-ery String-ov
    static String removeA(String text) {
        return text.replace("a", "");
    }

    // 7. hanel bolor "a"-ery StringBuilder-ov
    static StringBuilder removeA(StringBuilder text) {
        for (int i = text.length() - 1; i >= 0; i--) {
            if (text.charAt(i) == 'a') {
                text.deleteCharAt(i);
            }
        }
        return text;
    }

    // 8. "a"-ery poxarinel "*"-ov
    static String replaceA(String text) {
        return text.replace('a', '*');
    }

    // 9. amenaerkar bar@
    static String longestWord(String text) {
        String[] words = text.split(" ");
        String longest = "";
        for (String word : words) {
            word = word.replace(".", "");
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }

    // 10. arajin angam vor indeqsum e handipum c-n
    static int firstIndex(String text, String c) {
        return text.indexOf(c);
    }

    // 11. tpel sksbic minchev n-rd indeqs@ String-ov
    static void printSubLine(String line, int n) {
        System.out.println(line.substring(0, n + 1));
    }

    // 11. tpel sksbic minchev n-rd indeqs@ StringBuilder-ov
    static void printSubLine(StringBuilder line, int n) {
        System.out.println(line.substring(0, n + 1));
    }

    // 12. stugel, vor datark chi ev null chi
    static boolean isNotEmpty(String text) {
        return text != null && !text.isEmpty();
    }

    // 13. bajanel ","-ov ev gtnel amenaerkar mas@
    static String longestPart(String text) {
        String[] parts = text.split(",");
        String longest = "";
        for (String part : parts) {
            part = part.trim();
            if (part.length() > longest.length()) {
                longest = part;
            }
        }
        return longest;
    }
}

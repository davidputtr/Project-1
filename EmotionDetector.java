import java.util.*;

public class EmotionDetector {

    private static final Map<String, String> emotionMap = new HashMap<>();
    private static final Map<String, String> emojiMap = new HashMap<>();

    static {
        // Keywords and corresponding emotions
        emotionMap.put("happy", "joy");
        emotionMap.put("glad", "joy");
        emotionMap.put("joyful", "joy");
        emotionMap.put("sad", "sadness");
        emotionMap.put("unhappy", "sadness");
        emotionMap.put("cry", "sadness");
        emotionMap.put("angry", "anger");
        emotionMap.put("mad", "anger");
        emotionMap.put("furious", "anger");
        emotionMap.put("tired", "fatigue");
        emotionMap.put("sleepy", "fatigue");
        emotionMap.put("exhausted", "fatigue");
        emotionMap.put("excited", "excitement");
        emotionMap.put("thrilled", "excitement");

        // Emojis for each emotion
        emojiMap.put("joy", "😊");
        emojiMap.put("sadness", "😢");
        emojiMap.put("anger", "😠");
        emojiMap.put("fatigue", "😴");
        emojiMap.put("excitement", "🥳");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input;

        System.out.println("Welcome to Emotion Detector!");
        System.out.println("Type a sentence describing your feelings or type 'exit' to quit.");

        while (true) {
            System.out.print("\nYour input: ");
            input = scanner.nextLine().toLowerCase();

            if (input.equals("exit")) {
                System.out.println("Goodbye! Take care! 👋");
                break;
            }

            detectEmotion(input);
        }

        scanner.close();
    }

    private static void detectEmotion(String input) {
        Map<String, Integer> emotionCount = new HashMap<>();

        // Split sentence into words
        String[] words = input.replaceAll("[^a-zA-Z ]", "").split("\\s+");

        for (String word : words) {
            if (emotionMap.containsKey(word)) {
                String emotion = emotionMap.get(word);
                emotionCount.put(emotion, emotionCount.getOrDefault(emotion, 0) + 1);
            }
        }

        if (emotionCount.isEmpty()) {
            System.out.println("No recognizable emotion found 🤷‍♂️");
            return;
        }

        // Find dominant emotion
        String dominantEmotion = Collections.max(emotionCount.entrySet(), Map.Entry.comparingByValue()).getKey();
        String emoji = emojiMap.getOrDefault(dominantEmotion, "");

        System.out.println("Detected emotion: " + dominantEmotion.toUpperCase() + " " + emoji);
    }
}

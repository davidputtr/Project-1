import java.util.Scanner;

public class EmojiMoodResponder {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input;

        System.out.println("Welcome to Emoji Mood Responder!");
        System.out.println("Type your mood or type 'exit' to quit.");

        while (true) {
            System.out.print("\nHow are you feeling today? ");
            input = scanner.nextLine().toLowerCase();

            if (input.equals("exit")) {
                System.out.println("Goodbye! Have a great day! 👋");
                break;
            }

            respondToMood(input);
        }

        scanner.close();
    }

    public static void respondToMood(String input) {
        if (input.contains("happy")) {
            System.out.println("You seem cheerful! 😊");
        } else if (input.contains("sad")) {
            System.out.println("Cheer up! Here’s a virtual hug 🤗");
        } else if (input.contains("angry")) {
            System.out.println("Take a deep breath 😤");
        } else if (input.contains("tired")) {
            System.out.println("Rest well 😴");
        } else if (input.contains("excited")) {
            System.out.println("Let’s celebrate! 🥳");
        } else {
            System.out.println("Hmm, I’m not sure how to respond to that 🤔");
        }
    }
}

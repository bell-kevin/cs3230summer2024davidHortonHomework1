import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ChatBot {
    private final List<QuestionAnswerPair> qaPairs;

    public ChatBot() {
        qaPairs = new ArrayList<>();
        qaPairs.add(new QuestionAnswerPair("How are you?", "I'm a bot, I don't have feelings, but I'm functioning as expected!"));
        qaPairs.add(new QuestionAnswerPair("What is your favorite color?", "I don't have eyes to see colors."));
        qaPairs.add(new QuestionAnswerPair("Tell me a joke.", "Why don't scientists trust atoms? Because they make up everything!"));
        qaPairs.add(new QuestionAnswerPair("What's the weather like today?", "I'm not connected to the internet, so I can't check."));
        qaPairs.add(new QuestionAnswerPair("Who is your creator?", "I was created by a Java programmer."));
        qaPairs.add(new QuestionAnswerPair("What is your name?", "I am a chatbot, I don't have a personal name."));
        qaPairs.add(new QuestionAnswerPair("Can you tell me a fact?", "Did you know? The Eiffel Tower can be 15 cm taller during the summer due to the expansion of the iron on hot days."));
        qaPairs.add(new QuestionAnswerPair("What is the meaning of life?", "As a program, I don't have personal experiences, but many humans find meaning in connection with others, exploring interests, and pursuing goals."));
        qaPairs.add(new QuestionAnswerPair("Do you sleep?", "As a program, I don't require sleep like humans do."));
        qaPairs.add(new QuestionAnswerPair("Can you eat?", "As a program, I don't require food or drink."));
    }

    public void startChat() {
        Scanner scanner = new Scanner(System.in);
        String question;

        System.out.println("Hello! Ask me a question or press 'q' to quit.");

        while (true) {
            System.out.print("You: ");
            question = scanner.nextLine();

            if ("q".equalsIgnoreCase(question)) {
                System.out.println("Goodbye!");
                break;
            }

            String response = getResponse(question);
            System.out.println("Bot: " + response);
        }

        scanner.close();
    }

    private String getResponse(String question) {
        for (QuestionAnswerPair qaPair : qaPairs) {
            if (qaPair.getQuestion().equalsIgnoreCase(question)) {
                return qaPair.getAnswer();
            }
        }

        return "Sorry, I don't understand that question.";
    }
}
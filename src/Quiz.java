import java.io.*;
import java.util.*;

public class Quiz {
    private List<Question> questions = new ArrayList<>();

    // Load questions from text file
    public void loadQuestions(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                String questionText = parts[0];
                String[] options = Arrays.copyOfRange(parts, 1, 5);
                int answer = Integer.parseInt(parts[5]);
                questions.add(new Question(questionText, options, answer));
            }
        } catch (Exception e) {
            System.out.println("Error loading questions: " + e.getMessage());
        }
    }

    // Start the quiz
    public void start() {
        Scanner sc = new Scanner(System.in);
        int score = 0;

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println((i + 1) + ". " + q.getQuestion());
            String[] opts = q.getOptions();
            for (int j = 0; j < opts.length; j++) {
                System.out.println((j + 1) + ". " + opts[j]);
            }

            System.out.print("Your answer: ");
            int ans = sc.nextInt();
            if (ans == q.getAnswer()) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! Correct answer: " + q.getOptions()[q.getAnswer() - 1] + "\n");
            }
        }

        System.out.println("Quiz finished! Your score: " + score + "/" + questions.size());
    }
}

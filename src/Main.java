public class Main {
    public static void main(String[] args) {
        Quiz quiz = new Quiz();
        quiz.loadQuestions("questions.txt"); // Make sure file is in root folder
        quiz.start();
    }
}

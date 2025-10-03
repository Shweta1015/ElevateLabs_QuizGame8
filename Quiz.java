import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Quiz {
    private final List<Question> questions = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);

    public Quiz(){
        loadSampleQuestions();
    }
    private void loadSampleQuestions(){
        questions.add(new Question(
                "Which data structure uses LIFO (Last In First Out)?",
                new String[]{"Array", "Queue", "Stack", "None of the above"},
                3
        ));

        questions.add(new Question(
                "Which data type is non primitive?",
                new String[]{"int", "char", "String", "None of the above"},
                3
        ));

        questions.add(new Question(
                "What is the output of a method that does not return anything?",
                new String[]{"void", "null", "None", "String"},
                1
        ));

        questions.add(new Question(
                "Which loop guarantees execution at least once?",
                new String[]{"for", "while", "foreach", "do-while"},
                4
        ));

        questions.add(new Question(
                "What is the byte size of Short in java?",
                new String[]{"1", "2", "4", "8"},
                2
        ));
    }

    public void start(){
        System.out.println("Welcome to the Online Quiz App!");
        boolean keepRunning = true;
        while (keepRunning){
            runQuiz();
            System.out.print("\nDo you want to retry the quiz? (Y/N): ");
            String ans = sc.nextLine().trim();
            keepRunning = ans.equalsIgnoreCase("y");
        }
        System.out.println("Thank you for playing!");
    }

    private void runQuiz(){
        int score = 0;
        List<Integer> userAnswers = new ArrayList<>(questions.size());

        System.out.println("\n---- Quiz Start ----");
        int qNo = 1;
        for (Question q : questions){
            System.out.println("\nQuestion "+ qNo +": "+ q.getPrompt());
            String[] opts = q.getOptions();
            for (int i = 0; i < opts.length; i++){
                System.out.printf(" %d. %s%n", i+1, opts[i]);
            }

            int userChoice = readChoice();
            userAnswers.add(userChoice);
            if (q.isCorrect(userChoice)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.printf("Wrong! (Correct answer: %d. %s)%n",
                        q.getCorrectOption(), q.getOptions()[q.getCorrectOption() - 1]);
            }
            qNo++;
        }
        showResult(score, userAnswers);
    }

    private int readChoice(){
        while (true){
            System.out.println("Your answer (1-4): ");
            String line = sc.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= 4) return choice;
            } catch (NumberFormatException ignored){}
            System.out.println("Invalid choice. Please enter a number between 1 and 4.");
        }
    }

    private void showResult(int score, List<Integer> userAnswers){
        System.out.println("\n--- Quiz Result ---");
        System.out.printf("Score: %d out of %d%n", score, questions.size());
        double percent = (score * 100.0) / questions.size();
        System.out.printf("Percentage: %.2f%%%n", percent);

        System.out.println("\nDetailed Review:");
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.printf("Q%d: %s%n", i + 1, q.getPrompt());
            System.out.printf(" Your answer: %d. %s%n", userAnswers.get(i), q.getOptions()[userAnswers.get(i) - 1]);
            System.out.printf(" Correct answer: %d. %s%n", q.getCorrectOption(), q.getOptions()[q.getCorrectOption() - 1]);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        new Quiz().start();
    }

}

public class Question {
    private final String prompt;
    private final String[] options;
    private final int correctOption;

    public Question(String prompt, String[] options, int correctOption){
        if (options == null || options.length != 4)
            throw new IllegalArgumentException("Exactly 4 options are required.");

        if (correctOption < 1 || correctOption > 4)
            throw new IllegalArgumentException(("correct Option must be between 1 and 4."));

        this.prompt = prompt;
        this.options = options;
        this.correctOption = correctOption;
    }

    public String getPrompt(){
        return prompt;
    }
    public String[] getOptions(){
        return options;
    }
    public int getCorrectOption(){
        return correctOption;
    }

    public boolean isCorrect(int userChoice){
        return userChoice == correctOption;
    }
}

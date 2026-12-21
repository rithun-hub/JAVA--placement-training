abstract class Question {

    String questionText;
    final int marks;

    Question(String questionText, int marks) {
        this.questionText = questionText;
        this.marks = marks;
    }

    abstract void evaluateAnswer();

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + marks);
    }
}

class MCQQuestion extends Question {

    MCQQuestion(String text, int marks) {
        super(text, marks);
    }

    void evaluateAnswer() {
        System.out.println("MCQ evaluated automatically");
    }
}

class DescriptiveQuestion extends Question {

    DescriptiveQuestion(String text, int marks) {
        super(text, marks);
    }

    void evaluateAnswer() {
        System.out.println("Descriptive answer evaluated manually");
    }
}

public class Examination {

    public static void main(String[] args) {

        MCQQuestion m = new MCQQuestion("What is Java?", 5);

        DescriptiveQuestion d = new DescriptiveQuestion(
            "Explain OOP concepts", 10
        );

        m.displayQuestion();
        m.evaluateAnswer();

        System.out.println();

        d.displayQuestion();
        d.evaluateAnswer();
    }
}
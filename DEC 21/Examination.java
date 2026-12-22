abstract class Question {
    String text;
    final int marks;
    Question(String text, int marks) {
        this.text = text;
        this.marks = marks;
    }
    abstract void evaluate(String answer);
    void display() {
        System.out.println("Question: " + text);
        System.out.println("Maximum marks: " + marks);
    }
}
class MultipleChoiceQuestion extends Question {
    String correctAnswer;
    MultipleChoiceQuestion(String text, int marks, String correctAnswer) {
        super(text, marks);
        this.correctAnswer = correctAnswer;
    }
    void evaluate(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) {
            System.out.println("Correct! You earned " + marks + " marks.");
        } else {
            System.out.println("Incorrect. You earned 0 marks.");
        }
    }
}
class DescriptiveQuestion extends Question {
    DescriptiveQuestion(String text, int marks) {
        super(text, marks);
    }
    void evaluate(String answer) {
        System.out.println("Answer submitted for teacher evaluation.");
    }
}
public class Examination {
    public static void main(String[] args) {
        Question q1 = new MultipleChoiceQuestion(
                "What is 2 + 2?", 2, "4");
        Question q2 = new DescriptiveQuestion(
                "Explain Java inheritance.", 5);
        q1.display();
        q1.evaluate("4");
        System.out.println();
        q2.display();
        q2.evaluate("Inheritance lets one class use another class's features.");
    }
}
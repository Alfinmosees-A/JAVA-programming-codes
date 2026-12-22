abstract class Question {
    String text;
    final int marks;
    Question(String text, int marks) { this.text = text; this.marks = marks; }
    abstract void evaluate(String answer);
    void display() { System.out.println("Question: " + text + " (Maximum marks: " + marks + ")"); }
}
class MultipleChoiceQuestion extends Question {
    String correctAnswer;
    MultipleChoiceQuestion(String text, int marks, String correctAnswer) { super(text, marks); this.correctAnswer = correctAnswer; }
    void evaluate(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) System.out.println("Correct. Marks: " + marks);
        else System.out.println("Incorrect. Marks: 0");
    }
}
class DescriptiveQuestion extends Question {
    DescriptiveQuestion(String text, int marks) { super(text, marks); }
    void evaluate(String answer) { System.out.println("Answer submitted for manual evaluation: " + answer); }
}
public class Q3OnlineExamination {
    public static void main(String[] args) {
        Question q1 = new MultipleChoiceQuestion("What is 2 + 2?", 2, "4");
        Question q2 = new DescriptiveQuestion("Explain inheritance.", 5);
        q1.display(); q1.evaluate("4"); q2.display(); q2.evaluate("One class can use another class's features.");
    }
}

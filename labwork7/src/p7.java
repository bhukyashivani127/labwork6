// Enum to represent result
enum Result {
    CORRECT,
    WRONG,
    NOT_ANSWERED
}
class Quiz {
    char[] correctAnswers = {'C', 'A', 'B', 'D'};
    void grade(String[] submitted) {

        int correctCount = 0;
        int wrongCount = 0;

        System.out.println("QUESTION  SUBMITTED  CORRECT  RESULT");

        for (int i = 0; i < correctAnswers.length; i++) {

            char submittedAns = submitted[i].charAt(0);
            char correctAns = correctAnswers[i];

            Result result;

            if (submittedAns == 'X') {
                result = Result.NOT_ANSWERED;
            } 
            else if (submittedAns == correctAns) {
                result = Result.CORRECT;
                correctCount++;
            } 
            else {
                result = Result.WRONG;
                wrongCount++;
            }

            System.out.println((i+1) + "          " 
                    + submittedAns + "          " 
                    + correctAns + "       " 
                    + result);
        }

        System.out.println("\nNo. of correct answers: " + correctCount);
        System.out.println("No. of wrong answers: " + wrongCount);

        if (correctCount >= 2) {
            System.out.println("The candidate passed.");
        } else {
            System.out.println("The candidate failed.");
        }
    }
}

public class p7 {
    public static void main(String[] args) {

        // Example input: java Main C B B D
        Quiz q = new Quiz();
        q.grade(args);
    }
}

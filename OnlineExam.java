
import java.util.*;

class OnlineExam {

    static class Question {
        String question;
        String a, b, c, d;
        String answer;

        Question(String question, String a, String b,
                 String c, String d, String answer) {
            this.question = question;
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
            this.answer = answer.toUpperCase();
        }

        void display() {
            System.out.println(question);
            System.out.println("A. " + a);
            System.out.println("B. " + b);
            System.out.println("C. " + c);
            System.out.println("D. " + d);
        }
    }

    // ArrayList to store questions
    static ArrayList<Question> questions = new ArrayList<>();

    // HashMap to store student IDs and scores
    static HashMap<Integer, Integer> scores = new HashMap<>();

    // HashSet to store unique student IDs
    static HashSet<Integer> registered = new HashSet<>();

    // Queue to maintain waiting list
    static Queue<Integer> waiting = new LinkedList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Add sample questions
        questions.add(new Question(
            "1. Which language is platform independent?",
            "C", "Java", "Python", "C++", "B"));

        questions.add(new Question(
            "2. Which collection stores unique elements?",
            "ArrayList", "LinkedList", "HashSet", "Queue", "C"));

        questions.add(new Question(
            "3. Which follows FIFO?",
            "Stack", "Queue", "TreeMap", "HashMap", "B"));

        int choice;

        do {
            System.out.println("\n===== ONLINE EXAMINATION SYSTEM =====");
            System.out.println("1. Register Student");
            System.out.println("2. Add Question");
            System.out.println("3. Display Questions");
            System.out.println("4. Conduct Examination");
            System.out.println("5. Display Results");
            System.out.println("6. Display All Registered Students");
            System.out.println("7. Display Waiting List");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    registerStudent();
                    break;

                case 2:
                    addQuestion();
                    break;

                case 3:
                    displayQuestions();
                    break;

                case 4:
                    conductExam();
                    break;

                case 5:
                    displayResults();
                    break;

                case 6:
                    displayStudents();
                    break;

                case 7:
                    displayWaitingList();
                    break;

                case 8:
                    System.out.println("Exiting Application...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 8);
    }

    // Register student
    static void registerStudent() {

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (registered.add(id)) {
            waiting.offer(id);
            System.out.println("Student Registered Successfully");
        } else {
            System.out.println("Student Already Registered");
        }
    }

    // Add new question
    static void addQuestion() {

        System.out.print("Enter Question: ");
        String q = sc.nextLine();

        System.out.print("Enter Option A: ");
        String a = sc.nextLine();

        System.out.print("Enter Option B: ");
        String b = sc.nextLine();

        System.out.print("Enter Option C: ");
        String c = sc.nextLine();

        System.out.print("Enter Option D: ");
        String d = sc.nextLine();

        System.out.print("Enter Correct Answer (A/B/C/D): ");
        String answer = sc.nextLine().toUpperCase();

        if (!answer.matches("[ABCD]")) {
            System.out.println("Invalid Answer Option");
            return;
        }

        questions.add(new Question(q, a, b, c, d, answer));

        System.out.println("Question Added Successfully");
    }

    // Display questions
    static void displayQuestions() {

        if (questions.isEmpty()) {
            System.out.println("No Questions Available");
            return;
        }

        System.out.println("\nExamination Questions:");

        for (Question q : questions) {
            q.display();
            System.out.println("----------------");
        }
    }

    // Conduct examination and evaluate score
    static void conductExam() {

        if (waiting.isEmpty()) {
            System.out.println("No Students in Waiting List");
            return;
        }

        if (questions.isEmpty()) {
            System.out.println("No Questions Available");
            return;
        }

        int id = waiting.poll();

        System.out.println("\nExam Started for Student ID: " + id);

        int score = 0;

        for (Question q : questions) {

            q.display();

            System.out.print("Enter Your Answer: ");
            String ans = sc.nextLine().toUpperCase();

            if (ans.equals(q.answer)) {
                score++;
            }
        }

        scores.put(id, score);

        System.out.println("\nExamination Completed");
        System.out.println("Student ID: " + id);
        System.out.println("Your Score: " + score + "/" + questions.size());
    }

    // Display results using TreeMap
    static void displayResults() {

        TreeMap<Integer, Integer> rankings = new TreeMap<>(scores);

        if (rankings.isEmpty()) {
            System.out.println("No Examination Results Available");
            return;
        }

        System.out.println("\nExamination Results:");

        for (Map.Entry<Integer, Integer> entry : rankings.entrySet()) {
            System.out.println("Student ID: " + entry.getKey()
                    + " | Score: " + entry.getValue());
        }
    }

    // Display all registered students and scores
    static void displayStudents() {

        TreeMap<Integer, Integer> allStudents = new TreeMap<>();

        for (int id : registered) {
            allStudents.put(id, scores.getOrDefault(id, -1));
        }

        System.out.println("\nAll Registered Students:");

        for (Map.Entry<Integer, Integer> entry : allStudents.entrySet()) {

            System.out.print("Student ID: " + entry.getKey());

            if (entry.getValue() == -1) {
                System.out.println(" | Exam Not Attempted");
            } else {
                System.out.println(" | Score: " + entry.getValue());
            }
        }
    }

    // Display waiting list
    static void displayWaitingList() {

        System.out.println("\nStudents Waiting for Examination:");

        if (waiting.isEmpty()) {
            System.out.println("No Students Waiting");
            return;
        }

        for (int id : waiting) {
            System.out.println("Student ID: " + id);
        }
    }
}

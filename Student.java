import java.util.Scanner;

public class Student {
    String usn, name;
    int[] credits;
    int[] marks;
    int subjects;

    public Student(int subjects) {
        this.subjects = subjects;
        credits = new int[subjects];
        marks = new int[subjects];
    }

    public void read(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        for (int i = 0; i < subjects; i++) {
            System.out.printf("Enter credits for subject %d: ", i + 1);
            credits[i] = sc.nextInt();

            System.out.printf("Enter marks for subject %d: ", i + 1);
            marks[i] = sc.nextInt();
        }
        sc.nextLine(); 
    }

    public double calculateSGPA() {
        int totalCredits = 0;
        int totalPoints = 0;

        for (int i = 0; i < subjects; i++) {
            int gradePoint = getGradePoint(marks[i]);
            totalPoints += gradePoint * credits[i];
            totalCredits += credits[i];
        }

        if (totalCredits == 0) return 0.0;
        return (double) totalPoints / totalCredits;
    }


    private int getGradePoint(int mark) {
        if (mark >= 90) return 10;
        else if (mark >= 80) return 9;
        else if (mark >= 70) return 8;
        else if (mark >= 60) return 7;
        else if (mark >= 50) return 6;
        else if (mark >= 40) return 5;
        else return 0; 
    }

    public void display() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("USN: " + usn);
        for (int i = 0; i < subjects; i++) {
            System.out.printf("Subject %d -> Marks: %d, Credits: %d\n", i + 1, marks[i], credits[i]);
        }

        double sgpa = calculateSGPA();
        System.out.printf("SGPA: %.2f\n", sgpa);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int numSubjects = sc.nextInt();
        sc.nextLine();

        Student student = new Student(numSubjects);
        student.read(sc);
        student.display();

        sc.close();
    }
}

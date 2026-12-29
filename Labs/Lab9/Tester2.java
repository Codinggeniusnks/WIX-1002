
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

class PersonProfile {
    String name;
    String gender;
    String dateofbirth;

    PersonProfile(String name, String gender, String dateofbirth) {
        this.name = name;
        this.gender = gender;
        this.dateofbirth = dateofbirth;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Date of Birth: " + dateofbirth);
    }
}

class Student extends PersonProfile {
    int i = 0;

    String[] coursecode = new String[5];
    String[] coursename = new String[5];
    int[] session = new int[5];
    int[] semester = new int[5];
    int[] marks = new int[5];
    String[] grade = new String[5];
    String filename;

    Student(String name, String gender, String dateofbirth, String filename) {
        super(name, gender, dateofbirth);
        this.filename = filename;

        try {
            Scanner input = new Scanner(new File(filename));

            while (input.hasNextLine() && i < 5) {
                coursecode[i] = input.nextLine();
                coursename[i] = input.nextLine();
                session[i] = input.nextInt();
                semester[i] = input.nextInt();
                marks[i] = input.nextInt();

                if (input.hasNextLine()) {
                    input.nextLine();
                }

                i++;
            }

            input.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }

        grade = getGrade(marks);
    }

    String[] getGrade(int[] marks) {
        for (int j = 0; j < i; j++) {
            if (marks[j] >= 85) {
                grade[j] = "A";
            } else if (marks[j] >= 75) {
                grade[j] = "A-";
            } else if (marks[j] >= 70) {
                grade[j] = "B+";
            } else if (marks[j] >= 65) {
                grade[j] = "B";
            } else if (marks[j] >= 60) {
                grade[j] = "B-";
            } else if (marks[j] >= 55) {
                grade[j] = "C+";
            } else if (marks[j] >= 50) {
                grade[j] = "C";
            } else if (marks[j] >= 45) {
                grade[j] = "D";
            } else if (marks[j] >= 35) {
                grade[j] = "E";
            } else {
                grade[j] = "F";
            }
        }

        return grade;
    }

    @Override
    void display() {
        super.display();

        for (int j = 0; j < i; j++) {
            System.out.println();
            System.out.println("Course Code: " + coursecode[j]);
            System.out.println("Course Name: " + coursename[j]);
            System.out.println("Session: " + session[j]);
            System.out.println("Semester: " + semester[j]);
            System.out.println("Mark: " + marks[j]);
            System.out.println("Grade: " + grade[j]);
        }
    }
}

class Lecturer extends PersonProfile {
    int i = 0;

    String[] coursecodeLect = new String[4];
    String[] coursenameLect = new String[4];
    int[] sessionLect = new int[4];
    int[] semesterLect = new int[4];
    double[] credithour = new double[4];
    int[] studentnumber = new int[4];
    String filename;

    Lecturer(String name, String gender, String dateofbirth, String filename) {
        super(name, gender, dateofbirth);
        this.filename = filename;

        try {
            Scanner input = new Scanner(new File(filename));

            while (input.hasNextLine() && i < 4) {
                coursecodeLect[i] = input.nextLine();
                coursenameLect[i] = input.nextLine();
                sessionLect[i] = input.nextInt();
                semesterLect[i] = input.nextInt();
                credithour[i] = input.nextDouble();
                studentnumber[i] = input.nextInt();

                if (input.hasNextLine()) {
                    input.nextLine();
                }

                i++;
            }

            input.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }

        credithour = Updatedcredithour(credithour);
    }

    double[] Updatedcredithour(double[] credithour) {
        for (int j = 0; j < i; j++) {
            if (studentnumber[j] >= 150) {
                credithour[j] = credithour[j] * 3;
            } else if (studentnumber[j] >= 100) {
                credithour[j] = credithour[j] * 2;
            } else if (studentnumber[j] >= 50) {
                credithour[j] = credithour[j] * 1.5;
            } else {
                credithour[j] = credithour[j] * 1;
            }
        }

        return credithour;
    }

    @Override
    void display() {
        super.display();

        for (int j = 0; j < i; j++) {
            System.out.println();
            System.out.println("Course Code: " + coursecodeLect[j]);
            System.out.println("Course Name: " + coursenameLect[j]);
            System.out.println("Session: " + sessionLect[j]);
            System.out.println("Semester: " + semesterLect[j]);
            System.out.println("Number of Students: " + studentnumber[j]);
            System.out.printf("Updated Credit Hour: %.2f%n", credithour[j]);
        }
    }
}

public class Tester2 {
    public static void main(String args[]) {
        Student student = new Student(
            "Ali", "Male", "01/01/2007", "course.txt"
        );

        Lecturer lecturer = new Lecturer(
            "Ahmad", "Male", "01/01/1980", "lecturer.txt"
        );

        System.out.println("===== STUDENT PROFILE =====");
        student.display();

        System.out.println("\n===== LECTURER PROFILE =====");
        lecturer.display();
    }
}

import java.util.Scanner;

class students {
    String name;
    String usn;
    int marks[];
    int credits[];
    double sgpa;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter name of the student:");
        name = sc.nextLine();

        System.out.println("Enter USN of the student:");
        usn = sc.nextLine();

        marks = new int[5];
        credits = new int[5];

        System.out.println("Enter marks of the student (5 subjects):");
        for (int i = 0; i < 5; i++) {
            marks[i] = sc.nextInt();
        }

        System.out.println("Enter credits of the subjects (5 subjects):");
        for (int i = 0; i < 5; i++) {
            credits[i] = sc.nextInt();
        }

        // Do not close sc here if you plan to use it later
        // sc.close();
    }

    void display() {
        System.out.println("\nName: " + name);
        System.out.println("USN: " + usn);
    }

    double calculate() {
        double sum = 0.0;
        int totcre = 0;
        int grade[] = new int[5];

        for (int j = 0; j < 5; j++) {
            totcre += credits[j];
        }

        for (int k = 0; k < 5; k++) {
            if (marks[k] >= 90)
                grade[k] = 10;
            else if (marks[k] >= 80)
                grade[k] = 9;
            else if (marks[k] >= 70)
                grade[k] = 8;
            else if (marks[k] >= 60)
                grade[k] = 7;
            else if (marks[k] >= 50)
                grade[k] = 6;
            else if (marks[k] >= 40)
                grade[k] = 5;
            else
                grade[k] = 0;
        }

        for (int i = 0; i < 5; i++) {
            sum += credits[i] * grade[i];
        }

        sgpa = sum / totcre;
        return sgpa;
    }

    public static void main(String[] args) {
        students obj = new students();
        obj.accept();
        obj.display();
        System.out.println("SGPA: " + obj.calculate());
    }
}

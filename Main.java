import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        User user = new User("nandini", "12345", "Nandini Sawant");

        System.out.println("===== Online Examination System =====");

        System.out.print("Enter Username: ");
        String u = sc.next();

        System.out.print("Enter Password: ");
        String p = sc.next();

        if (user.login(u, p)) {
            System.out.println("\nLogin Successful!");
            System.out.println("Welcome " + user.name);

            boolean session = true;

            while (session) {
                System.out.println("\n------ MENU ------");
                System.out.println("1. Update Profile");
                System.out.println("2. Change Password");
                System.out.println("3. Start Exam");
                System.out.println("4. Logout");
                System.out.print("Choose Option: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter New Name: ");
                        sc.nextLine();
                        String newName = sc.nextLine();
                        user.updateProfile(newName);
                        break;

                    case 2:
                        System.out.print("Enter New Password: ");
                        String newPass = sc.next();
                        user.updatePassword(newPass);
                        break;

                    case 3:
                        Exam exam = new Exam();
                        exam.startExam();
                        break;

                    case 4:
                        session = false;
                        System.out.println("Session Closed. Logged Out Successfully!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }
            }
        } else {
            System.out.println("Invalid Login Credentials!");
        }
    }
}

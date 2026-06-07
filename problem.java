import java.util.Scanner;

class problem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input current year
        System.out.print("Enter current year: ");
        int t = sc.nextInt();

        // Input birth year
        System.out.print("Enter birth year: ");
        int b = sc.nextInt();

        // Calculate age
        int C = t - b;

        // Output age
        System.out.println("Your age is: " + C);
    }
}


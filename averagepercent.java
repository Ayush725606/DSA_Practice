import java.util.Scanner;
public class averagepercent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input current year
        System.out.print("Enter physics marks: ");
        int t = sc.nextInt();

        // Input birth year
        System.out.print("Enter Math marks: ");
        int b = sc.nextInt();

        // Calculate age
        System.out.print("Enter chemistry marks: ");
        int c = sc.nextInt();
        int average = (t + b + c) / 3;
        System.out.println(average);
 
    }
}

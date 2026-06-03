import java.util.Scanner;
public class profitloss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter cost price: ");
        double costPrice = sc.nextDouble();
        System.out.print("Enter selling price: ");
        double sellingPrice = sc.nextDouble();
        double profitLoss = sellingPrice - costPrice;
        if (profitLoss > 0) {
            System.out.println("Profit: " + profitLoss);
        } else if (profitLoss < 0) {
            System.out.println("Loss: " + Math.abs(profitLoss));
        } else {
            System.out.println("No profit, no loss.");
        }
        double profitLossPercent = (profitLoss / costPrice) * 100;
        System.out.printf("Profit/Loss Percentage: %.2f%%\n", profitLossPercent);


    }
}

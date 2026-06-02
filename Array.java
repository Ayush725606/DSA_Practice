import java.util.*;

public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter the size of array:");
//        int n = sc.nextInt();
//        System.out.print("Enter the elements of array:");
//        int[] arr = new int[n];
//        for (int i = 0; i < n; i++) {
//            arr[i] = sc.nextInt();
//        }
//        int temp=0;
//        for(int i=0;i<n;i++){
//            if(arr[i]>temp){
//                temp = arr[i];
//            }
//        }
//        System.out.print(temp + " ");

//        int[] temp = new int[n];
//
//        for (int i = 0; i < n; i++) {
//            temp[n - i - 1] = arr[i];
//        }
//
//        for (int i = 0; i < n; i++) {
//            System.out.print(temp[i] + " ");
//        }

//        int temp2=0;
//        for(int i=0;i<n;i++){
//            if(arr[i]!=temp){
//                if(arr[i]>temp2){
//                    temp2=arr[i];
//                }
//            }
//        }
//        System.out.print(temp2);
//        boolean sorted = true;
//
//        for (int i = 1; i < n; i++) {
//            if (arr[i] < arr[i - 1]) {
//                sorted = false;
//                break;
//            }
//        }
//
//        System.out.println(sorted);

        int[] arr = {1, 5, 4, 2, 0, 8, 0, 7, 6};
//        int j=0;
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]!=0) {
//                arr[j] = arr[i];
//                j++;
//            }
//
//        }
//        for(int i=0;i<arr.length;i++){
//            System.out.print(arr[i]);
//        }
//        int temp = arr[0];
        int n = arr.length;
//
//        for (int i = 0; i < n - 1; i++) {
//            arr[i] = arr[i + 1];
//        }
//
//        arr[n - 1] = temp;
//
//        for (int i = 0; i < n; i++) {
//            System.out.print(arr[i] + " ");
//        }
//    }
//}
//        int k = 3;
//        int[] temp = new int[k];
//        for (int i = 0; i < k; i++) {
//            temp[i] = arr[i];
//        }
//        for(int i = k; i < arr.length; i++){
//            arr[i - k] = arr[i];
//        }
//        for(int i = 0; i < k; i++){
//            arr[arr.length - k + i] = temp[i];
//        }
//        for(int i=0;i<n;i++){
//            System.out.print(arr[i]);
//        }
        int sum=0;
        int average=0;
        //let k be 3
        for(int i=0;i<3;i++){
            sum += arr[i];
        }
        int smax=sum;
        for(int i=3;i<n;i++){
            sum += arr[i]-arr[i-3];
            average=sum/3;

//            smax=Math.min(smax, sum);
        }
        System.out.print(average);

    }
}
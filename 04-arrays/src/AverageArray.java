import java.util.Scanner;

public class AverageArray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            System.out.println("Enter number "+(i+1)+": ");
            arr[i] = sc.nextInt();
            sum+=arr[i];
        }
        double avg = (double) sum/arr.length;
        System.out.println("Average = "+avg);

        sc.close();
    }
}
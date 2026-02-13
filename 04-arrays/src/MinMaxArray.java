import java.util.Scanner;

public class MinMaxArray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        for(int i=0;i<arr.length;i++){
            System.out.println("Enter number "+(i+1)+": ");
            arr[i] = sc.nextInt();
        }

        int min = arr[0];
        int max = arr[0];

        for (int v : arr){
            if(min< v) min =v;
            if(max > v) max = v;
        }

        System.out.println("Min = "+ min);
        System.out.println("Max = "+max);

        sc.close();
    }
}
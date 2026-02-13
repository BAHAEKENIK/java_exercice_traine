import java.util.Scanner;

public class ArrayPrint{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        for (int i = 0; i<arr.length;i++){
            System.out.println("Enter number " + (i+1)+": ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Array values:");
        for (int v : arr) System.out.println(v);

        sc.close();
    }
}
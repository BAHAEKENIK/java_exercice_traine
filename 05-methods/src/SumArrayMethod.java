public class SumArrayMethod{
    static int sumArray(int[] arr){
        int sum =0;
        for (int v : arr) sum+=v;
        return sum;
    }
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        System.out.println("Sum = "+sumArray(arr));
    }
}
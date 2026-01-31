import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a number");
        int n= scan.nextInt();
        if(n<1){
            System.out.println("Enter a positive integer greater than 0");
        }
        int first=0;
        int second=1;
        System.out.println("Fibonacci Series is : " );
        for(int i=1;i<=n;i++){
            System.out.print(first+" ");
            int num=first+second;
            first=second;
            second=num;
        }
    }
}

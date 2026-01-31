import java.util.Scanner;

public class PerfectNumber {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = scan.nextInt();
        int sum = 0;
        for(int i = 1;i*i <= n;i++){
            if(n %i == 0){
                sum+=i;
                sum+=n/i;
            }
        }
        if(sum==n+n){
            System.out.println("Number is a Perfect Number ");
        }
        else{
            System.out.println("Number is not a Perfect Number ");
        }
    }
}

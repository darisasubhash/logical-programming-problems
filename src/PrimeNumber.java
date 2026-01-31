import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n= scan.nextInt();
        boolean found=false;
        for(int i=2;i*i<=n;i++){
            if(n%i == 0){
                found=true;
            }
        }
        if(!found){
            System.out.println("Given Number is a Prime Number ");
        }
        else{
            System.out.println("Given Number is Not a Prime Number ");
        }
    }
}

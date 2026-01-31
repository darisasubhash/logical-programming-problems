import java.util.Random;
import java.util.Scanner;

public class CouponNumbers {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a Number ");
        int n= scan.nextInt();
        if(n<=0){
            System.out.println("Enter a Positive Number greater than 0");
            return;
        }
        boolean[] collected=new boolean[n];
        int count=0;
        int randomCount=0;
        while (count<n){
            int coupon=getCoupon(n);
            randomCount++;
            if(!collected[coupon]){
                collected[coupon]=true;
                count++;
            }
        }
        System.out.println("Total Random numbers generated to collect all coupons : "+randomCount);
    }

    private static int getCoupon(int n) {
        Random random=new Random();
        return random.nextInt(n);
    }
}

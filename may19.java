package src;
import java.util.*;

public class may19 {

    static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int digit = (int)Math.log10(n) + 1;
        int temp = n;
        int sum = 0;
        while(n > 0){
            sum += (int)Math.pow(n%10, digit);
            n /= 10;

        }
        System.out.println(sum == temp);

    }
}

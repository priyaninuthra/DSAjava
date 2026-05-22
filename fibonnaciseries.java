import java.util.Scanner;

public class fibonnaciseries {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        int first = 0, second = 1;
        for(int i = 1;i<= 10;i++){
            System.out.println(first + " ");
            int sum = first + second;
            first = second;
            second = sum;
        }

    }
}


import java.util.*;

public class mn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int j = sc.nextInt();

        for (int i = 1; i <= j; i++) {
            if (i * i * i >= k && i * i * i <= j) {
                System.out.println(i * i * i);
            }

        }
    }
}

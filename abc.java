public class abc{
    public static void main(String[] args) {
    int n = 5;
    for(int i = n-1; i >= 0; i--){
        char ch = 'A';
        for(int j = 0; j <= i;j++){
            System.out.print(ch);
            ch++;
        }
        System.out.println();
    }
}
}

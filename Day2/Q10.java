import java.util.Scanner;

public class Q10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int fd = n1 /100;
        int ld = n1 % 10;
        System.out.println(fd + ld);
    }
}

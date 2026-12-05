import java.util.Scanner;

public class Q12 {
    public static void main(String[] args){
        System.out.println("enter the ascii value");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        char ascii = (char) num;
        System.out.println(ascii);
    }
}

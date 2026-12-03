import java.util.Scanner;

public class Q18 {
     public static void main(String[] args){
        System.out.println("enter the bday");
        Scanner sc = new Scanner(System.in);
        int date = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();
        System.out.printf("%02d/%02d/%04d", date, month, year);
    }
}

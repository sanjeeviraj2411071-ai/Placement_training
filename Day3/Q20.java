package Day3;
import java.util.Scanner;
public class Q20 {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the character:");
        char ch=sc.next().charAt(0);
        int ascii=(int)ch;
        System.out.println("ASCII value is: " + ascii);
        if(ascii%2==0){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }
}

import java.util.Scanner;

public class Q10 {
    public static void main(String[] args){
        System.out.println("enter the octal number");
        Scanner sc = new Scanner(System.in);
        String num = sc.next();
        int oct = Integer.parseInt(num, 8);
        System.out.println(oct);
    }
    
    
}

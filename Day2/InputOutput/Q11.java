import java.util.Scanner;


public class Q11 {
    public static void main(String[] args){
        System.out.println("enter the character");
        Scanner sc = new Scanner(System.in);
        String num = sc.next();
        int ascii = (int) num.charAt(0);
        System.out.println(ascii);
    }
    
    
}


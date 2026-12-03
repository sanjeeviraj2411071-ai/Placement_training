import java.util.*;
public class Q9 {
    public static void main(String[] args){
        System.out.println("enter the hexadecimal number");
        Scanner sc = new Scanner(System.in);
        String num = sc.nextLine();
        int hex = Integer.parseInt(num, 16);
        System.out.println(hex);
    }
    
}
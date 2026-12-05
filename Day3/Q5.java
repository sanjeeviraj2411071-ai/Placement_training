package Day3;
import java.util.*;

public class Q5 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    if (100 <= a && a <= 999){
        System.out.println("3-digit");
    }
    else{
        System.out.println("not a 3-digit");
    }
}
}
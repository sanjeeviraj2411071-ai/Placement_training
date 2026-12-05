package Day3;

import java.util.Scanner;

public class Q11 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    if ((a/100) % 2 == 0){
        System.out.println("Even");
    }
    else{
        System.out.println("odd");
    }
}
}

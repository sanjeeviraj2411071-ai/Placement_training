package Day3;

import java.util.Scanner;

public class Q12 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    if((a%10) % 2 ==0){
        System.out.println("even");
    }
    else{
        System.out.println("odd");
    }
    }
}

import java.util.Scanner;
public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        int E = sc.nextInt();
        int Bill = 0;
        int Surcharge = 0;
        if(E <= 100){
            Bill = 0;
        }
        else if(E > 100 && E <= 300) {
            Bill = (E-100) * 5;
        }
        else if(E > 300 && E <= 500){
            Bill = (200*5) + (E-300)*10;
        }
        else{
            Bill = ((200*5) + (E-300)*10) + 500;
        }
        System.out.println(Bill);
    }
}

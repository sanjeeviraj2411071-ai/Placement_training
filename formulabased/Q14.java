import java.util.Scanner;

public class Q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double radius = sc.nextDouble();
        double pi = 3.141592653589793;
        double surfaceArea = 4.0 * pi * radius * radius;
        double volume = 4.0 * pi * radius * radius * radius / 3.0;
        System.out.println(surfaceArea);
        System.out.println(volume);
    }
}

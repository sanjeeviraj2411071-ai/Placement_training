import java.util.Scanner;

public class Q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double radius = sc.nextDouble();
        double height = sc.nextDouble();
        double pi = 3.141592653589793;
        double surfaceArea = 2.0 * pi * radius * (radius + height);
        double volume = pi * radius * radius * height;
        System.out.println(surfaceArea);
        System.out.println(volume);
    }
}

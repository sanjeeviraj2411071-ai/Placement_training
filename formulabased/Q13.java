import java.util.Scanner;

public class Q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double length = sc.nextDouble();
        double width = sc.nextDouble();
        double height = sc.nextDouble();
        double surfaceArea = 2.0 * (length * width + length * height + width * height);
        double volume = length * width * height;
        System.out.println(surfaceArea);
        System.out.println(volume);
    }
}

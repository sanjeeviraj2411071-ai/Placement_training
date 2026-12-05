import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();
        double xDifference = x2 - x1;
        double yDifference = y2 - y1;
        double distanceSquared = xDifference * xDifference + yDifference * yDifference;
        double distance = 0.0;

        if (distanceSquared > 0.0) {
            distance = distanceSquared;
            if (distance < 1.0) {
                distance = 1.0;
            }
            for (int i = 0; i < 30; i++) {
                distance = (distance + distanceSquared / distance) / 2.0;
            }
        }

        System.out.println(distance);
    }
}

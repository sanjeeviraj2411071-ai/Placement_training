import java.time.LocalTime;

public class Q23 {
    public static void main(String[] args){
        System.out.println("enter the bday");
        LocalTime time = LocalTime.now();
        System.out.printf("%02d/%02d/%04d", time.getHour(), time.getMinute(), time.getSecond());
    }
}

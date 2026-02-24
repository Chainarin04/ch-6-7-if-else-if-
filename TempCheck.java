import java.util.Scanner;

public class TempCheck {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("ใส่อุณหภูมิ: ");
        int temp = in.nextInt();
        
        if (temp >= 35) {
            System.out.println("อากาศร้อน");
        } else if (temp >= 25) {
            System.out.println("อากาศปกติ");
        } else {
            System.out.println("อากาศเย็น");
        }
        
        in.close();
    }
}
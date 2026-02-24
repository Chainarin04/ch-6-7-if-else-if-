import java.util.Scanner;

public class GradeCheck {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        System.out.print("กรุณากรอกคะแนนของคุณ: ");
        int score = input.nextInt();
        

        if (score > 50) {
            System.out.println("สอบผ่าน");
            
       
            if (score >= 80) {
                System.out.println("คำชม: ยอดเยี่ยมมาก! คุณเก่งสุดๆ ไปเลย");
            } else if (score >= 70) {
                System.out.println("คำชม: ทำได้ดีมาก! ผลงานน่าประทับใจ");
            } else if (score >= 60) {
                System.out.println("คำชม: เก่งมาก! ผ่านฉลุยเลย");
            } else {

                System.out.println("คำชม: ดีใจด้วยนะ คุณทำสำเร็จแล้ว!"); 
            }
            
        } else {

            System.out.println("สอบไม่ผ่าน");
            System.out.println("คำปลอบใจ: ไม่เป็นไรนะ ครั้งนี้พลาดไปนิดเดียว คราวหน้าตั้งใจใหม่ สู้ๆ!");
        }
        
        input.close();
    }
}
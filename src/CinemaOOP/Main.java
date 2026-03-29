package src.CinemaOOP;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        // สร้าง Object ของคลาส Cinema เพื่อเรียกใช้ฟังก์ชันต่างๆ ที่เขียนไว้
        Cinema cinema = new Cinema();
        // เริ่มต้นด้วยการแสดงรายการหนังทั้งหมดและยอดเงินคงเหลือ
        cinema.displayCinema(); // เรียกเมธอด displayCinema() เพื่อแสดงข้อมูลโรงหนังและรายการหนังทั้งหมด
        // ให้ผู้ใช้เลือกหนังที่ต้องการดู (จะเก็บค่าไว้ในตัวแปรในคลาส Cinema)
        cinema.selectMovie(); // เรียกเมธอด selectMovie() เพื่อให้ผู้ใช้เลือกหนังที่ต้องการชม

        System.out.print("Do you want to buy food and drink ? (Yes/No) : "); // แสดงข้อความถามว่าต้องการซื้ออาหารและเครื่องดื่มหรือไม่
        String choice = kb.nextLine(); // รับค่าคำตอบจากผู้ใช้ (Yes หรือ No)

        if (choice.equalsIgnoreCase("Yes")) { // ตรวจสอบว่าผู้ใช้ตอบ "Yes" / "yes"
            boolean buying = cinema.displayShop(); // เรียกเมธอด displayShop() เพื่อแสดงรายการสินค้า และรับค่าเป็น boolean ว่าซื้อสำเร็จหรือไม่
            if (buying) { // ถ้าซื้อสินค้าสำเร็จ (buying == true)
                String selectother = ""; // ตัวแปรสำหรับเก็บคำตอบของผู้ใช้ว่าต้องการซื้อสินค้าอื่นเพิ่มหรือไม่
                do { // วนลูป do-while เพื่อให้ผู้ใช้สามารถซื้อสินค้าเพิ่มได้เรื่อยๆ
                    System.out.print("What you want buy other? (Yes/No) : "); // แสดงข้อความถามว่าต้องการซื้อสินค้าอื่นเพิ่มหรือไม่
                    selectother = kb.nextLine(); // รับค่าคำตอบจากผู้ใช้ (Yes หรือ No)
                    if (selectother.equalsIgnoreCase("Yes")) { // ถ้าผู้ใช้ตอบ "Yes" / "yes" ต้องการซื้อสินค้าเพิ่ม
                        if (!cinema.displayShop()) { // เรียก displayShop() อีกครั้ง ถ้าซื้อไม่สำเร็จ (return false)
                            break; // ออกจากลูปทันทีเมื่อซื้อสินค้าไม่สำเร็จ
                        }
                    }
                } while (!selectother.equalsIgnoreCase("No")); // วนลูปต่อไปจนกว่าผู้ใช้จะตอบ "No" / "no"
            }
            System.out.println("---------------------------------------");
            System.out.println("<< I hope you enjoy the movie and have a happy time >>"); // แสดงข้อความอวยพรผู้ใช้
        } else if (choice.equalsIgnoreCase("No")) { // ถ้าผู้ใช้ตอบ "No" / "no" ไม่ต้องการซื้ออาหารและเครื่องดื่ม
            System.out.println("---------------------------------------"); // แสดงเส้นคั่น
            System.out.println("<< I hope you enjoy the movie and have a happy time >>"); // แสดงข้อความอวยพรผู้ใช้
        }
    }
}
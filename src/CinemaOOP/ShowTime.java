package src.CinemaOOP;

// คลาส ShowTime สำหรับจัดการข้อมูลเวลาฉายของภาพยนตร์แต่ละรอบ
public class ShowTime {
    // ฟิลด์ส่วนตัวสำหรับเก็บชั่วโมงและนาที (Encapsulation)
    private int hourshow;
    private int minuteshow;

    // ตัวแปร static สำหรับรันลำดับหมายเลขรอบฉาย (เช่น [1], [2], [3])
    public static int countshow = 0;

    // Constructor สำหรับรับค่าชั่วโมงและนาทีมาสร้างเป็นรอบฉาย
    public ShowTime(int hour, int minute) {
        this.hourshow = hour;
        this.minuteshow = minute;
    }

    // Method สำหรับแสดงผลเวลาฉายออกมาทางหน้าจอ
    public void displayTime() {
        countshow++; // ทุกครั้งที่เรียกใช้ ให้เพิ่มลำดับรอบฉายขึ้น 1

        // ตรวจสอบว่าลำดับเกิน 3 หรือไม่ (เพื่อให้เมนูวนกลับมาเริ่ม 1 ใหม่เมื่อเปลี่ยนเรื่องหนัง)
        if (countshow > 3) {
            countshow = 0; // รีเซ็ตเป็น 0
            countshow++;   // แล้วเริ่มนับ 1 ใหม่ทันที

            // กรณีนาทีเป็น 0 (เช่น 10:0) ให้เติม 0 ข้างหน้าเป็น 10:00 เพื่อความสวยงาม
            if (minuteshow == 0) {
                System.out.println("[" + countshow + "] " + hourshow + " : " + 0 + minuteshow);
            } else {
                // กรณีนาทีมีค่า (เช่น 13:30) แสดงตามปกติ
                System.out.println("[" + countshow + "] " + hourshow + " : " + minuteshow);
            }
        }
        // กรณีลำดับยังไม่เกิน 3 และนาทีเป็น 0
        else if (minuteshow == 0) {
            System.out.println("[" + countshow + "] " + hourshow + " : " + 0 + minuteshow);
        }
        // กรณีลำดับยังไม่เกิน 3 และนาทีมีค่าปกติ
        else {
            System.out.println("[" + countshow + "] " + hourshow + " : " + minuteshow);
        }
    }
}
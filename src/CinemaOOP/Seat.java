package src.CinemaOOP;

// คลาส Seat สำหรับเก็บข้อมูลรายละเอียดของที่นั่งแต่ละตำแหน่งในโรงหนัง
public class Seat {
    // ฟิลด์เก็บข้อมูลพิกัดและสถานะของที่นั่ง (Encapsulation)
    private int row;           // ลำดับแถวใน Array (0, 1, 2...)
    private int col;           // ลำดับคอลัมน์ใน Array (0, 1, 2...)
    private int seatsNumber;   // หมายเลขที่นั่งที่แสดงให้ลูกค้าเห็น (1, 2, 3...)
    private boolean isBooked;  // สถานะการจอง (true = จองแล้ว, false = ว่าง)

    // Constructor สำหรับสร้างวัตถุที่นั่งพร้อมระบุพิกัดและหมายเลข
    public Seat(int row, int col, int seatsNumber) {
        this.row = row;
        this.col = col;
        this.seatsNumber = seatsNumber;
        this.isBooked = false; // เริ่มต้นให้ที่นั่งว่างเสมอ
    }

    // Method สำหรับตรวจสอบสถานะว่าที่นั่งนี้ถูกจองไปแล้วหรือไม่
    public boolean isBooked() {
        return isBooked;
    }

    // Method สำหรับเปลี่ยนสถานะการจอง (ใช้ตอนที่ลูกค้าทำการจองสำเร็จ)
    public void setBooked(boolean booked) {
        isBooked = booked;
    }

    // Method พิเศษสำหรับแปลงข้อมูลวัตถุให้เป็นข้อความ (String) เพื่อใช้แสดงผลในผังที่นั่ง
    @Override
    public String toString() {
        // ตรวจสอบเบื้องต้นว่าหมายเลขที่นั่งอยู่ในขอบเขตที่กำหนด (ไม่เกิน 5 ที่นั่งต่อแถว)
        if (seatsNumber <= 5) {
            // ถ้าที่นั่งถูกจองแล้ว (isBooked == true) ให้แสดงสัญลักษณ์ [X]
            if (isBooked == true) {
                return "[X]";
            } else {
                // ถ้าที่นั่งยังว่าง ให้แสดงเลขที่นั่ง เช่น [1], [2]
                return "[" + seatsNumber + "]";
            }
        } else {
            // กรณีเกิดข้อผิดพลาดของข้อมูล ให้รีเซ็ตหมายเลขกลับเป็น 1
            seatsNumber = 1;
        }
        return "[" + seatsNumber + "]";
    }
}
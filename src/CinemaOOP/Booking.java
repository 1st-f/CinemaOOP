package src.CinemaOOP;

import java.util.Scanner;

// คลาส Booking สำหรับจัดการระบบผังที่นั่งและการจองตั๋วหนัง
public class Booking {
    // ฟิลด์สำหรับเก็บข้อมูลที่นั่งในรูปแบบ Array 2 มิติ (แถว และ คอลัมน์)
    private Seat[][] seats;
    private int rows = 8; // จำนวนแถวทั้งหมด (H ถึง A)
    private int cols = 5; // จำนวนที่นั่งในแต่ละแถว (1 ถึง 5)

    // ตัวแปร static สำหรับเก็บยอดรวมค่าตั๋วและยอดเงินคงเหลือ เพื่อให้คลาสอื่นเรียกใช้ได้
    public static int sumcredit = 0;
    public static int balancecredit = 0;
    Scanner kb = new Scanner(System.in);

    // Constructor แบบกำหนดจำนวนแถว/คอลัมน์เอง
    public Booking(int row, int col) {
        this.rows = rows;
        this.cols = cols;
        initSeats(); // เรียกให้สร้างผังที่นั่งเริ่มต้น
    }

    // Constructor แบบค่าเริ่มต้น (Default)
    public Booking() {
        initSeats();
    }

    // Method สำหรับดำเนินการจองที่นั่ง (รับตัวอักษรแถว และ เลขที่นั่ง)
    public void bookSeat(char rowsChar, int seatNumber) {
        // แปลงตัวอักษร (H, G, F...) ให้เป็น Index ตัวเลข (0, 1, 2...)
        // โดยใช้ค่า ASCII ของ 'H' เป็นตัวตั้ง
        int rowIndex = 'H' - Character.toUpperCase(rowsChar);
        int colIndex = seatNumber - 1; // แปลงเลขที่นั่ง 1-5 ให้เป็น Index 0-4

        // ตรวจสอบว่าตำแหน่งที่เลือกอยู่ในขอบเขตของโรงหนังหรือไม่
        if (rowIndex >= 0 && rowIndex < rows && colIndex >= 0 && colIndex < cols) {
            // ตรวจสอบว่าที่นั่งนั้นยังว่างอยู่หรือไม่ (isBooked == false)
            if (!seats[rowIndex][colIndex].isBooked()) {
                seats[rowIndex][colIndex].setBooked(true); // เปลี่ยนสถานะเป็นจองแล้ว
                System.out.println("Booking Success!");
                sumcredit += 175; // เพิ่มยอดเงินที่ต้องชำระ (ราคาตั๋วใบละ 175 บาท)
            } else {
                System.out.println("Sorry! Not Booking , Please select new seats"); // กรณีที่นั่งถูกจองไปแล้ว
            }
        } else {
            System.out.println("Not Seats in Cinema, Please select new seats"); // กรณีพิมพ์แถวหรือเลขที่นั่งผิด
        }
    }

    // Method สำหรับสร้าง Object Seat ลงใน Array 2 มิติเพื่อเริ่มต้นผังที่นั่ง
    private void initSeats() {
        seats = new Seat[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // สร้างที่นั่งใหม่โดยกำหนดพิกัดแถวและเลขที่นั่ง (j+1)
                seats[i][j] = new Seat(i, j, j + 1);
            }
        }
    }

    // Method สำหรับวาดผังที่นั่งออกมาทางหน้าจอ Console
    public void displaySeats() {
        System.out.println("====== Booking A Seat ======");
        for (int i = 0; i < rows; i++) {
            // พิมพ์ตัวอักษรประจำแถวด้านซ้าย (H, G, F...)
            System.out.print((char) ('H' - i) + "  ");
            for (int j = 0; j < cols; j++) {
                // พิมพ์สถานะที่นั่ง [เลข] หรือ [X] จาก Method toString ในคลาส Seat
                System.out.print(seats[i][j] + "  ");
            }
            // พิมพ์ตัวอักษรประจำแถวด้านขวาเพื่อความสวยงาม
            System.out.print((char) ('H' - i) + "  ");
            System.out.println();
        }
        System.out.println();
        System.out.println("[ Price Per Seat : 175 Bath ]");
        System.out.println("([X] = Not Available ,[Number] = Available ) ");
        System.out.println("----------------------------");
    }

    // Method สำหรับตรวจสอบยอดเงินว่าเพียงพอต่อการซื้อตั๋วทั้งหมดหรือไม่
    public void checksumcredit(int currentcredit) {
        Cinema cinema = new Cinema();
        Customerwallet customerwallet = new Customerwallet();
        System.out.println("------------------------------");
        System.out.println("Seats cost : " + sumcredit + " Bath");

        // ตรวจสอบว่าเครดิตที่มี น้อยกว่า ยอดรวมค่าตั๋วหรือไม่
        if (currentcredit < sumcredit) {
            System.out.println("Sorry! Not Buy Ticket");
            System.out.println("Do you have credit : " + currentcredit + " bath");
            System.out.println("------------------------------");
            System.out.println("=== Please Select Seats Again or Please TopUp Credit in MyBalance ===");
            System.out.print("[1]New Seats :: [2]TopUp  => ");
            int selectNewSeats = kb.nextInt(); // ให้ผู้ใช้เลือกว่าจะเลือกที่นั่งใหม่ หรือไปเติมเงิน

            if (selectNewSeats == 1) {
                sumcredit = 0; // รีเซ็ตยอดเงินที่ต้องจ่าย
                cinema.selectSeats(); // กลับไปเลือกที่นั่งใหม่
            } else if (selectNewSeats == 2) {
                customerwallet.displayTopUp(); // ไปหน้าเติมเงิน
                sumcredit = 0;
                cinema.selectSeats();
            }
        } else {
            // กรณีเงินพอจ่าย: คำนวณเงินคงเหลือและอัปเดตยอดเข้าสู่ระบบ Balance
            balancecredit = currentcredit - sumcredit;
            System.out.println("Current Credit : " + currentcredit + " - " + sumcredit + " = " + balancecredit + " Bath");
            customerwallet.Topup(balancecredit);
        }
    }
}
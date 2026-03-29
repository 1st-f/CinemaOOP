package src.CinemaOOP;

import java.util.Scanner;

// คลาส Movie สำหรับเก็บข้อมูลและแสดงรายละเอียดของภาพยนตร์
public class Movie {
    Scanner kb = new Scanner(System.in);

    // ฟิลด์ข้อมูลส่วนตัวของหนัง (Encapsulation)
    private String title;             // ชื่อเรื่อง
    private String genre;             // ประเภทหนัง
    private int lengthMovieMinute;    // ความยาวหนัง (นาที)
    private int lengthMovieHour;      // ความยาวหนัง (ชั่วโมง)

    // ตัวแปร static เพื่อใช้นับลำดับของหนัง (แชร์ค่าร่วมกันทุก Object ของ Movie)
    public static int countmovie = 0;

    // Constructor สำหรับกำหนดค่าเริ่มต้นให้หนังแต่ละเรื่อง
    public Movie(String title, String genre, int lengthMovieMinute) {
        this.title = title;
        this.genre = genre;
        this.lengthMovieMinute = lengthMovieMinute;
    }

    // Method สำหรับคำนวณและดึงค่านาทีที่เหลือ (หลังหักส่วนที่เป็นชั่วโมงออกแล้ว)
    public int getLengthMovieMinute() {
        if (lengthMovieMinute > 60) {
            getLengthMovieHour(); // เรียกคำนวณชั่วโมงก่อน
            // ใช้เครื่องหมาย % (Modulo) เพื่อเอาเศษนาทีที่เหลือจากการหารด้วย 60
            this.lengthMovieMinute = lengthMovieMinute % 60;
            return lengthMovieMinute;
        }
        return lengthMovieMinute;
    }

    // Method สำหรับคำนวณและดึงค่าชั่วโมง
    public int getLengthMovieHour() {
        if (lengthMovieMinute > 60) {
            // หารเอาส่วนเพื่อดูว่าความยาวนาทีทั้งหมดคิดเป็นกี่ชั่วโมง
            lengthMovieHour = lengthMovieMinute / 60;
        }
        return lengthMovieHour;
    }

    // Method สำหรับแสดงข้อมูลรายละเอียดของหนังออกทางหน้าจอ
    public void display() {
        countmovie++; // เพิ่มลำดับที่ของหนัง

        // ถ้าลำดับเกิน 3 ให้รีเซ็ตกลับมาเริ่มที่ 1 (เพื่อให้เลขเมนูสวยงามเวลาเรียกซ้ำ)
        if (countmovie > 3) {
            countmovie = 1;
        }

        // แสดงผลข้อมูลหนัง พร้อมทั้งแปลงนาทีและชั่วโมงมาแสดง
        System.out.println("---------------------------------------");
        System.out.println("[" + countmovie + "]");
        System.out.println("Movie : " + title);
        System.out.println("Genre : " + genre);
        System.out.println("Movie length : " + this.lengthMovieHour + " Hour " + lengthMovieMinute + " Minutes");
    }
}
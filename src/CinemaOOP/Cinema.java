package src.CinemaOOP;
import java.util.ArrayList;
import java.util.Scanner;

public class Cinema {
    Scanner kb = new Scanner(System.in);

    // Method สำหรับแสดงเมนูหลักของโรงหนัง ยอดเงินคงเหลือ และรายการภาพยนตร์
    public void displayCinema() {
        System.out.println("<<< Welcome to the Cinema >>>"); // แสดงข้อความต้อนรับ
        System.out.println("------------------------------"); // แสดงเส้นคั่น

        // สร้าง Object Customerwallet เพื่อเรียกใช้ระบบเติม    เงิน (TopUp)
        Customerwallet customerwallet = new Customerwallet();
        customerwallet.displayTopUp(); // เรียกเมธอดเพื่อแสดงยอดเงินและให้ผู้ใช้เติมเงิน

        // สร้างรายการภาพยนตร์ด้วย ArrayList เพื่อเก็บ Object Movie หลายตัว
        ArrayList<Movie> moviesList = new ArrayList<>();
        moviesList.add(new Movie("Avengers: Endgame", "SuperHero,Action,Sci-Fi", 181)); // เพิ่มหนังเรื่องที่ 1
        moviesList.add(new Movie("Titanic", "Epic Romance,Disaster", 194));              // เพิ่มหนังเรื่องที่ 2
        moviesList.add(new Movie("The Conjuring", "Horror,Supernatural,Thriller", 112)); // เพิ่มหนังเรื่องที่ 3

        // วนลูปแสดงรายละเอียดของหนังแต่ละเรื่องใน ArrayList
        for (Movie movie : moviesList) {
            movie.getLengthMovieMinute(); // แปลงความยาวหนังจากนาทีเป็นชั่วโมง:นาที
            movie.display();             // แสดงข้อมูลหนัง (ชื่อ, ประเภท, ความยาว)
        }
        System.out.println("---------------------------------------");
    }

    // Method สำหรับให้ผู้ใช้เลือกภาพยนตร์ที่ต้องการรับชม
    public void selectMovie() {
        System.out.println("<<< Which movie would you like to see? >>>"); // แสดงหัวข้อการเลือกหนัง
        System.out.print("Please select a number : ");                    // แสดงข้อความให้ผู้ใช้กรอกตัวเลข
        selectTimeShowMovie(); // เรียก Method เพื่อไปรับค่าและแสดงรอบฉายของหนังที่เลือก
    }

    // Method สำหรับเริ่มกระบวนการเลือกหนังใหม่ทั้งหมดตั้งแต่ต้น
    public void selectNewMovie() {
        displayCinema(); // แสดงรายการหนังทั้งหมดใหม่อีกครั้ง
        selectMovie();   // ให้ผู้ใช้เลือกหนังใหม่อีกครั้ง
    }

    // Method สำหรับรับค่าการเลือกหนังและแสดงรอบฉาย (ShowTime) ของหนังเรื่องนั้น
    public void selectTimeShowMovie() {
        int selectmovie = kb.nextInt(); // รับตัวเลขลำดับหนังที่ผู้ใช้เลือก
        kb.nextLine();                  // ล้าง Buffer หลังจาก nextInt() เพื่อป้องกัน Bug การรับค่า
        System.out.print("Do you want select new movie? (Yes/No) : ");
        String selectNM = kb.nextLine(); // รับค่าคำตอบว่าต้องการเลือกหนังใหม่หรือไม่

        if (selectNM.equalsIgnoreCase("Yes")) {
            // ถ้าตอบ Yes จะเริ่มกระบวนการเลือกหนังใหม่ตั้งแต่ต้น
            System.out.println();
            selectNewMovie(); // เรียก Method เพื่อแสดงรายการหนังและให้เลือกใหม่

        } else if (selectNM.equalsIgnoreCase("No")) {
            // ถ้าตอบ No จะแสดงรอบฉายของหนังเรื่องที่เลือกไว้

            if (selectmovie == 1) {
                // แสดงรอบฉายของ Avengers: Endgame
                System.out.println("---------------------------------------");
                System.out.println("<<< Avengers: Endgame >>>");
                System.out.println("--[SHOW TIME]--");
                ArrayList<ShowTime> movie1show = new ArrayList<>();  // สร้าง ArrayList เก็บรอบฉาย
                movie1show.add(new ShowTime(10, 0));  // รอบที่ 1 : 10:00
                movie1show.add(new ShowTime(13, 30)); // รอบที่ 2 : 13:30
                movie1show.add(new ShowTime(16, 30)); // รอบที่ 3 : 16:30
                for (ShowTime showTime1 : movie1show) {
                    showTime1.displayTime(); // วนลูปแสดงเวลาฉายแต่ละรอบ
                }

            } else if (selectmovie == 2) {
                // แสดงรอบฉายของ Titanic
                System.out.println("---------------------------------------");
                System.out.println("<<< Titanic >>>");
                System.out.println("--[SHOW TIME]--");
                ArrayList<ShowTime> movie2show = new ArrayList<>();  // สร้าง ArrayList เก็บรอบฉาย
                movie2show.add(new ShowTime(11, 0));  // รอบที่ 1 : 11:00
                movie2show.add(new ShowTime(14, 30)); // รอบที่ 2 : 14:30
                movie2show.add(new ShowTime(18, 0));  // รอบที่ 3 : 18:00
                for (ShowTime showTime2 : movie2show) {
                    showTime2.displayTime(); // วนลูปแสดงเวลาฉายแต่ละรอบ
                }

            } else if (selectmovie == 3) {
                // แสดงรอบฉายของ The Conjuring
                System.out.println("---------------------------------------");
                System.out.println("<<< The Conjuring >>>");
                System.out.println("--[SHOW TIME]--");
                ArrayList<ShowTime> movie3show = new ArrayList<>();  // สร้าง ArrayList เก็บรอบฉาย
                movie3show.add(new ShowTime(10, 30)); // รอบที่ 1 : 10:30
                movie3show.add(new ShowTime(12, 30)); // รอบที่ 2 : 12:30
                movie3show.add(new ShowTime(17, 0));  // รอบที่ 3 : 17:00
                for (ShowTime showTime3 : movie3show) {
                    showTime3.displayTime(); // วนลูปแสดงเวลาฉายแต่ละรอบ
                }
            }

            System.out.print("Please select a time : ");
            int selectTshowmovie = kb.nextInt(); // รับตัวเลขรอบฉายที่ผู้ใช้ต้องการ

            // ถ้าเลือกรอบที่ 1, 2 หรือ 3 จะนำไปสู่ขั้นตอนการเลือกที่นั่งเหมือนกันทุกรอบ
            if (selectTshowmovie == 1 || selectTshowmovie == 2 || selectTshowmovie == 3) {
                selectSeats(); // เรียก Method เพื่อเข้าสู่ขั้นตอนการเลือกที่นั่ง
            }
        }
    }

    // Method หลักสำหรับการเลือกและจองที่นั่ง รวมถึงการจองที่นั่งเพิ่ม (Extra)
    public void selectSeats() {
        Booking booking = new Booking(); // สร้าง Object Booking สำหรับจัดการระบบจองที่นั่ง
        booking.displaySeats();          // แสดงผังที่นั่งในโรงหนัง

        System.out.println("(Please select a Seats)");
        System.out.print("Rows (H,G,F) : ");
        char rows = kb.next().charAt(0); // รับตัวอักษรแถวที่นั่งจากผู้ใช้ (H, G หรือ F)
        System.out.print("Seats (1,2,3) : ");
        int seats = kb.nextInt();        // รับตัวเลขที่นั่งจากผู้ใช้ (1, 2 หรือ 3)

        System.out.println();
        System.out.println("----------------------------");
        kb.nextLine(); // ล้าง Buffer หลัง nextInt() เพื่อป้องกัน Bug ในการรับค่าครั้งถัดไป

        booking.bookSeat(rows, seats); // ทำการจองที่นั่งที่เลือกในระบบ
        booking.displaySeats();        // แสดงผังที่นั่งล่าสุดหลังจองแล้ว
        System.out.println();

        String extraseats = ""; // ตัวแปรเก็บคำตอบว่าต้องการจองที่นั่งเพิ่มหรือไม่

        // ลูป Do-While ถามซ้ำจนกว่าผู้ใช้จะตอบ "No" / "no" ไม่ต้องการที่นั่งเพิ่ม
        do {
            System.out.print("Would you like an extra seat? (Yes/No) : ");
            extraseats = kb.nextLine(); // รับค่าคำตอบจากผู้ใช้

            if (extraseats.equalsIgnoreCase("Yes")) {
                // ถ้าต้องการที่นั่งเพิ่ม ให้รับข้อมูลแถวและที่นั่งใหม่อีกครั้ง
                System.out.println("(Please select a Seats)");
                System.out.print("Rows (H,G,F) : ");
                rows = kb.next().charAt(0); // รับตัวอักษรแถวที่นั่งเพิ่ม
                System.out.print("Seats (1,2,3) : ");
                seats = kb.nextInt();       // รับตัวเลขที่นั่งเพิ่ม
                kb.nextLine();              // ล้าง Buffer ทุกครั้งหลังรับ nextInt()

                booking.bookSeat(rows, seats); // จองที่นั่งเพิ่มในระบบ
                booking.displaySeats();        // แสดงผังที่นั่งล่าสุดหลังจองเพิ่มแล้ว
            }
        } while (!extraseats.equalsIgnoreCase("NO"));

        // เมื่อจองที่นั่งครบแล้ว เรียก Customerwallet มาแสดงยอดชำระค่าตั๋ว
        Customerwallet customerwallet = new Customerwallet();
        customerwallet.displayPayTicket(); // แสดงยอดเงินที่ต้องชำระและยอดคงเหลือหลังหัก
        System.out.println("----------------------------"); // แสดงเส้นคั่นปิดท้าย
    }

    // Method สำหรับแสดงเมนูร้านค้าให้ผู้ใช้เลือกประเภทสินค้า
    public boolean displayShop() {
        System.out.println("----------------------------");
        System.out.println("[1] - Snack Shop");  // ตัวเลือกที่ 1 : ร้านขนม
        System.out.println("[2] - Food Shop");   // ตัวเลือกที่ 2 : ร้านอาหาร
        System.out.println("[3] - Drink Shop");  // ตัวเลือกที่ 3 : ร้านเครื่องดื่ม
        System.out.println("[4] - Exit");        // ตัวเลือกที่ 4 : ออกจากร้านค้า
        System.out.println("----------------------------");
        System.out.print("Select Shop you want to buy? : ");
        String selectbuy = kb.next(); // รับตัวเลขตัวเลือกร้านค้าจากผู้ใช้
        kb.nextLine();                // ล้าง Buffer หลัง next()

        // ตรวจสอบตัวเลือกเพื่อเข้าสู่ร้านค้าที่เลือกหรือออกจากเมนู
        if (selectbuy.equals("1") || selectbuy.equals("2") || selectbuy.equals("3")) {
            selectShop(selectbuy); // เรียก Method เพื่อจัดการการซื้อสินค้าในร้านที่เลือก
            return true;           // คืนค่า true เพื่อบอกว่าซื้อสินค้าสำเร็จ
        } else if (selectbuy.equals("4")) {
            return false;          // คืนค่า false เพื่อบอกว่าผู้ใช้เลือก Exit ออกจากร้าน
        }
        return true; // กรณี Default คืนค่า true
    }

    // Method สำหรับจัดการการซื้อสินค้าในร้านค้าแต่ละประเภทที่เลือก
    public void selectShop(String shop) {
        // ใช้ Switch-Case แบบ Arrow Syntax เพื่อแยกการทำงานตามประเภทร้านค้า
        switch (shop) {
            case "1" -> {
                // กรณีเลือก Snack Shop
                SnackShop snackshop = new SnackShop();       // สร้าง Object SnackShop
                snackshop.displaymenusnackshop();            // แสดงเมนูสินค้าของร้านขนม
                System.out.println("----------------------------");
                System.out.print("What products would you like? and How many do you want? : ");
                snackshop.payment(kb.nextInt(), kb.nextInt()); // รับลำดับสินค้าและจำนวน แล้วคำนวณยอดชำระ
            }
            case "2" -> {
                // กรณีเลือก Food Shop
                FoodShop foodshop = new FoodShop();          // สร้าง Object FoodShop
                foodshop.displaymenufoodshop();              // แสดงเมนูสินค้าของร้านอาหาร
                System.out.println("----------------------------");
                System.out.print("What products would you like? and How many do you want? : ");
                foodshop.payment(kb.nextInt(), kb.nextInt()); // รับลำดับสินค้าและจำนวน แล้วคำนวณยอดชำระ
            }
            case "3" -> {
                // กรณีเลือก Drink Shop
                DrinkShop drinkShop = new DrinkShop();       // สร้าง Object DrinkShop
                drinkShop.displaymenudrinkshop();            // แสดงเมนูสินค้าของร้านเครื่องดื่ม
                System.out.println("----------------------------");
                System.out.print("What products would you like? and How many do you want? : ");
                drinkShop.payment(kb.nextInt(), kb.nextInt()); // รับลำดับสินค้าและจำนวน แล้วคำนวณยอดชำระ
            }
        }
    }
}
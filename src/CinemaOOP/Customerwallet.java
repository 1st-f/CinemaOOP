package src.CinemaOOP;

import java.util.Scanner;

// คลาส Balance สำหรับจัดการยอดเงินคงเหลือในระบบ โดยสืบทอดมาจาก Interface TopUp
public class Customerwallet implements TopUp {
    Scanner kb = new Scanner(System.in);

    // ใช้ static เพื่อให้ยอดเงิน (amountcredit) ถูกแชร์และจดจำค่าเดียวกันทั้งโปรแกรม
    public static int amountcredit;
    private int Amountfood;
    private int Amountdrink;
    private int Amountsnack;

    // Method สำหรับการเติมเงินหรืออัปเดตยอดเงิน
    @Override
    public void Topup(int amountcredit) {
        // ตรวจสอบเงื่อนไขการเติมเงิน (ต้องไม่ติดลบ และไม่เกิน 1000 บาท)
        if (amountcredit >= 0 && amountcredit <= 1000) {
            this.amountcredit = amountcredit; // อัปเดตยอดเงินเข้าสู่ตัวแปรหลัก
        } else {
            // หากกรอกยอดเงินไม่ถูกต้อง จะแจ้งเตือนและเรียกหน้าเติมเงินใหม่
            System.out.println("Not TopUp in Wallet");
            displayBalance();
        }
    }

    @Override
    public void Topupenough(int topupcredit) {
        // ตรวจสอบเงื่อนไขการเติมเงิน (ต้องไม่ติดลบ และไม่เกิน 1000 บาท)
        if (amountcredit >= 0 && amountcredit <= 1000) {
            amountcredit += topupcredit;
            // อัปเดตยอดเงินเข้าสู่ตัวแปรหลัก
        } else {
            // หากกรอกยอดเงินไม่ถูกต้อง จะแจ้งเตือนและเรียกหน้าเติมเงินใหม่
            System.out.println("Not TopUp in Wallet");
            displayBalance();
        }
    }

    // Method แสดงหน้าจอรับค่าการเติมเงิน (ใช้เรียกกรณีต้องการเติมเพิ่ม)
    public void displayBalance(){
        System.out.println("=== Please enter TopUp Credit ===");
        System.out.print("TopUp Credit (Not more than 1000 bath): ");
        Topupenough(kb.nextInt()); // รับค่าจาก Keyboard และส่งไปตรวจสอบใน Topup()
        displayMycredit();
    }

    // Method เริ่มต้นสำหรับการเติมเงินครั้งแรก พร้อมแสดงยอดเงินปัจจุบัน
    public void displayTopUp() {
        System.out.println("=== Please enter TopUp Credit ===");
        System.out.print("TopUp Credit (Not more than 1000 bath): ");
        Topup(kb.nextInt());
        displayMycredit(); // แสดงยอดเงินที่เพิ่งเติมเข้าไป
    }

    // Method สำหรับพิมพ์ยอดเงินคงเหลือปัจจุบันออกทางหน้าจอ
    public void displayMycredit() {
        System.out.println("------------------------------");
        System.out.println("Current Credit  : " + amountcredit + " Bath");
    }

    // --- ส่วนการเชื่อมโยงกับระบบชำระเงินของแผนกต่างๆ ---

    // เรียกใช้ระบบคำนวณเงินของการจองตั๋ว (Booking)
    public void displayPayTicket(){
        Booking booking = new Booking();
        booking.checksumcredit(amountcredit); // ส่งยอดเงินปัจจุบันไปเช็กค่าตั๋ว
    }

    // เรียกใช้ระบบหักเงินของร้านอาหาร (FoodShop)
    public void displayPayShopFood(){
        Shop foodshop = new FoodShop();
        foodshop.sumcredit(amountcredit,Amountfood); // ส่งยอดเงินไปหักลบจำนวนค่าอาหาร
    }

    // เรียกใช้ระบบหักเงินของร้านเครื่องดื่ม (DrinkShop)
    public void displayPayShopDrink(){
        DrinkShop drinkshop = new DrinkShop();
        drinkshop.sumcredit(amountcredit,Amountdrink); // ส่งยอดเงินไปหักลบจำนวนค่าเครื่องดื่ม
    }

    // เรียกใช้ระบบหักเงินของร้านขนม (SnackShop)
    public void displayPayShopSnack(){
        SnackShop snackshop = new SnackShop();
        snackshop.sumcredit(amountcredit,Amountsnack); // ส่งยอดเงินไปหักลบจำนวนค่าขนม
    }
    // ส่งคืนค่าไปเพื่อหักกับเงินคงเหลือ
    public int getAmountfood(int amountfood) {
        Amountfood = amountfood; // ยอดราคารวมของอาหารทั้งหมด
        return Amountfood;
    }
    // ส่งคืนค่าไปเพื่อหักกับเงินคงเหลือ
    public int getAmountdrink(int amountdrink) {
        Amountdrink = amountdrink; // ยอดราคารวมของเครื่องดื่มทั้งหมด
        return Amountdrink;
    }
    // ส่งคืนค่าไปเพื่อหักกับเงินคงเหลือ
    public int getAmountsnack(int  amountsnack) {
        Amountsnack = amountsnack; // ยอดราคารวมของขนมทั้งหมด
        return Amountsnack;
    }
}
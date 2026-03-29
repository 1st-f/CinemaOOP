package src.CinemaOOP;

import java.util.ArrayList;

// คลาส SnackShop สืบทอดคุณสมบัติมาจากคลาส Shop (ต้อง Override method payment และ sumcredit)
public class SnackShop extends Shop {


    // ตัวแปรเก็บราคาของสินค้าแต่ละเมนู (จะถูกกำหนดค่าตอนแสดงเมนูใน displaymenusnackshop)
    private int pricemenu1S = 0; // ราคาสินค้าเมนูที่ 1
    private int pricemenu2S = 0; // ราคาสินค้าเมนูที่ 2
    private int pricemenu3S = 0; // ราคาสินค้าเมนูที่ 3

    // ตัวแปร static เพื่อให้แชร์ค่าร่วมกันได้ทั้งโปรแกรม
    public static int countslotsnack = 0; // ตัวนับลำดับเมนูสำหรับแสดงผล
    public static int sumCDS = 0;         // ราคารวมทั้งหมดที่ต้องจ่าย (Total Price)
    private int amountsnack = 0;          // จำนวนเงินที่ใช้ซื้อขนมครั้งนี้

    // สร้าง Object Customerwallet เพื่อเชื่อมโยงกับระบบจัดการเงินของลูกค้า
    protected Customerwallet customerwallet = new Customerwallet();

    // Constructor เปล่าสำหรับสร้าง Object SnackShop เพื่อเรียกใช้ Method ทั่วไป
    public SnackShop() {}

    // Constructor สำหรับสร้าง Object สินค้า โดยรับชื่อสินค้าและราคาเป็น Parameter
    public SnackShop(String product, int credit) {
        this.product = product; // กำหนดชื่อสินค้าให้กับตัวแปรใน Parent Class (Shop)
        this.credit = credit;   // กำหนดราคาสินค้าให้กับตัวแปรใน Parent Class (Shop)
    }

    // Method สำหรับส่งจำนวนเงินที่ใช้ซื้อขนมไปอัปเดตในระบบ Customerwallet
    public int getmanysnack() {
        return customerwallet.getAmountsnack(amountsnack); // ส่งค่า amountsnack ไปคำนวณในระบบ Wallet
    }

    // Method คำนวณการจ่ายเงิน รับเลขเมนู (numberPD) และจำนวนที่ซื้อ (many) เป็น Parameter
    @Override
    public void payment(int numberPD, int many) {
        customerwallet.displayMycredit(); // แสดงยอดเครดิตปัจจุบันก่อนทำการซื้อ

        if (numberPD == 1) {
            // กรณีเลือกเมนูที่ 1
            sumCDS = pricemenu1S * many; // คำนวณราคารวม : ราคาเมนู 1 คูณจำนวนที่ซื้อ
            amountsnack = sumCDS;        // บันทึกยอดรวมเพื่อส่งไปอัปเดต Wallet
            if (sumCDS > Customerwallet.amountcredit) {    // ตรวจสอบว่าเครดิตไม่พอจ่าย
                System.out.println("Sorry! Not Buy Food");
                System.out.println("Total credit : " + sumCDS + " bath"); // แสดงยอดที่มี
                System.out.println("------------------------------");
                customerwallet.displayBalance(); // แสดงยอดเครดิตคงเหลือ
            }
            getmanysnack();              // ส่งยอดเงินไปหักจากระบบ Customerwallet
            customerwallet.displayPayShopSnack(); // แสดงยอดที่ต้องชำระ

        } else if (numberPD == 2) {
            // กรณีเลือกเมนูที่ 2
            sumCDS = pricemenu2S * many; // คำนวณราคารวม : ราคาเมนู 2 คูณจำนวนที่ซื้อ
            amountsnack = sumCDS;        // บันทึกยอดรวมเพื่อส่งไปอัปเดต Wallet
            if (sumCDS > Customerwallet.amountcredit) {    // ตรวจสอบว่าเครดิตไม่พอจ่าย
                System.out.println("Sorry! Not Buy Snack");
                System.out.println("Total credit : " + sumCDS + " bath"); // แสดงยอดที่มี
                System.out.println("------------------------------");
                customerwallet.displayBalance(); // แสดงยอดเครดิตคงเหลือ
            }
            getmanysnack();              // ส่งยอดเงินไปหักจากระบบ Customerwallet
            customerwallet.displayPayShopSnack(); // แสดงยอดที่ต้องชำระ

        } else if (numberPD == 3) {
            // กรณีเลือกเมนูที่ 3
            sumCDS = pricemenu3S * many; // คำนวณราคารวม : ราคาเมนู 3 คูณจำนวนที่ซื้อ
            amountsnack = sumCDS;        // บันทึกยอดรวมเพื่อส่งไปอัปเดต Wallet
            if (sumCDS > Customerwallet.amountcredit) {    // ตรวจสอบว่าเครดิตไม่พอจ่าย
                System.out.println("Sorry! Not Buy Food");
                System.out.println("Total credit : " + sumCDS + " bath"); // แสดงยอดที่มี
                System.out.println("------------------------------");
                customerwallet.displayBalance(); // แสดงยอดเครดิตคงเหลือ
            }
            getmanysnack();              // ส่งยอดเงินไปหักจากระบบ Customerwallet
            customerwallet.displayPayShopSnack(); // แสดงยอดที่ต้องชำระ
        }
    }

    // Method สำหรับสร้างข้อมูลเมนูสินค้าและแสดงรายการขนมทั้งหมด
    public void displaymenusnackshop() {
        ArrayList<SnackShop> MenuSnack = new ArrayList<SnackShop>(); // สร้าง ArrayList เก็บรายการขนม
        MenuSnack.add(new SnackShop("Ray", 65));      // เพิ่มสินค้าเมนูที่ 1 : Ray ราคา 65 บาท
        MenuSnack.add(new SnackShop("Popcon", 120));  // เพิ่มสินค้าเมนูที่ 2 : Popcon ราคา 120 บาท
        MenuSnack.add(new SnackShop("Churros", 75));  // เพิ่มสินค้าเมนูที่ 3 : Churros ราคา 75 บาท

        // วนลูปเรียก displaysnackshop() ของแต่ละ Object เพื่อแสดงผลสินค้าทีละรายการ
        for (SnackShop snack : MenuSnack) {
            snack.displaysnackshop(); // แสดงรายละเอียดของสินค้าแต่ละชิ้น
        }

        // ดึงราคาจาก ArrayList มาเก็บไว้ในตัวแปร pricemenu เพื่อใช้คำนวณใน Method payment
        pricemenu1S = MenuSnack.get(0).credit; // บันทึกราคาเมนูที่ 1
        pricemenu2S = MenuSnack.get(1).credit; // บันทึกราคาเมนูที่ 2
        pricemenu3S = MenuSnack.get(2).credit; // บันทึกราคาเมนูที่ 3
    }

    // Method สำหรับพิมพ์รายละเอียดของสินค้าแต่ละรายการในรูปแบบที่กำหนด
    public void displaysnackshop() {
        countslotsnack++; // เพิ่มค่าลำดับเมนูขึ้น 1 ทุกครั้งที่แสดงสินค้า
        if (countslotsnack > 3) {
            countslotsnack = 1; // รีเซ็ตลำดับกลับเป็น 1 เมื่อเกิน 3 (สำหรับการแสดงเมนูรอบใหม่)
        }

        System.out.println("----------------------------");
        System.out.println("[" + countslotsnack + "]");              // แสดงลำดับเมนู
        System.out.println("Product Name: " + product);             // แสดงชื่อสินค้า
        System.out.println("Credit Amount: " + credit + " Bath");   // แสดงราคาสินค้า
    }
}
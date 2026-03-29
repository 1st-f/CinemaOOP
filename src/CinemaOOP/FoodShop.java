package src.CinemaOOP;

import java.util.ArrayList;

// คลาส FoodShop สำหรับจัดการการขายอาหาร (เช่น Hotdog, Burger, Pizza) สืบทอดมาจากคลาส Shop
public class FoodShop extends Shop {

    // ตัวแปรเก็บราคาสินค้าแต่ละเมนู (จะถูกกำหนดค่าตอนแสดงเมนูใน displaymenufoodshop)
    private int pricemenu1F = 0; // ราคาสินค้าเมนูที่ 1
    private int pricemenu2F = 0; // ราคาสินค้าเมนูที่ 2
    private int pricemenu3F = 0; // ราคาสินค้าเมนูที่ 3

    // ตัวแปร static เพื่อให้แชร์ค่าร่วมกันได้ทั้งโปรแกรม
    public static int countslotfood = 0; // ตัวนับลำดับเมนูสำหรับแสดงผล
    public static int sumCDF = 0;        // ราคารวมทั้งหมดที่ต้องจ่าย (Total Price)
    private int amountfood = 0;                  // จำนวนเงินที่ใช้ซื้ออาหารครั้งนี้

    // สร้าง Object Customerwallet เพื่อเชื่อมโยงกับระบบจัดการเงินของลูกค้า
    protected Customerwallet customerwallet = new Customerwallet();

    // Constructor เปล่าสำหรับสร้าง Object FoodShop เพื่อเรียกใช้ Method ทั่วไป
    public FoodShop() {}

    // Constructor สำหรับสร้าง Object สินค้า โดยรับชื่อสินค้าและราคาเป็น Parameter
    public FoodShop(String product, int credit) {
        this.product = product; // กำหนดชื่อสินค้าให้กับตัวแปรใน Parent Class (Shop)
        this.credit = credit;   // กำหนดราคาสินค้าให้กับตัวแปรใน Parent Class (Shop)
    }

    // Method สำหรับส่งจำนวนเงินที่ใช้ซื้ออาหารไปอัปเดตในระบบ Customerwallet
    public int getmanyfood() {
        return customerwallet.getAmountfood(amountfood); // ส่งค่า amountfood ไปคำนวณในระบบ Wallet
    }

    // Method คำนวณการจ่ายเงิน รับเลขเมนู (numberPD) และจำนวนที่ซื้อ (many) เป็น Parameter
    @Override
    public void payment(int numberPD, int many) {
        customerwallet.displayMycredit(); // แสดงยอดเครดิตปัจจุบันก่อนทำการซื้อ

        if (numberPD == 1) {
            // กรณีเลือกเมนูที่ 1
            sumCDF = pricemenu1F * many; // คำนวณราคารวม : ราคาเมนู 1 คูณจำนวนที่ซื้อ
            amountfood = sumCDF;         // บันทึกยอดรวมเพื่อส่งไปอัปเดต Wallet
            if (sumCDF > Customerwallet.amountcredit) {    // ตรวจสอบว่าเครดิตไม่พอจ่าย
                System.out.println("Sorry! Not Buy Food");
                System.out.println("Total credit: " + sumCDF + " bath"); // แสดงยอดที่มี
                System.out.println("------------------------------");
                customerwallet.displayBalance(); // แสดงยอดเครดิตคงเหลือ
            }
            getmanyfood();               // ส่งยอดเงินไปหักจากระบบ Customerwallet
            customerwallet.displayPayShopFood(); // แสดงยอดที่ต้องชำระ


        } else if (numberPD == 2) {
            // กรณีเลือกเมนูที่ 2
            sumCDF = pricemenu2F * many; // คำนวณราคารวม : ราคาเมนู 2 คูณจำนวนที่ซื้อ
            amountfood = sumCDF;         // บันทึกยอดรวมเพื่อส่งไปอัปเดต Wallet
            if (sumCDF > Customerwallet.amountcredit) {    // ตรวจสอบว่าเครดิตไม่พอจ่าย
                System.out.println("Sorry! Not Buy Food");
                System.out.println("Total credit : " + sumCDF + " bath"); // แสดงยอดที่มี
                System.out.println("------------------------------");
                customerwallet.displayBalance(); // แสดงยอดเครดิตคงเหลือ
            }
            getmanyfood();               // ส่งยอดเงินไปหักจากระบบ Customerwallet
            customerwallet.displayPayShopFood(); // แสดงยอดที่ต้องชำระ


        } else if (numberPD == 3) {
            // กรณีเลือกเมนูที่ 3
            sumCDF = pricemenu3F * many; // คำนวณราคารวม : ราคาเมนู 3 คูณจำนวนที่ซื้อ
            amountfood = sumCDF;         // บันทึกยอดรวมเพื่อส่งไปอัปเดต Wallet
            if (sumCDF > Customerwallet.amountcredit) {    // ตรวจสอบว่าเครดิตไม่พอจ่าย
                System.out.println("Sorry! Not Buy Food");
                System.out.println("Total credit : " + sumCDF + " bath"); // แสดงยอดที่มี
                System.out.println("------------------------------");
                customerwallet.displayBalance(); // แสดงยอดเครดิตคงเหลือ
            }
            getmanyfood();               // ส่งยอดเงินไปหักจากระบบ Customerwallet
            customerwallet.displayPayShopFood(); // แสดงยอดที่ต้องชำระ

        }
    }

    // Method สำหรับสร้างข้อมูลเมนูสินค้าและแสดงรายการอาหารทั้งหมด
    public void displaymenufoodshop() {
        ArrayList<FoodShop> MenuFood = new ArrayList<FoodShop>(); // สร้าง ArrayList เก็บรายการอาหาร
        MenuFood.add(new FoodShop("Hotdog", 129)); // เพิ่มสินค้าเมนูที่ 1 : Hotdog ราคา 129 บาท
        MenuFood.add(new FoodShop("Burger", 159)); // เพิ่มสินค้าเมนูที่ 2 : Burger ราคา 159 บาท
        MenuFood.add(new FoodShop("Pizza", 299));  // เพิ่มสินค้าเมนูที่ 3 : Pizza ราคา 299 บาท

        // วนลูปเรียก displayfoodshop() ของแต่ละ Object เพื่อแสดงผลสินค้าทีละรายการ
        for (FoodShop food : MenuFood) {
            food.displayfoodshop(); // แสดงรายละเอียดของสินค้าแต่ละชิ้น
        }

        // ดึงราคาจาก ArrayList มาเก็บไว้ในตัวแปร pricemenu เพื่อใช้คำนวณใน Method payment
        pricemenu1F = MenuFood.get(0).credit; // บันทึกราคาเมนูที่ 1
        pricemenu2F = MenuFood.get(1).credit; // บันทึกราคาเมนูที่ 2
        pricemenu3F = MenuFood.get(2).credit; // บันทึกราคาเมนูที่ 3
    }

    // Method สำหรับพิมพ์รายละเอียดของสินค้าแต่ละรายการในรูปแบบที่กำหนด
    public void displayfoodshop() {
        countslotfood++; // เพิ่มค่าลำดับเมนูขึ้น 1 ทุกครั้งที่แสดงสินค้า
        if (countslotfood > 3) {
            countslotfood = 1; // รีเซ็ตลำดับกลับเป็น 1 เมื่อเกิน 3 (สำหรับการแสดงเมนูรอบใหม่)
        }

        System.out.println("----------------------------");
        System.out.println("[" + countslotfood + "]");           // แสดงลำดับเมนู
        System.out.println("Product Name: " + product);          // แสดงชื่อสินค้า
        System.out.println("Credit Amount: " + credit + " Bath"); // แสดงราคาสินค้า
    }
}
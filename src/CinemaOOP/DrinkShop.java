package src.CinemaOOP;

import java.util.ArrayList;

// คลาส DrinkShop สำหรับจัดการการขายเครื่องดื่ม โดยเชื่อมโยงกับ Interface Shop
public class DrinkShop extends Shop {

    // ตัวแปรเก็บราคาสินค้าแต่ละรายการที่ดึงมาจาก ArrayList
    private int pricemenu1D = 0;
    private int pricemenu2D = 0;
    private int pricemenu3D = 0;

    private int countslotdrink = 0; // ลำดับเมนูเครื่องดื่ม
    private int sumCDD = 0;          // ราคารวมของเครื่องดื่มที่สั่ง


    public int amountdrink = 0;

    // สร้าง Object ของ Balance เพื่อเรียกใช้ระบบเงินคงเหลือ
    protected Customerwallet customerwallet = new Customerwallet();

    // Constructor เปล่า
    public DrinkShop() {
    }

    // Constructor สำหรับสร้างสินค้าเครื่องดื่ม (ชื่อ, ราคา)
    public DrinkShop(String product, int credit) {
        this.product = product;
        this.credit = credit;
    }

    // Method สำหรับส่งจำนวนเงินที่ใช้ซื้ออาหารไปอัปเดตในระบบ Customerwallet
    public int getmanydrink (){
        return customerwallet.getAmountdrink(amountdrink);
    }

    // Method คำนวณการชำระเงิน (รับเลขเมนู และ จำนวนที่ซื้อ)
    @Override
    public void payment(int numberPD, int many) {
        customerwallet.displayMycredit(); // เรียกแสดงเครดิตที่มีอยู่ในปัจจุบัน

        // ตรวจสอบว่าผู้ใช้เลือกเครื่องดื่มหมายเลขอะไร (1, 2, 3)
        if (numberPD == 1) {
            // กรณีเลือกเมนูที่ 1
            sumCDD = pricemenu1D * many; // ราคาเมนู 1 * จำนวนที่สั่ง
            amountdrink = sumCDD; // บันทึกยอดรวมเพื่อส่งไปอัปเดต Wallet
            // ตรวจสอบเบื้องต้นว่ายอดเงินพอจ่ายหรือไม่
            if (sumCDD > Customerwallet.amountcredit) {
                System.out.println("Sorry! Not Buy Drink");
                System.out.println("Total credit : " + sumCDD + " bath");
                System.out.println("------------------------------");
                customerwallet.displayBalance();
            }
            getmanydrink();  // ส่งยอดเงินไปหักจากระบบ Customerwallet
            customerwallet.displayPayShopDrink(); // แสดงยอดที่ต้องจ่ายสำหรับเครื่องดื่ม

        } else if (numberPD == 2) {
            // กรณีเลือกเมนูที่ 2
            sumCDD = pricemenu2D * many; // คำนวณราคารวม : ราคาเมนู 2 คูณจำนวนที่ซื้อ
            amountdrink = sumCDD; // บันทึกยอดรวมเพื่อส่งไปอัปเดต Wallet
            if (sumCDD > Customerwallet.amountcredit) {
                System.out.println("Sorry! Not Buy Drink");
                System.out.println("Total credit: " + sumCDD + " bath");
                System.out.println("------------------------------");
                customerwallet.displayBalance();
            }
            getmanydrink();  // ส่งยอดเงินไปหักจากระบบ Customerwallet
            customerwallet.displayPayShopDrink(); // แสดงยอดที่ต้องจ่ายสำหรับเครื่องดื่ม

        } else if (numberPD == 3) {
            // กรณีเลือกเมนูที่ 3
            sumCDD = pricemenu3D * many; // คำนวณราคารวม : ราคาเมนู 3 คูณจำนวนที่ซื้อ
            amountdrink = sumCDD; // บันทึกยอดรวมเพื่อส่งไปอัปเดต Wallet
            if (sumCDD > Customerwallet.amountcredit) {
                System.out.println("Sorry! Not Buy Drink");
                System.out.println("Total credit : " + sumCDD + " bath");
                System.out.println("------------------------------");
                customerwallet.displayBalance();
            }
            getmanydrink();  // ส่งยอดเงินไปหักจากระบบ Customerwallet
            customerwallet.displayPayShopDrink(); // แสดงยอดที่ต้องจ่ายสำหรับเครื่องดื่ม

        }
    }

    // Method สำหรับเตรียมข้อมูลเมนูและแสดงรายการเครื่องดื่มทั้งหมด
    public void displaymenudrinkshop() {
        ArrayList<DrinkShop> MenuDrink = new ArrayList<DrinkShop>();
        // เพิ่มข้อมูลเครื่องดื่มเข้าไปใน List
        MenuDrink.add(new DrinkShop("Fanta", 70));
        MenuDrink.add(new DrinkShop("Pepsi", 75));
        MenuDrink.add(new DrinkShop("Coca-Cola", 75));

        // วนลูปเพื่อพิมพ์เมนูออกมาทีละรายการ
        for (DrinkShop drink : MenuDrink) {
            drink.displaydrinkshop();
        }

        // บันทึกราคาสินค้าจาก List ลงตัวแปร เพื่อนำไปใช้คำนวณในตอนจ่ายเงิน (payment)
        pricemenu1D = MenuDrink.get(0).credit;
        pricemenu2D = MenuDrink.get(1).credit;
        pricemenu3D = MenuDrink.get(2).credit;
    }

    // Method สำหรับพิมพ์รูปแบบการแสดงผลของเครื่องดื่มแต่ละรายการ
    public void displaydrinkshop() {
        countslotdrink++; // เพิ่มลำดับเมนู
        // หากลำดับเกิน 3 ให้รีเซ็ตกลับไปเริ่ม 1 (สำหรับการแสดงผลรอบใหม่)
        if (countslotdrink > 3) {
            countslotdrink = 1;
        }

        System.out.println("----------------------------");
        System.out.println("[" + countslotdrink + "]");
        System.out.println("Product Name: " + product);
        System.out.println("Credit Amount: " + credit + " Bath");
    }
}
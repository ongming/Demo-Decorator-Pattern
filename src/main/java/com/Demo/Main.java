package com.Demo;
import com.Demo.Decorator.*;

public class Main {
    public static void main(String[] args) {
        // 1. Khởi tạo một ly trà sữa gốc
        Beverage order1 = new MilkTea();
        Beverage order2 = new MilkTea();

        // 2. Bọc thêm Trân châu
        order1 = new Pearl(order1);
        order2 = new Pearl(order2);

        // 3. Bọc thêm Cheese (lúc này order đã bao gồm MilkTea + Pearl)
        order1 = new Cheese(order1);

        // 4. Kết quả
        System.out.println("Sản phẩm: " + order1.getDescription());
        System.out.println("Tổng tiền: " + order1.cost() + " VNĐ");

        System.out.println("Sản phẩm: " + order2.getDescription());
        System.out.println("Tổng tiền: " + order2.cost() + " VNĐ");
    }
}

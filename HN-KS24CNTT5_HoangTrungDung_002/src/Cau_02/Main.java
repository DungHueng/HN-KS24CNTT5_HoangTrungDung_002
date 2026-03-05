package Cau_02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Mời bạn nhập chuỗi: ");
        String n = sc.nextLine();

        Cau_02 cau02 = new Cau_02(n);

        if (!cau02.isValid()){
            System.err.println("--- Chuỗi không được để trống ---");
            return;
        }

        cau02.process();
        cau02.display();
    }
}

package baitapbuoi12_2;

import java.util.Scanner;

public class Bai1 {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten sinh vien: ");
        String ten = sc.nextLine();

        System.out.print("Nhap ma sinh vien: ");
        String maSV = sc.nextLine();

        System.out.print("Nhap diem Toan: ");
        double toan = sc.nextDouble();

        System.out.print("Nhap diem Ly: ");
        double ly = sc.nextDouble();

        System.out.print("Nhap diem Hoa: ");
        double hoa = sc.nextDouble();

        double dtb = (toan + ly + hoa) / 3;

        String xepLoai;

        if (dtb >= 9) {
            xepLoai = "Xuat Sac";
        } else if (dtb >= 8) {
            xepLoai = "Gioi";
        } else if (dtb >= 7) {
            xepLoai = "Kha";
        } else {
            xepLoai = "Yeu";
        }

        System.out.println("\nTHONG TIN SINH VIEN");
        System.out.println("Ten: " + ten);
        System.out.println("Ma SV: " + maSV);
        System.out.println("Diem Toan: " + toan);
        System.out.println("Diem Ly: " + ly);
        System.out.println("Diem Hoa: " + hoa);
        System.out.println("Diem trung binh: " + dtb);
        System.out.println("Xep loai: " + xepLoai);

        sc.close();
    }
}

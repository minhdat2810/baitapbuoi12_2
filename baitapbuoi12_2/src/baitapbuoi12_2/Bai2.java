package baitapbuoi12_2;

import java.util.ArrayList;
import java.util.Scanner;

public class Bai2 {

	static ArrayList<SinhVien> danhSach = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        taoDuLieuGia();

        int choice;

        do {

            System.out.println("\nQUAN LY SINH VIEN");
            System.out.println("1. Hien thi danh sach sinh vien");
            System.out.println("2. Them sinh vien");
            System.out.println("3. Sinh vien co DTB cao nhat");
            System.out.println("4. Hien thi sinh vien Yeu");
            System.out.println("5. Tim sinh vien theo ten");
            System.out.println("6. Tim sinh vien theo ma");
            System.out.println("7. Xoa sinh vien theo ma");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    hienThiDanhSach();
                    break;

                case 2:
                    themSinhVien(sc);
                    break;

                case 3:
                    timSinhVienDiemCaoNhat();
                    break;

                case 4:
                    hienThiSinhVienYeu();
                    break;

                case 5:
                    timTheoTen(sc);
                    break;

                case 6:
                    timTheoMa(sc);
                    break;

                case 7:
                    xoaTheoMa(sc);
                    break;

                case 0:
                    System.out.println("Ket thuc chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (choice != 0);

        sc.close();
    }

    public static void taoDuLieuGia() {

        danhSach.add(
            new SinhVien("Nguyen Van An", "SV001", 8, 9, 8)
        );

        danhSach.add(
            new SinhVien("Tran Thi Binh", "SV002", 9, 9, 10)
        );

        danhSach.add(
            new SinhVien("Le Van Cuong", "SV003", 5, 6, 5)
        );

        danhSach.add(
            new SinhVien("Pham Thi Dung", "SV004", 7, 7, 8)
        );

        danhSach.add(
            new SinhVien("Hoang Van Em", "SV005", 4, 5, 4)
        );
    }

    public static void hienThiDanhSach() {

        System.out.println("\nDANH SACH SINH VIEN");

        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong");
            return;
        }

        for (SinhVien sv : danhSach) {
            sv.hienThi();
        }
    }

    public static void themSinhVien(Scanner sc) {

        System.out.println("\nTHEM SINH VIEN");

        System.out.print("Nhap ten: ");
        String ten = sc.nextLine();

        System.out.print("Nhap ma SV: ");
        String maSV = sc.nextLine();

        System.out.print("Nhap diem Toan: ");
        double toan = sc.nextDouble();

        System.out.print("Nhap diem Ly: ");
        double ly = sc.nextDouble();

        System.out.print("Nhap diem Hoa: ");
        double hoa = sc.nextDouble();

        SinhVien sv = new SinhVien(
            ten,
            maSV,
            toan,
            ly,
            hoa
        );

        danhSach.add(sv);

        System.out.println("Them sinh vien thanh cong");
    }


    public static void timSinhVienDiemCaoNhat() {

        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong");
            return;
        }

        SinhVien svMax = danhSach.get(0);

        for (SinhVien sv : danhSach) {

            if (sv.tinhDiemTrungBinh() >
                svMax.tinhDiemTrungBinh()) {

                svMax = sv;
            }
        }

        System.out.println("\nSINH VIEN CO DTB CAO NHAT");
        svMax.hienThi();
    }


    public static void hienThiSinhVienYeu() {

        System.out.println("\nDANH SACH SINH VIEN YEU");

        boolean timThay = false;

        for (SinhVien sv : danhSach) {

            if (sv.xepLoai().equals("Yeu")) {

                sv.hienThi();
                timThay = true;
            }
        }

        if (!timThay) {
            System.out.println("Khong co sinh vien Yeu");
        }
    }


    public static void timTheoTen(Scanner sc) {

        System.out.print("\nNhap ten can tim: ");
        String tenCanTim = sc.nextLine();

        boolean timThay = false;

        for (SinhVien sv : danhSach) {

            if (sv.getTen().equalsIgnoreCase(tenCanTim)) {

                sv.hienThi();
                timThay = true;
            }
        }

        if (!timThay) {
            System.out.println("Khong tim thay sinh vien");
        }
    }


    public static void timTheoMa(Scanner sc) {

        System.out.print("\nNhap ma SV can tim: ");
        String maCanTim = sc.nextLine();

        boolean timThay = false;

        for (SinhVien sv : danhSach) {

            if (sv.getMaSV().equalsIgnoreCase(maCanTim)) {

                sv.hienThi();
                timThay = true;
                break;
            }
        }

        if (!timThay) {
            System.out.println("Khong tim thay sinh vien");
        }
    }

    public static void xoaTheoMa(Scanner sc) {

        System.out.print("\nNhap ma SV can xoa: ");
        String maCanXoa = sc.nextLine();

        for (int i = 0; i < danhSach.size(); i++) {

            if (danhSach.get(i)
                    .getMaSV()
                    .equalsIgnoreCase(maCanXoa)) {

                danhSach.remove(i);

                System.out.println("Xoa sinh vien thanh cong");
                return;
            }
        }

        System.out.println("Khong tim thay sinh vien");
    }
}

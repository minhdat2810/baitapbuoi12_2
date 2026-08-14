package baitapbuoi12_2;

public class SinhVien {

	private String ten;
    private String maSV;
    private double toan;
    private double ly;
    private double hoa;

    public SinhVien(String ten, String maSV, double toan, double ly, double hoa) {
        this.ten = ten;
        this.maSV = maSV;
        this.toan = toan;
        this.ly = ly;
        this.hoa = hoa;
    }

    public String getTen() {
        return ten;
    }

    public String getMaSV() {
        return maSV;
    }

    public double getToan() {
        return toan;
    }

    public double getLy() {
        return ly;
    }

    public double getHoa() {
        return hoa;
    }

    public double tinhDiemTrungBinh() {
        return (toan + ly + hoa) / 3;
    }

    public String xepLoai() {

        double dtb = tinhDiemTrungBinh();

        if (dtb >= 9) {
            return "Xuat Sac";
        } else if (dtb >= 8) {
            return "Gioi";
        } else if (dtb >= 7) {
            return "Kha";
        } else {
            return "Yeu";
        }
    }

    public void hienThi() {

        System.out.println(
            "Ma SV: " + maSV +
            " | Ten: " + ten +
            " | Toan: " + toan +
            " | Ly: " + ly +
            " | Hoa: " + hoa +
            " | DTB: " + String.format("%.2f", tinhDiemTrungBinh()) +
            " | Xep loai: " + xepLoai()
        );
    }

}

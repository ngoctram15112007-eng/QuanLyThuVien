package baitaptuan9;

import java.util.Scanner;

public class SachThamKhao extends Sach {
    public double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    public void nhapThongTin() {
        super.nhapThongTin();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập thuế: ");
        thue = Double.parseDouble(sc.nextLine());
    }

    public double ThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void hienthiThongTin() {
        super.hienthiThongTin();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + ThanhTien());
    }
}
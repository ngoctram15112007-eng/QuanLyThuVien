
package baitaptuan10;

import java.sql.Date;
import java.util.Scanner;

public abstract class Sach implements IThanhtien {
    protected static Scanner sc = new Scanner(System.in);
    protected String maSach;
    protected String tenSach;
    protected Date ngayNhap;
    protected int soLuong;
    protected double dongia;
    protected String nxb;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, Date ngayNhap, int soLuong, double dongia, String nxb) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.ngayNhap = ngayNhap;
        this.soLuong = soLuong;
        this.dongia = dongia;
        this.nxb = nxb;
    }

    public void nhap() {
        System.out.print("Nhap ma sach: ");
        this.maSach = sc.nextLine();
        System.out.print("Nhap ten sach: ");
        this.tenSach = sc.nextLine();
        System.out.print("Nhap ngay nhap (yyyy-mm-dd): ");
        this.ngayNhap = Date.valueOf(sc.nextLine());
        System.out.print("Nhap so luong: ");
        this.soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap don gia: ");
        this.dongia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap nha xuat ban: ");
        this.nxb = sc.nextLine();
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public void InThongTinSach() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ten sach: " + tenSach);
        System.out.println("Ngay nhap: " + ngayNhap);
        System.out.println("So luong: " + soLuong);
        System.out.println("Don gia: " + dongia);
        System.out.println("Nha xuat ban: " + nxb);
    }
}

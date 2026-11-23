package baitaptuan9;

import java.util.Scanner;

public class Sach {
    protected String maSach;
    protected String ngayNhap;
    protected String nhaXuatBan;
    protected double donGia;
    protected int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.nhaXuatBan = nhaXuatBan;
        this.donGia = donGia;
        this.soLuong = soLuong;

    }

    public void nhapThongTin() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sách: ");
        maSach = sc.nextLine();
        System.out.print("Nhập ngày nhập (dd/mm/yyyy): ");
        ngayNhap = sc.nextLine();
        System.out.print("Nhập nhà xuất bản: ");
        nhaXuatBan = sc.nextLine();
        System.out.print("Nhập đơn giá: ");
        donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhập số lượng: ");
        soLuong = Integer.parseInt(sc.nextLine());

    }

    public void hienthiThongTin() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ngay nhap: " + ngayNhap);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double ThanhTien() {
        return 0;
    }
}

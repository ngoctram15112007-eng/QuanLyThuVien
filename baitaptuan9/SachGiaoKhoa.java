package baitaptuan9;

import java.util.Scanner;
import java.sql.Date;

public class SachGiaoKhoa extends Sach {
    public String tinhTrang;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String tinhTrang) {
        super();
        this.tinhTrang = tinhTrang;
    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan,
            String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    public double ThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi"))
            return soLuong * donGia;
        else
            return soLuong * donGia * 0.5;
    }

    @Override
    public void hienthiThongTin() {
        super.hienthiThongTin();
        System.out.println("tinh trang: " + tinhTrang);
        System.out.println("Thanh tien: " + ThanhTien());
    }

}

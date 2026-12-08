
package baitaptuan10;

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

    public SachGiaoKhoa(String tinhTrang, String maSach, String tenSach,
            Date ngayNhap, int soLuong, double dongia, String nxb) {
        super(maSach, tenSach, ngayNhap, soLuong, dongia, nxb);
        this.tinhTrang = tinhTrang;
    }

    public void nhap() {
        super.nhap();

        System.out.print("Nhap tinh trang (moi/cu): ");
        this.tinhTrang = sc.nextLine();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return soLuong * dongia;
        } else {
            return soLuong * dongia * 0.5;
        }
    }

    @Override
    public void InThongTinSach() {
        super.InThongTinSach();
        System.out.println("Tinh trang: " + tinhTrang);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}

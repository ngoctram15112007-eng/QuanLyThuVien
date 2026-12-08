
package baitaptuan10;

import java.sql.Date;

public class SachThamKhao extends Sach {
    public double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(double thue) {
        super();
        this.thue = thue;
    }

    public SachThamKhao(double thue, String maSach, String tenSach,
            Date ngayNhap, int soLuong, double dongia, String nxb) {
        super(maSach, tenSach, ngayNhap, soLuong, dongia, nxb);
        this.thue = thue;
    }

    public void nhap() {
        super.nhap();

        System.out.print("Nhap thue: ");
        this.thue = Double.parseDouble(sc.nextLine());
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * dongia + thue;
    }

    @Override
    public void InThongTinSach() {
        super.InThongTinSach();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}

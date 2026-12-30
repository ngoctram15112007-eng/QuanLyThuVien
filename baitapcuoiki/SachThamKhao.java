package baitapcuoiki;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan,
            int namXuatBan, int soLuong, double donGia, double thue) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, soLuong, donGia);
        this.setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thue khong duoc am!");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toFileString() {
        return "STK;" + getMaSach() + ";" + getTenSach() + ";" + getNhaXuatBan() + ";"
                + getNamXuatBan() + ";" + getSoLuong() + ";" + getDonGia() + ";" + thue;
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString() + String.format(" | Thue: %,.0f | Thanh tien: %,.0f",
                thue, tinhThanhTien());
    }
}
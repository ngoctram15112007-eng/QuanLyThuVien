package baitapcuoiki;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan,
            int namXuatBan, int soLuong, double donGia, String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, soLuong, donGia);
        this.setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null || (!tinhTrang.equalsIgnoreCase("moi") && !tinhTrang.equalsIgnoreCase("cu"))) {
            throw new IllegalArgumentException("Tinh trang chi nhan 'moi' hoac 'cu'!");
        }
        this.tinhTrang = tinhTrang.toLowerCase();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toFileString() {
        return "SGK;" + getMaSach() + ";" + getTenSach() + ";" + getNhaXuatBan() + ";"
                + getNamXuatBan() + ";" + getSoLuong() + ";" + getDonGia() + ";" + tinhTrang;
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString() + String.format(" | Tinh trang: %s | Thanh tien: %,.0f",
                tinhTrang, tinhThanhTien());
    }
}
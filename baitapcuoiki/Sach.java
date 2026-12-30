package baitapcuoiki;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private int namXuatBan;
    private int soLuong;
    private double donGia;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String nhaXuatBan, int namXuatBan, int soLuong, double donGia) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.setNamXuatBan(namXuatBan);
        this.nhaXuatBan = nhaXuatBan;
        this.setSoLuong(soLuong);
        this.setDonGia(donGia);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        if (namXuatBan < 1900 || namXuatBan > 2026) {
            throw new IllegalArgumentException("Nam xuat ban khong hop le (1900 - 2026)!");
        }
        this.namXuatBan = namXuatBan;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0!");
        }
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am!");
        }
        this.donGia = donGia;
    }

    public abstract String toFileString();

    @Override
    public String toString() {
        return String.format("Ma: %s | Ten: %s | NXB: %s | Nam XB: %d | SL: %d | Don gia: %,.0f",
                maSach, tenSach, nhaXuatBan, namXuatBan, soLuong, donGia);
    }
}

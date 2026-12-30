package baitapcuoiki;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class DSSach {
    private ArrayList<Sach> ds;
    private static final String TEN_FILE = "SACH.TXT";

    public DSSach() {
        this.ds = new ArrayList<>();
    }

    public ArrayList<Sach> getDs() {
        return ds;
    }

    public void themSach(Sach s) {
        if (s == null) {
            throw new IllegalArgumentException("Sach them vao khong duoc null!");
        }
        for (Sach item : ds) {
            if (item.getMaSach().equalsIgnoreCase(s.getMaSach())) {
                throw new IllegalArgumentException("Ma sach da ton tai: " + s.getMaSach());
            }
        }
        ds.add(s);
    }

    public Sach timTheoMa(String ma) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma)) {
                return s;
            }
        }
        throw new NoSuchElementException("Khong tim thay sach co ma: " + ma);
    }

    public void suaSach(String ma, String tenMoi, String nxbMoi, int namMoi, int slMoi, double donGiaMoi) {
        Sach s = timTheoMa(ma);
        s.setTenSach(tenMoi);
        s.setNhaXuatBan(nxbMoi);
        s.setNamXuatBan(namMoi);
        s.setSoLuong(slMoi);
        s.setDonGia(donGiaMoi);
    }

    public void xoaSach(String ma) {
        Sach s = timTheoMa(ma);
        ds.remove(s);
    }

    public void hienThiDanhsach() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach sach dang trong.");
            return;
        }
        System.out.println("\n=============================DANH SACH SACH=======================");
        for (Sach s : ds) {
            System.out.println(s.toString());
        }
        System.out.println("\n=================================================================");
    }

    public double tongTienSGK() {
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tongTienSTK() {
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tongTienTatCa() {
        double tong = 0;
        for (Sach s : ds) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double trungBinhDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            return 0;
        }
        return tongDonGia / dem;
    }

    public void xuatSGKTheoNXB(String nxb) {
        boolean timThay = false;
        System.out.println("\n----SACH GIAO KHOA CUA NXB:" + nxb + "------");
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                System.out.println(s);
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa nao cua NXB: " + nxb);
        }
    }

    public void ghiFile() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TEN_FILE))) {
            for (Sach s : ds) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    public void docFile() throws IOException {
        File file = new File(TEN_FILE);
        if (!file.exists()) {
            throw new FileNotFoundException("Chua co file " + TEN_FILE);
        }

        ArrayList<Sach> dsTam = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int soDong = 0;
            while ((line = br.readLine()) != null) {
                soDong++;
                if (line.isEmpty())
                    continue;

                String[] p = line.split(";");
                if (p.length != 8) {
                    System.out.println("Bo qua dong " + soDong + " (sai dinh dang).");
                    continue;
                }

                try {
                    String loai = p[0];
                    String ma = p[1];
                    String ten = p[2];
                    String nxb = p[3];
                    int nam = Integer.parseInt(p[4]);
                    int sl = Integer.parseInt(p[5]);
                    double gia = Double.parseDouble(p[6]);
                    String thuocTinhRieng = p[7];

                    Sach s;
                    if (loai.equalsIgnoreCase("SGK")) {
                        s = new SachGiaoKhoa(ma, ten, nxb, nam, sl, gia, thuocTinhRieng);
                    } else if (loai.equalsIgnoreCase("STK")) {
                        double thue = Double.parseDouble(thuocTinhRieng);
                        s = new SachThamKhao(ma, ten, nxb, nam, sl, gia, thue);
                    } else {
                        System.out.println("Bo qua dong " + soDong + " (loai sach khong hop le).");
                        continue;
                    }
                    boolean trungMa = false;
                    for (Sach item : dsTam) {
                        if (item.getMaSach().equalsIgnoreCase(s.getMaSach())) {
                            trungMa = true;
                            break;
                        }
                    }
                    if (trungMa) {
                        System.out.println("Bo qua dong " + soDong + " (trung ma sach: " + s.getMaSach() + ").");
                        continue;
                    }

                    dsTam.add(s);
                } catch (IllegalArgumentException e) {
                    System.out.println("Bo qua dong " + soDong + " (" + e.getMessage() + ").");
                }

            }
        }
        ds = dsTam;
    }
}
package baitaptuan10;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> ds = new ArrayList<>();

        System.out.print("Nhap so luong sach giao khoa: ");
        int soLuongSGK = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < soLuongSGK; i++) {
            System.out.println("\nNhap sach giao khoa thu " + (i + 1));
            SachGiaoKhoa sgk = new SachGiaoKhoa();
            sgk.nhap();
            ds.add(sgk);
        }

        System.out.print("\nNhap so luong sach tham khao: ");
        int soLuongSTK = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < soLuongSTK; i++) {
            System.out.println("\nNhap sach tham khao thu " + (i + 1));
            SachThamKhao stk = new SachThamKhao();
            stk.nhap();
            ds.add(stk);
        }
        double tongSGK = 0;
        double tongSTK = 0;
        double tongDonGiaSTK = 0;
        int demSTK = 0;

        System.out.println("\n========== DANH SACH SACH ==========");
        for (Sach s : ds) {
            System.out.println("-------------------------");
            s.InThongTinSach();

            double thanhTien = s.tinhThanhTien();
            if (s instanceof SachGiaoKhoa) {
                tongSGK += thanhTien;
            } else if (s instanceof SachThamKhao) {
                tongSTK += thanhTien;
                tongDonGiaSTK += s.dongia;
                demSTK++;
            }
        }
        double tongTatCaSach = tongSGK + tongSTK;

        System.out.println("\n========== TONG THANH TIEN ==========");
        System.out.println("Tong tien sach giao khoa: " + tongSGK);
        System.out.println("Tong tien sach tham khao: " + tongSTK);
        System.out.println("Tong tien tat ca sach trong thu vien: " + tongTatCaSach);

        System.out.println("\n========== TRUNG BINH DON GIA SACH THAM KHAO ==========");
        if (demSTK > 0) {
            System.out.println("Trung binh cong don gia sach tham khao: " + (tongDonGiaSTK / demSTK));
        } else {
            System.out.println("Khong co sach tham khao!");
        }

        System.out.println("\n========== SACH GIAO KHOA NXB X ==========");
        boolean timThay = false;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.nxb.equalsIgnoreCase("X")) {
                System.out.println("-------------------------");
                s.InThongTinSach();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong co sach giao khoa cua NXB X!");
        }
        sc.close();
    }
}
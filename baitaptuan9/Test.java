package baitaptuan9;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public Test() {
    }

    public static void main(String[] args) {
        ArrayList<Sach> dsSach = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng sách: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhập sách thứ " + (i + 1) + " ---");
            System.out.print("Chọn loại (1: Sách giáo khoa, 2: Sách tham khảo): ");
            int loai = Integer.parseInt(sc.nextLine());
            Sach s;
            if (loai == 1) {
                s = new SachGiaoKhoa();
            } else {
                s = new SachThamKhao();
            }
            s.nhapThongTin();
            dsSach.add(s);
        }
        System.out.println("\n=== DANH SÁCH SÁCH ===");
        for (Sach s : dsSach) {
            s.hienthiThongTin();
            System.out.println("-------------------------");
        }

        // Tính tổng thành tiền cho từng loại & trung bình cộng đơn giá sách tham khảo
        double tongThanhTienSGK = 0;
        double tongThanhTienSTK = 0;
        double tongDonGiaSTK = 0;
        int demSTK = 0;

        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                tongThanhTienSGK += s.ThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongThanhTienSTK += s.ThanhTien();
                tongDonGiaSTK += s.donGia;
                demSTK++;
            }
        }

        System.out.println("\n=== TỔNG THÀNH TIỀN & TRUNG BÌNH CỘNG ===");
        System.out.println("Tổng thành tiền sách giáo khoa: " + tongThanhTienSGK);
        System.out.println("Tổng thành tiền sách tham khảo: " + tongThanhTienSTK);
        if (demSTK > 0) {
            System.out.println("Trung bình cộng đơn giá sách tham khảo: " + (tongDonGiaSTK / demSTK));
        } else {
            System.out.println("Không có sách tham khảo để tính trung bình cộng đơn giá.");
        }

        // Xuất ra các sách giáo khoa của nhà xuất bản X
        System.out.print("\nNhập tên nhà xuất bản X cần tìm: ");
        String nxbX = sc.nextLine();
        System.out.println("=== SÁCH GIÁO KHOA CỦA NXB " + nxbX + " ===");
        boolean timThay = false;
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa && s.nhaXuatBan.equalsIgnoreCase(nxbX)) {
                s.hienthiThongTin();
                System.out.println("-------------------------");
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Không tìm thấy sách giáo khoa nào của nhà xuất bản " + nxbX);
        }
    }
}
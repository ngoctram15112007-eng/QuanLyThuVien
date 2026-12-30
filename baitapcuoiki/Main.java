package baitapcuoiki;

import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        DSSach ql = new DSSach();
        int chon = -1;

        do {
            System.out.println("\n========= QUAN LY THU VIEN =========");
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Hien thi danh sach sach");
            System.out.println("4. Tim sach theo ma");
            System.out.println("5. Sua thong tin sach theo ma");
            System.out.println("6. Xoa sach theo ma");
            System.out.println("7. Thong ke tong tien & TB don gia STK");
            System.out.println("8. Xuat SGK theo nha xuat ban");
            System.out.println("9. Ghi danh sach vao file SACH.TXT");
            System.out.println("10. Doc danh sach tu file SACH.TXT");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");

            try {
                chon = Integer.parseInt(sc.nextLine());
                switch (chon) {
                    case 1:
                        ql.themSach(nhapSGK());
                        System.out.println("Them sach giao khoa thanh cong!");
                        break;
                    case 2:
                        ql.themSach(nhapSTK());
                        System.out.println("Them sach tham khao thanh cong!");
                        break;
                    case 3:
                        ql.hienThiDanhsach();
                        break;
                    case 4:
                        System.out.print("Nhap ma sach can tim: ");
                        System.out.println(ql.timTheoMa(sc.nextLine()));
                        break;
                    case 5:
                        suaThongTin(ql);
                        break;
                    case 6:
                        System.out.print("Nhap ma sach can xoa: ");
                        ql.xoaSach(sc.nextLine());
                        System.out.println("Xoa thanh cong!");
                        break;
                    case 7:
                        System.out.printf("Tong tien SGK: %,.0f\n", ql.tongTienSGK());
                        System.out.printf("Tong tien STK: %,.0f\n", ql.tongTienSTK());
                        System.out.printf("Tong tien tat ca sach: %,.0f\n", ql.tongTienTatCa());
                        System.out.printf("Trung binh don gia STK: %,.0f\n", ql.trungBinhDonGiaSTK());
                        break;
                    case 8:
                        System.out.print("Nhap ten nha xuat ban: ");
                        ql.xuatSGKTheoNXB(sc.nextLine());
                        break;
                    case 9:
                        ql.ghiFile();
                        System.out.println("Da ghi du lieu vao SACH.TXT!");
                        break;
                    case 10:
                        ql.docFile();
                        System.out.println("Da doc du lieu tu SACH.TXT!");
                        break;
                    case 0:
                        System.out.println("Tam biet!");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap dung dinh dang so!");
            } catch (IllegalArgumentException | NoSuchElementException e) {
                System.out.println("Loi nghiep vu: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi file: " + e.getMessage());
            }
        } while (chon != 0);
    }

    private static SachGiaoKhoa nhapSGK() {
        System.out.print("Ma sach: ");
        String ma = sc.nextLine();
        System.out.print("Ten sach: ");
        String ten = sc.nextLine();
        System.out.print("Nam xuat ban: ");
        int nam = Integer.parseInt(sc.nextLine());
        System.out.print("Nha xuat ban: ");
        String nxb = sc.nextLine();
        System.out.print("So luong: ");
        int sl = Integer.parseInt(sc.nextLine());
        System.out.print("Don gia: ");
        double gia = Double.parseDouble(sc.nextLine());
        System.out.print("Tinh trang (moi/cu): ");
        String tt = sc.nextLine();
        return new SachGiaoKhoa(ma, ten, nxb, nam, sl, gia, tt);
    }

    private static SachThamKhao nhapSTK() {
        System.out.print("Ma sach: ");
        String ma = sc.nextLine();
        System.out.print("Ten sach: ");
        String ten = sc.nextLine();
        System.out.print("Nam xuat ban: ");
        int nam = Integer.parseInt(sc.nextLine());
        System.out.print("Nha xuat ban: ");
        String nxb = sc.nextLine();
        System.out.print("So luong: ");
        int sl = Integer.parseInt(sc.nextLine());
        System.out.print("Don gia: ");
        double gia = Double.parseDouble(sc.nextLine());
        System.out.print("Thue: ");
        double thue = Double.parseDouble(sc.nextLine());
        return new SachThamKhao(ma, ten, nxb, nam, sl, gia, thue);
    }

    private static void suaThongTin(DSSach ql) {
        System.out.print("Nhap ma sach can sua: ");
        String ma = sc.nextLine();
        System.out.print("Ten moi: ");
        String ten = sc.nextLine();
        System.out.print("Nam XB moi: ");
        int nam = Integer.parseInt(sc.nextLine());
        System.out.print("NXB moi: ");
        String nxb = sc.nextLine();
        System.out.print("So luong moi: ");
        int sl = Integer.parseInt(sc.nextLine());
        System.out.print("Don gia moi: ");
        double gia = Double.parseDouble(sc.nextLine());
        ql.suaSach(ma, ten, nxb, nam, sl, gia);
        System.out.println("Cap nhat thanh cong!");
    }
}
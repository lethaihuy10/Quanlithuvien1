import java.util.Scanner;

interface IThanhtien {
    public void tinhThanhTien();
}

abstract class Sach implements IThanhtien {
    protected String maSach;
    protected String tenSach;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;
    protected double thanhTien;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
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

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        this.maSach = sc.nextLine();
        System.out.print("Nhap ten sach: ");
        this.tenSach = sc.nextLine();
        System.out.print("Nhap don gia: ");
        this.donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap so luong: ");
        this.soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap nha xuat ban: ");
        this.nhaXuatBan = sc.nextLine();
    }

    public void xuat() {
        System.out.printf("Ma: %s | Ten: %s | Don gia: %.2f | SL: %d | NXB: %s | Thanh tien: %.2f%n",
                maSach, tenSach, donGia, soLuong, nhaXuatBan, thanhTien);
    }

    @Override
    public abstract void tinhThanhTien();
}

class SachGiaoKhoa extends Sach {
    private String tinhTrang; 

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong,
                        String nhaXuatBan, String tinhTrang) {
        super(maSach, tenSach, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
        tinhThanhTien();
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
        tinhThanhTien();
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap tinh trang (moi / cu): ");
        this.tinhTrang = sc.nextLine();
        tinhThanhTien();
    }

    @Override
    public void tinhThanhTien() {
        if ("moi".equalsIgnoreCase(tinhTrang)) {
            this.thanhTien = this.soLuong * this.donGia;
        } else {
            this.thanhTien = this.soLuong * this.donGia * 0.5;
        }
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("-> Loai: Sach giao khoa | Tinh trang: " + tinhTrang);
    }
}

class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tenSach, double donGia, int soLuong,
                         String nhaXuatBan, double thue) {
        super(maSach, tenSach, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
        tinhThanhTien();
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
        tinhThanhTien();
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap tien thue: ");
        this.thue = Double.parseDouble(sc.nextLine());
        tinhThanhTien();
    }

    @Override
    public void tinhThanhTien() {
        this.thanhTien = this.soLuong * this.donGia + this.thue;
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf("-> Loai: Sach tham khao | Thue: %.2f%n", thue);
    }
}

public class bt10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== NHAP SACH GIAO KHOA ===");
        SachGiaoKhoa sgk = new SachGiaoKhoa();
        sgk.nhap(sc);

        System.out.println("\n=== NHAP SACH THAM KHAO ===");
        SachThamKhao stk = new SachThamKhao();
        stk.nhap(sc);

        System.out.println("\n=== THONG TIN SACH DA NHAP ===");
        sgk.xuat();
        stk.xuat();

        sc.close();
    }
}
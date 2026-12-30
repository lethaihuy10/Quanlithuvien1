import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ========= NGOẠI LỆ TÙY CHỈNH (CỘT 3) =========
class DuLieuKhongHopLe extends Exception {
    public DuLieuKhongHopLe(String message) {
        super(message);
    }
}

class KhongTimThaySach extends Exception {
    public KhongTimThaySach(String message) {
        super(message);
    }
}

// ======= INTERFACE TÍNH TIỀN ==========
interface ITinhTien {
    double tinhThanhTien();
}

// ======== LỚP TRỪU TƯỢNG SACH ========
abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private double donGia;
    private int soLuong;
    private int namXuatBan;
    private String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, double donGia, int soLuong,
                int namXuatBan, String nhaXuatBan) throws DuLieuKhongHopLe {
        setMaSach(maSach);
        setTenSach(tenSach);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNamXuatBan(namXuatBan);
        setNhaXuatBan(nhaXuatBan);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) throws DuLieuKhongHopLe {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new DuLieuKhongHopLe("Ma sach khong duoc de trong!");
        }
        this.maSach = maSach.trim();
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) throws DuLieuKhongHopLe {
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new DuLieuKhongHopLe("Ten sach khong duoc de trong!");
        }
        this.tenSach = tenSach.trim();
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) throws DuLieuKhongHopLe {
        if (donGia < 0) {
            throw new DuLieuKhongHopLe("Don gia phai lon hon hoac bang 0!");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) throws DuLieuKhongHopLe {
        if (soLuong <= 0) {
            throw new DuLieuKhongHopLe("So luong phai lon hon 0!");
        }
        this.soLuong = soLuong;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) throws DuLieuKhongHopLe {
        int namHienTai = LocalDate.now().getYear();
        if (namXuatBan < 1900 || namXuatBan > namHienTai) {
            throw new DuLieuKhongHopLe(
                    "Nam xuat ban khong hop le (1900 - " + namHienTai + ")!");
        }
        this.namXuatBan = namXuatBan;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) throws DuLieuKhongHopLe {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new DuLieuKhongHopLe("Nha xuat ban khong duoc de trong!");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    @Override
    public abstract double tinhThanhTien();

    public abstract String toFileString();

    @Override
    public String toString() {
        return String.format(
                "Ma: %-7s | Ten: %-22s | Gia: %9.2f | SL: %-3d | Nam: %-4d | NXB: %-12s | Thanh tien: %10.2f",
                maSach, tenSach, donGia, soLuong, namXuatBan, nhaXuatBan, tinhThanhTien());
    }
}

// ======== LỚP SÁCH GIÁO KHOA =====
class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoac "cu"

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong,
                        int namXuatBan, String nhaXuatBan, String tinhTrang)
            throws DuLieuKhongHopLe {
        super(maSach, tenSach, donGia, soLuong, namXuatBan, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) throws DuLieuKhongHopLe {
        if (tinhTrang == null) {
            throw new DuLieuKhongHopLe("Tinh trang sach khong duoc rong!");
        }
        String tt = tinhTrang.trim().toLowerCase();
        if (!tt.equals("moi") && !tt.equals("cu")) {
            throw new DuLieuKhongHopLe("Tinh trang sach giao khoa chi nhan 'moi' hoac 'cu'!");
        }
        this.tinhTrang = tt;
    }

    @Override
    public double tinhThanhTien() {
        if ("moi".equalsIgnoreCase(tinhTrang)) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toFileString() {
        return String.join("|",
                "SGK",
                getMaSach(),
                getTenSach(),
                String.valueOf(getDonGia()),
                String.valueOf(getSoLuong()),
                String.valueOf(getNamXuatBan()),
                getNhaXuatBan(),
                tinhTrang);
    }

    @Override
    public String toString() {
        return super.toString() + " | Loai: SGK (" + tinhTrang + ")";
    }
}

// ======== LỚP SÁCH THAM KHẢO =========
class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tenSach, double donGia, int soLuong,
                        int namXuatBan, String nhaXuatBan, double thue)
            throws DuLieuKhongHopLe {
        super(maSach, tenSach, donGia, soLuong, namXuatBan, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) throws DuLieuKhongHopLe {
        if (thue < 0) {
            throw new DuLieuKhongHopLe("Thue khong duoc am!");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toFileString() {
        return String.join("|",
                "STK",
                getMaSach(),
                getTenSach(),
                String.valueOf(getDonGia()),
                String.valueOf(getSoLuong()),
                String.valueOf(getNamXuatBan()),
                getNhaXuatBan(),
                String.valueOf(thue));
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Loai: STK (Thue: %.2f)", thue);
    }
}

// ====== LỚP QUẢN LÝ DANH SÁCH & FILE ==========
class DSSach {
    private final List<Sach> danhSach = new ArrayList<>();

    public List<Sach> getDanhSach() {
        return danhSach;
    }

    public boolean tonTaiMa(String maSach) {
        if (maSach == null) {
            return false;
        }
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
                return true;
            }
        }
        return false;
    }

    public void themSach(Sach sach) throws DuLieuKhongHopLe {
        if (sach == null) {
            throw new DuLieuKhongHopLe("Doi tuong sach khong hop le!");
        }
        if (tonTaiMa(sach.getMaSach())) {
            throw new DuLieuKhongHopLe("Ma sach '" + sach.getMaSach() + "' da ton tai!");
        }
        danhSach.add(sach);
    }

    public Sach timKiemTheoMa(String maSach) throws KhongTimThaySach {
        if (maSach != null) {
            for (Sach s : danhSach) {
                if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
                    return s;
                }
            }
        }
        throw new KhongTimThaySach("Khong tim thay sach co ma: " + maSach);
    }

    public List<Sach> timKiemTheoTen(String tuKhoa) {
        List<Sach> ketQua = new ArrayList<>();
        if (tuKhoa == null || tuKhoa.trim().isEmpty()) {
            return ketQua;
        }
        String key = tuKhoa.trim().toLowerCase();
        for (Sach s : danhSach) {
            if (s.getTenSach().toLowerCase().contains(key)) {
                ketQua.add(s);
            }
        }
        return ketQua;
    }

    public void xoaTheoMa(String maSach) throws KhongTimThaySach {
        Sach canXoa = timKiemTheoMa(maSach);
        danhSach.remove(canXoa);
    }

    public void capNhatSach(String maSach, String tenMoi, double donGiaMoi, int soLuongMoi,
                           int namXBMoi, String nxbMoi, String thuocTinhRieng)
            throws KhongTimThaySach, DuLieuKhongHopLe {
        Sach s = timKiemTheoMa(maSach);
        s.setTenSach(tenMoi);
        s.setDonGia(donGiaMoi);
        s.setSoLuong(soLuongMoi);
        s.setNamXuatBan(namXBMoi);
        s.setNhaXuatBan(nxbMoi);

        if (s instanceof SachGiaoKhoa) {
            ((SachGiaoKhoa) s).setTinhTrang(thuocTinhRieng);
        } else if (s instanceof SachThamKhao) {
            try {
                double thueMoi = Double.parseDouble(thuocTinhRieng.trim());
                ((SachThamKhao) s).setThue(thueMoi);
            } catch (NumberFormatException e) {
                throw new DuLieuKhongHopLe("Tien thue phai la mot so hop le!");
            }
        }
    }

    public void hienThiTatCa() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach sach dang rong.");
            return;
        }
        System.out.println("\n--- DANH SACH SACH ---");
        for (Sach s : danhSach) {
            System.out.println(s);
        }
    }

    public void xuatSachGiaoKhoaTheoNXB(String nxb) {
        if (nxb == null || nxb.trim().isEmpty()) {
            System.out.println("Ten nha xuat ban khong duoc de trong.");
            return;
        }
        String target = nxb.trim().toLowerCase();
        boolean timThay = false;
        System.out.println("\n--- SACH GIAO KHOA CUA NXB: " + nxb.trim() + " ---");
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().toLowerCase().equals(target)) {
                System.out.println(s);
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong co sach giao khoa nao thuoc NXB '" + nxb.trim() + "'.");
        }
    }

    public double tinhTrungBinhDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : danhSach) {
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

    public double tinhTongTienSGK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTienSTK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTienTatCa() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public void thongKe() {
        System.out.println("\n--- THONG KE DU LIEU SACH ---");
        System.out.printf("Tong tien Sach Giao Khoa : %.2f%n", tinhTongTienSGK());
        System.out.printf("Tong tien Sach Tham Khao : %.2f%n", tinhTongTienSTK());
        System.out.printf("Tong tien tat ca sach    : %.2f%n", tinhTongTienTatCa());
        System.out.printf("Trung binh don gia STK   : %.2f%n", tinhTrungBinhDonGiaSTK());
    }

    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : danhSach) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    public void docFile(String tenFile) throws IOException {
        File file = new File(tenFile);
        if (!file.exists()) {
            System.out.println("File '" + tenFile + "' chua ton tai.");
            return;
        }

        List<Sach> danhSachDocDuoc = new ArrayList<>();
        int soDongLoi = 0;
        int soDong = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                soDong++;
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }
                String[] parts = trimmed.split("\\|");
                if (parts.length != 8) {
                    soDongLoi++;
                    System.out.println("Dong " + soDong + " sai dinh dang cot, bo qua: " + trimmed);
                    continue;
                }

                try {
                    String loai = parts[0].trim();
                    String ma = parts[1].trim();
                    String ten = parts[2].trim();
                    double gia = Double.parseDouble(parts[3].trim());
                    int sl = Integer.parseInt(parts[4].trim());
                    int nam = Integer.parseInt(parts[5].trim());
                    String nxb = parts[6].trim();
                    String dacThu = parts[7].trim();

                    boolean trungTrongFile = false;
                    for (Sach daCo : danhSachDocDuoc) {
                        if (daCo.getMaSach().equalsIgnoreCase(ma)) {
                            trungTrongFile = true;
                            break;
                        }
                    }
                    if (trungTrongFile) {
                        soDongLoi++;
                        System.out.println("Dong " + soDong + " trung ma sach '" + ma + "', bo qua.");
                        continue;
                    }

                    if ("SGK".equalsIgnoreCase(loai)) {
                        danhSachDocDuoc.add(new SachGiaoKhoa(ma, ten, gia, sl, nam, nxb, dacThu));
                    } else if ("STK".equalsIgnoreCase(loai)) {
                        double thue = Double.parseDouble(dacThu);
                        danhSachDocDuoc.add(new SachThamKhao(ma, ten, gia, sl, nam, nxb, thue));
                    } else {
                        soDongLoi++;
                        System.out.println("Dong " + soDong + " khong ro loai sach '" + loai + "', bo qua.");
                    }
                } catch (NumberFormatException | DuLieuKhongHopLe e) {
                    soDongLoi++;
                    System.out.println("Dong " + soDong + " du lieu khong hop le (" + e.getMessage() + "), bo qua.");
                }
            }
        }

        danhSach.clear();
        danhSach.addAll(danhSachDocDuoc);
        System.out.printf("Doc file hoan tat: %d sach hop le, %d dong loi/bo qua.%n",
                danhSach.size(), soDongLoi);
    }
}

public class QuanLySachOOP {
    private static final String FILE_NAME = "SACH.TXT";

    private static int nhapInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen hop le!");
            }
        }
    }

    private static double nhapDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so thuc hop le!");
            }
        }
    }

    private static String nhapChuoiKhongRong(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) {
                return s;
            }
            System.out.println("Khong duoc de trong, vui long nhap lai!");
        }
    }

    private static double nhapDonGiaHopLe(Scanner sc, String prompt) {
        while (true) {
            double gia = nhapDouble(sc, prompt);
            if (gia >= 0) {
                return gia;
            }
            System.out.println("Don gia phai >= 0, vui long nhap lai!");
        }
    }

    private static int nhapSoLuongHopLe(Scanner sc, String prompt) {
        while (true) {
            int sl = nhapInt(sc, prompt);
            if (sl > 0) {
                return sl;
            }
            System.out.println("So luong phai > 0, vui long nhap lai!");
        }
    }

    private static int nhapNamXuatBanHopLe(Scanner sc, String prompt) {
        int namHienTai = LocalDate.now().getYear();
        while (true) {
            int nam = nhapInt(sc, prompt);
            if (nam >= 1900 && nam <= namHienTai) {
                return nam;
            }
            System.out.println("Nam xuat ban phai trong khoang 1900 - " + namHienTai + "!");
        }
    }

    private static String nhapTinhTrangHopLe(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String tt = sc.nextLine().trim().toLowerCase();
            if (tt.equals("moi") || tt.equals("cu")) {
                return tt;
            }
            System.out.println("Chi nhap 'moi' hoac 'cu'!");
        }
    }

    private static double nhapThueHopLe(Scanner sc, String prompt) {
        while (true) {
            double thue = nhapDouble(sc, prompt);
            if (thue >= 0) {
                return thue;
            }
            System.out.println("Thue phai >= 0, vui long nhap lai!");
        }
    }

    private static void themSachMoi(Scanner sc, DSSach ds) {
        System.out.println("Chon loai sach: 1. Sach Giao Khoa | 2. Sach Tham Khao");
        int loai = nhapInt(sc, "Nhap lua chon: ");
        if (loai != 1 && loai != 2) {
            System.out.println("Loai sach khong hop le.");
            return;
        }

        try {
            String ma = nhapChuoiKhongRong(sc, "Nhap ma sach: ");
            if (ds.tonTaiMa(ma)) {
                throw new DuLieuKhongHopLe("Ma sach '" + ma + "' da ton tai!");
            }

            String ten = nhapChuoiKhongRong(sc, "Nhap ten sach: ");
            double gia = nhapDonGiaHopLe(sc, "Nhap don gia: ");
            int sl = nhapSoLuongHopLe(sc, "Nhap so luong: ");
            int nam = nhapNamXuatBanHopLe(sc, "Nhap nam xuat ban: ");
            String nxb = nhapChuoiKhongRong(sc, "Nhap nha xuat ban: ");

            if (loai == 1) {
                String tt = nhapTinhTrangHopLe(sc, "Nhap tinh trang (moi/cu): ");
                Sach sgk = new SachGiaoKhoa(ma, ten, gia, sl, nam, nxb, tt);
                ds.themSach(sgk);
            } else {
                double thue = nhapThueHopLe(sc, "Nhap tien thue: ");
                Sach stk = new SachThamKhao(ma, ten, gia, sl, nam, nxb, thue);
                ds.themSach(stk);
            }
            System.out.println("Them sach thanh cong!");
        } catch (DuLieuKhongHopLe e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    private static void suaSach(Scanner sc, DSSach ds) {
        String ma = nhapChuoiKhongRong(sc, "Nhap ma sach can sua: ");
        try {
            Sach s = ds.timKiemTheoMa(ma);
            String tenMoi = nhapChuoiKhongRong(sc, "Nhap ten sach moi: ");
            double giaMoi = nhapDonGiaHopLe(sc, "Nhap don gia moi: ");
            int slMoi = nhapSoLuongHopLe(sc, "Nhap so luong moi: ");
            int namMoi = nhapNamXuatBanHopLe(sc, "Nhap nam xuat ban moi: ");
            String nxbMoi = nhapChuoiKhongRong(sc, "Nhap nha xuat ban moi: ");

            String rieng;
            if (s instanceof SachGiaoKhoa) {
                rieng = nhapTinhTrangHopLe(sc, "Nhap tinh trang moi (moi/cu): ");
            } else {
                double thueMoi = nhapThueHopLe(sc, "Nhap tien thue moi: ");
                rieng = String.valueOf(thueMoi);
            }

            ds.capNhatSach(ma, tenMoi, giaMoi, slMoi, namMoi, nxbMoi, rieng);
            System.out.println("Cap nhat thanh cong!");
        } catch (KhongTimThaySach | DuLieuKhongHopLe e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();

        try {
            ds.themSach(new SachGiaoKhoa("SGK01", "Toan 12", 25000, 10, 2024, "Giao Duc", "moi"));
            ds.themSach(new SachGiaoKhoa("SGK02", "Vat Ly 12", 22000, 5, 2021, "Giao Duc", "cu"));
            ds.themSach(new SachThamKhao("STK01", "Lap trinh OOP Java", 120000, 4, 2025, "KHKT", 15000));
            ds.themSach(new SachThamKhao("STK02", "Cau truc du lieu", 150000, 3, 2023, "DHQG", 20000));
        } catch (DuLieuKhongHopLe e) {
            System.out.println("Loi du lieu mau: " + e.getMessage());
        }

        int chon;
        do {
            System.out.println("\n================ QUAN LY SACH THU VIEN ================");
            System.out.println("1. Them sach (SGK / STK)");
            System.out.println("2. Hien thi tat ca sach");
            System.out.println("3. Sua thong tin sach theo ma");
            System.out.println("4. Xoa sach theo ma");
            System.out.println("5. Tim kiem sach theo ma hoac ten");
            System.out.println("6. Thong ke tong tien & trung binh don gia STK");
            System.out.println("7. Xuat sach giao khoa theo nha xuat ban");
            System.out.println("8. Ghi danh sach ra file " + FILE_NAME);
            System.out.println("9. Doc danh sach tu file " + FILE_NAME);
            System.out.println("0. Thoat chuong trinh");
            System.out.println("=======================================================");
            chon = nhapInt(sc, "Chon chuc nang: ");

            switch (chon) {
                case 1:
                    themSachMoi(sc, ds);
                    break;
                case 2:
                    ds.hienThiTatCa();
                    break;
                case 3:
                    suaSach(sc, ds);
                    break;
                case 4:
                    String maXoa = nhapChuoiKhongRong(sc, "Nhap ma sach can xoa: ");
                    try {
                        ds.xoaTheoMa(maXoa);
                        System.out.println("Xoa sach thanh cong!");
                    } catch (KhongTimThaySach e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                    break;
                case 5:
                    System.out.println("1. Tim theo ma | 2. Tim theo ten");
                    int kieuTim = nhapInt(sc, "Chon: ");
                    if (kieuTim == 1) {
                        String maTim = nhapChuoiKhongRong(sc, "Nhap ma sach: ");
                        try {
                            System.out.println(ds.timKiemTheoMa(maTim));
                        } catch (KhongTimThaySach e) {
                            System.out.println("Loi: " + e.getMessage());
                        }
                    } else if (kieuTim == 2) {
                        String tenTim = nhapChuoiKhongRong(sc, "Nhap tu khoa ten sach: ");
                        List<Sach> kq = ds.timKiemTheoTen(tenTim);
                        if (kq.isEmpty()) {
                            System.out.println("Khong tim thay sach phu hop.");
                        } else {
                            for (Sach s : kq) {
                                System.out.println(s);
                            }
                        }
                    } else {
                        System.out.println("Lua chon tim kiem khong hop le.");
                    }
                    break;
                case 6:
                    ds.thongKe();
                    break;
                case 7:
                    String nxb = nhapChuoiKhongRong(sc, "Nhap ten nha xuat ban: ");
                    ds.xuatSachGiaoKhoaTheoNXB(nxb);
                    break;
                case 8:
                    try {
                        ds.ghiFile(FILE_NAME);
                        System.out.println("Da ghi du lieu ra file '" + FILE_NAME + "' thanh cong!");
                    } catch (IOException e) {
                        System.out.println("Loi khi ghi file: " + e.getMessage());
                    }
                    break;
                case 9:
                    try {
                        ds.docFile(FILE_NAME);
                    } catch (IOException e) {
                        System.out.println("Loi khi doc file: " + e.getMessage());
                    }
                    break;
                case 0:
                    System.out.println("Da thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Chuc nang khong ton tai, vui long chon lai!");
            }
        } while (chon != 0);

        sc.close();
    }
}

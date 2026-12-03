import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        // In tiếng Việt có dấu bằng UTF-8, không phụ thuộc bảng mã mặc định của console
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));

        GheVanPhong vp01 = new GheVanPhong("VP01", "Ghế xoay lưới Ergo", "Lưới, nhựa", 1_200_000, 15, "Chân sao 5 cánh", true);
        GheVanPhong vp02 = new GheVanPhong("VP02", "Ghế nhân viên cơ bản", "Vải bố", 650_000, 30, "Chân cố định", false);
        GheSofa sf01 = new GheSofa("SF01", "Sofa băng 3 chỗ", "Da PU", 4_500_000, 5, 3, 2.1);
        GheSofa sf02 = new GheSofa("SF02", "Sofa đơn thư giãn", "Vải nỉ", 2_800_000, 8, 1, 0.9);

        // Một danh sách kiểu Ghe chứa cả hai loại lớp con (đa hình)
        List<Ghe> danhSach = new ArrayList<>();
        danhSach.add(vp01);
        danhSach.add(vp02);
        danhSach.add(sf01);
        danhSach.add(sf02);

        System.out.println("===== DANH SÁCH GHẾ =====");
        double tongGiaTriTon = 0;
        for (Ghe ghe : danhSach) {
            ghe.hienThiThongTin();   // mỗi lớp con tự in theo cách của nó
            System.out.println();
            tongGiaTriTon += ghe.tinhGiaBan() * ghe.getSoLuongTon();
        }
        System.out.printf(Locale.US, "Tổng giá trị tồn kho (theo giá bán): %,.0f VND%n%n", tongGiaTriTon);

        System.out.println("===== THAY ĐỔI THUỘC TÍNH =====");
        System.out.printf(Locale.US, "VP02 chưa có tay vịn, giá bán: %,.0f VND%n", vp02.tinhGiaBan());
        vp02.setCoTayVin(true);
        System.out.printf(Locale.US, "VP02 sau khi thêm tay vịn   : %,.0f VND%n%n", vp02.tinhGiaBan());

        System.out.println("===== DỮ LIỆU KHÔNG HỢP LỆ =====");
        try {
            new GheSofa("SF03", "Sofa lỗi", "Da", 1_000_000, 1, 0, 1.5);
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi dữ liệu: " + e.getMessage());
        }
    }
}

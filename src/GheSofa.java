import java.util.Locale;

public class GheSofa extends Ghe {
    private static final double TI_LE_THEM_MOI_CHO = 0.15;

    private int soChoNgoi = 1;
    private double chieuDai;

    public GheSofa() {
        super();
    }

    public GheSofa(String maGhe, String tenGhe, String chatLieu, double donGiaGoc,
                   int soLuongTon, int soChoNgoi, double chieuDai) {
        super(maGhe, tenGhe, chatLieu, donGiaGoc, soLuongTon);
        setSoChoNgoi(soChoNgoi);
        setChieuDai(chieuDai);
    }

    public int getSoChoNgoi() {
        return soChoNgoi;
    }

    public void setSoChoNgoi(int soChoNgoi) {
        if (soChoNgoi < 1) {
            throw new IllegalArgumentException("Số chỗ ngồi phải từ 1 trở lên");
        }
        this.soChoNgoi = soChoNgoi;
    }
    public double getChieuDai() {
        return chieuDai;
    }

    public void setChieuDai(double chieuDai) {
        if (Double.isNaN(chieuDai) || chieuDai <= 0) {
            throw new IllegalArgumentException("Chiều dài phải lớn hơn 0");
        }
        this.chieuDai = chieuDai;
    }

    @Override
    public double tinhGiaBan() {
        return getDonGiaGoc() * (1 + TI_LE_THEM_MOI_CHO * (soChoNgoi - 1));
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("=== GHẾ SOFA ===");
        super.hienThiThongTin();
        System.out.println("Số chỗ ngồi   : " + soChoNgoi);
        System.out.printf(Locale.US, "Chiều dài     : %.1f m%n", chieuDai);
        System.out.printf(Locale.US, "Giá bán       : %,.0f VND%n", tinhGiaBan());
    }
}

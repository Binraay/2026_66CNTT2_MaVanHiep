import java.util.Locale;

public class GheVanPhong extends Ghe {
    private static final double TI_LE_TAY_VIN = 0.10;

    private String loaiChanGhe = "";
    private boolean coTayVin;

    public GheVanPhong() {
        super();
    }

    public GheVanPhong(String maGhe, String tenGhe, String chatLieu, double donGiaGoc,
                       int soLuongTon, String loaiChanGhe, boolean coTayVin) {
        super(maGhe, tenGhe, chatLieu, donGiaGoc, soLuongTon);
        setLoaiChanGhe(loaiChanGhe);
        setCoTayVin(coTayVin);
    }

    public String getLoaiChanGhe() {
        return loaiChanGhe;
    }

    public void setLoaiChanGhe(String loaiChanGhe) {
        if (loaiChanGhe == null || loaiChanGhe.isBlank()) {
            throw new IllegalArgumentException("Loại chân ghế không được để trống");
        }
        this.loaiChanGhe = loaiChanGhe.trim();
    }

    public boolean isCoTayVin() {
        return coTayVin;
    }

    public void setCoTayVin(boolean coTayVin) {
        this.coTayVin = coTayVin;
    }

    @Override
    public double tinhGiaBan() {
        double heSo = coTayVin ? 1 + TI_LE_TAY_VIN : 1;
        return getDonGiaGoc() * heSo;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("=== GHẾ VĂN PHÒNG ===");
        super.hienThiThongTin();
        System.out.println("Loại chân ghế : " + loaiChanGhe);
        System.out.println("Có tay vịn    : " + (coTayVin ? "Có" : "Không"));
        System.out.printf(Locale.US, "Giá bán       : %,.0f VND%n", tinhGiaBan());
    }
}

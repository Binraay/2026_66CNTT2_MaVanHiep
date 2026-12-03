import java.util.Locale;

public abstract class Ghe {
    private String maGhe = "";
    private String tenGhe = "";
    private String chatLieu = "";
    private double donGiaGoc;
    private int soLuongTon;

    public Ghe() {
    }

    public Ghe(String maGhe, String tenGhe, String chatLieu, double donGiaGoc, int soLuongTon) {
        // Gọi setter để dữ liệu luôn được kiểm tra hợp lệ
        setMaGhe(maGhe);
        setTenGhe(tenGhe);
        setChatLieu(chatLieu);
        setDonGiaGoc(donGiaGoc);
        setSoLuongTon(soLuongTon);
    }

    public String getMaGhe() {
        return maGhe;
    }

    public void setMaGhe(String maGhe) {
        this.maGhe = chuoiKhongRong(maGhe, "Mã ghế");
    }

    public String getTenGhe() {
        return tenGhe;
    }

    public void setTenGhe(String tenGhe) {
        this.tenGhe = chuoiKhongRong(tenGhe, "Tên ghế");
    }

    public String getChatLieu() {
        return chatLieu;
    }

    public void setChatLieu(String chatLieu) {
        this.chatLieu = chuoiKhongRong(chatLieu, "Chất liệu");
    }

    public double getDonGiaGoc() {
        return donGiaGoc;
    }

    public void setDonGiaGoc(double donGiaGoc) {
        if (Double.isNaN(donGiaGoc) || donGiaGoc <= 0) {
            throw new IllegalArgumentException("Đơn giá gốc phải lớn hơn 0");
        }
        this.donGiaGoc = donGiaGoc;
    }

    public int getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(int soLuongTon) {
        if (soLuongTon < 0) {
            throw new IllegalArgumentException("Số lượng tồn không được âm");
        }
        this.soLuongTon = soLuongTon;
    }

    public abstract double tinhGiaBan();

    public void hienThiThongTin() {
        System.out.println("Mã ghế        : " + maGhe);
        System.out.println("Tên ghế       : " + tenGhe);
        System.out.println("Chất liệu     : " + chatLieu);
        System.out.printf(Locale.US, "Đơn giá gốc   : %,.0f VND%n", donGiaGoc);
        System.out.println("Số lượng tồn  : " + soLuongTon);
    }

    private static String chuoiKhongRong(String giaTri, String tenTruong) {
        if (giaTri == null || giaTri.isBlank()) {
            throw new IllegalArgumentException(tenTruong + " không được để trống");
        }
        return giaTri.trim();
    }
}

package model;

public class ThietBi {
    private String maTaiSan;
    private String tenThietBi;
    private String loaiTaiSan;
    private String boPhanSuDung;
    private String thoiGianMua;
    private double giaTri;

    public ThietBi() {}

    public ThietBi(String maTaiSan, String tenThietBi, String loaiTaiSan,
                   String boPhanSuDung, String thoiGianMua, double giaTri) {
        this.maTaiSan = maTaiSan;
        this.tenThietBi = tenThietBi;
        this.loaiTaiSan = loaiTaiSan;
        this.boPhanSuDung = boPhanSuDung;
        this.thoiGianMua = thoiGianMua;
        this.giaTri = giaTri;
    }

    public String getMaTaiSan() { return maTaiSan; }
    public void setMaTaiSan(String maTaiSan) { this.maTaiSan = maTaiSan; }

    public String getTenThietBi() { return tenThietBi; }
    public void setTenThietBi(String tenThietBi) { this.tenThietBi = tenThietBi; }

    public String getLoaiTaiSan() { return loaiTaiSan; }
    public void setLoaiTaiSan(String loaiTaiSan) { this.loaiTaiSan = loaiTaiSan; }

    public String getBoPhanSuDung() { return boPhanSuDung; }
    public void setBoPhanSuDung(String boPhanSuDung) { this.boPhanSuDung = boPhanSuDung; }

    public String getThoiGianMua() { return thoiGianMua; }
    public void setThoiGianMua(String thoiGianMua) { this.thoiGianMua = thoiGianMua; }

    public double getGiaTri() { return giaTri; }
    public void setGiaTri(double giaTri) { this.giaTri = giaTri; }
}

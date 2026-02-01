package Bai3;
class Product {
    private String maSP;
    private String tenSP;
    private double giaBan;
    public Product(String maSP, String tenSP, double giaBan) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        setGiaBan(giaBan);
    }

    public String getMaSP() { return maSP; }
    public void setMaSP(String maSP) { this.maSP = maSP; }
    public String getTenSP() { return tenSP; }
    public void setTenSP(String tenSP) { this.tenSP = tenSP; }
    public double getGiaBan() { return giaBan; }
    public void setGiaBan(double giaBan) {
        if (giaBan > 0) {
            this.giaBan = giaBan;
        } else {
            System.out.println("Lỗi: Giá bán (" + giaBan + ") phải lớn hơn 0");
        }
    }

    public void hienThiSP() {
        System.out.println("Sản phẩm: " + tenSP + " | Mã: " + maSP + " | Giá: " + giaBan);
    }
}
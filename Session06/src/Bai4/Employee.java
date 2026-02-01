package Bai4;
class Employee {
    private String maNV;
    private String hoTen;
    private double luong;

    public Employee() {
        this.maNV = "Chưa xác định";
        this.hoTen = "Chưa xác định";
        this.luong = 0.0;
    }

    public Employee(String maNV, String hoTen) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.luong = 0.0;
    }

    public Employee(String maNV, String hoTen, double luong) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.luong = luong;
    }

    public void showw() {
        System.out.println("NV: [" + maNV + "] - Tên: " + hoTen + " - Lương: " + luong);
    }
}

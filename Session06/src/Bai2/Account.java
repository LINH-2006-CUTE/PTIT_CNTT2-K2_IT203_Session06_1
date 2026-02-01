package Bai2;
class Account {
    private String username;
    private String password;
    private String email;

    public Account(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public void changePassword(String oldPassword, String newPassword) {
        if (this.password.equals(oldPassword)) {
            this.password = newPassword;
            System.out.println(" Thông báo: Đổi mật khẩu thành công cho user: " + username);
        } else {
            System.out.println("Lỗi: Mật khẩu cũ không chính xác. Không thể đổi!");
        }
    }

    public void displayInfo() {
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
        System.out.println("Password:");
    }
}
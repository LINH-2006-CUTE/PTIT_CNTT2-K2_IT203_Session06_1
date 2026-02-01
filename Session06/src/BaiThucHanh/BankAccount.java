package BaiThucHanh;

public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor khong tham so
    public BankAccount() {
        this.accountNumber = "";
        this.accountHolder = "";
        this.balance = 0;
    };

    // Constructor co tham so
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    ;
// getter , setter
    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

// ktra tinhs hop le cua luong
    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Tai khoan khong duoc am!!!");
        } else {
            this.balance = balance;
        }
    }

    double total = 0;
    //    Nạp tiền vào tài khoản
    public void setDepositTotal(double total) {
        if (balance >= 0) {
            balance += total;
            System.out.printf("da nap" + total + " vao tai khoan " + accountNumber
                    + "cua " + accountHolder);
        } else {
            System.out.println("So tien nap vao khong duoc am");
        }
    }

    //    Rút tiền từ tài khoản
    public void withdrawTotal(double total) {
        if (balance >= 0) {
            balance -= total;
            System.out.printf("da rut" + total + " vao tai khoan " + accountNumber
                    + "cua " + accountHolder);
        } else {
            System.out.println("So tien nap vao khong duoc am");
        }
    }

//    Hiển thị thông tin tài khoản

    public void showTotal() {
            System.out.println("------------------------------------");
            System.out.println("Số TK: " + accountNumber);
            System.out.println("Chủ TK: " + accountHolder);
            System.out.println("Số dư: " + balance + " VND");
            System.out.println("------------------------------------");
        }
    }

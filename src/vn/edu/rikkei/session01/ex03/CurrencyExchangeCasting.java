package vn.edu.rikkei.session01.ex03;

import java.util.Scanner;

public class CurrencyExchangeCasting {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("--- MODULE QUY ĐỔI NGOẠI TỆ & KIỂM TOÁN HỐI ĐOÁI ---");

        // Nhập dữ liệu
        // Tỉ giá usd
        System.out.print("Nhập tỷ giá USD -> VNĐ : ");
        double usdRate = sc.nextDouble();
        sc.nextLine();

        // Tỉ giá eur
        System.out.print("Nhập tỷ giá EUR -> VNĐ : ");
        double eurRate = sc.nextDouble();
        sc.nextLine();

        // Số lượng usd
        System.out.print("Nhập số lượng USD     : ");
        double usdAmount = sc.nextDouble();
        sc.nextLine();

        // Số lượng eur
        System.out.print("Nhập số lượng EUR     : ");
        double eurAmount = sc.nextDouble();
        sc.nextLine();

        // Tổng tiền usd
        double usdToVndDouble = usdAmount * usdRate;

        // Tổng tiền eur
        double eurToVndDouble = eurAmount * eurRate;

        // Tổng tiền vnd
        double totalVndDouble = usdToVndDouble + eurToVndDouble;

        /**
         * Khi ép kiểu từ double sang long thì java thu hẹp lại kiểu dữ liệu
         * nên phần thập phân bị loại bỏ
         *
         * biến nguyên thủy lưu ở Stack
         * String lưu ở Heap
         * */
        // Tính tổng tiền được đưa vào kế toán
        long officialVndAmount = (long) totalVndDouble;

        // Tính số tiền không được tính vào kế toán
        double truncationLoss = totalVndDouble - (double) officialVndAmount;

        double auditReportValue = officialVndAmount;

        // Số tờ 500000
        long numberOfBanknotes = officialVndAmount / 500000;

        // Số tiền lẻ
        long smallChange = officialVndAmount % 500000;

        // Xuất dữ liệu
        System.out.printf("""
                +-------------------------------------------------------------------+
                |               BÁO CÁO CHUYỂN ĐỔI NGOẠI TỆ HỐI ĐOÁI                |
                +-------------------------------------------------------------------+
                | 1. Giá trị USD chuyển đổi (double)  : %,23.2f VNĐ |
                | 2. Giá trị EUR chuyển đổi (double)  : %,23.2f VNĐ |
                | 3. Tổng giá trị chính xác (double)  : %,23.2f VNĐ |
                +-------------------------------------------------------------------+
                | QUY TRÌNH ÉP KIỂU DỮ LIỆU (TYPE CASTING ANALYSIS)                 |
                | - Chốt sổ kế toán (Narrowing -> long) : %,17d     VNĐ |
                | - Phần dư thập phân bị cắt (Loss)     : %,20.2f  VNĐ |
                | - Giá trị kiểm toán (Widening -> dbl) : %,20.2f  VNĐ |
                +-------------------------------------------------------------------+
                | PHÂN TÍCH CHI TRẢ TIỀN MẶT (MỆNH GIÁ 500,000 VNĐ)                 |
                | - Số tờ tiền 500,000 VNĐ tối đa       : %,20d tờ   |
                | - Số tiền lẻ còn lại (Toán tử %%)      : %,20d VNĐ  |
                +-------------------------------------------------------------------+
                %n""",
                usdToVndDouble,
                eurToVndDouble,
                totalVndDouble,
                officialVndAmount,
                truncationLoss,
                auditReportValue,
                numberOfBanknotes,
                smallChange);

        sc.close();
    }
}

package bt1;

import java.util.Scanner;

public class helloworldbt1 {

	public helloworldbt1() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		 // Khai báo các biến để lưu 5 số và tổng của chúng
        int so1, so2, so3, so4, so5;
        
        // Khai báo đối tượng Scanner để nhận dữ liệu từ bàn phím
        Scanner scanner = new Scanner(System.in);

        // INPUT
        System.out.println(" TÍNH GIÁ TRỊ TRUNG BÌNH CỦA 5 SỐ ");

        System.out.print("Vui lòng nhập số thứ 1: ");
        so1 = scanner.nextInt();

        System.out.print("Vui lòng nhập số thứ 2: ");
        so2 = scanner.nextInt();

        System.out.print("Vui lòng nhập số thứ 3: ");
        so3 = scanner.nextInt();

        System.out.print("Vui lòng nhập số thứ 4: ");
        so4 = scanner.nextInt();

        System.out.print("Vui lòng nhập số thứ 5: ");
        so5 = scanner.nextInt();
        
       

        // PROCESS
        // Tính tổng 5 số
        int tong = so1 + so2 + so3 + so4 + so5;

        // Tính trung bình và ép kiểu về double để có kết quả chính xác
        double trungBinh = (double) tong / 5;
        
        // OUTPUT
        // Hiển thị kết quả ra màn hình với số nguyên
        System.out.println("Trung bình của năm số nhập là : " + (int) trungBinh);

	}

}

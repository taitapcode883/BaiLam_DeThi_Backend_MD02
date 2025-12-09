import exception.NotFoundBankAccountException;
import model.TaiKhoanNganHang;
import model.TaiKhoanThanhToan;
import model.TaiKhoanTietKiem;
import service.BankAccountService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static BankAccountService service = new BankAccountService();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n-- CHƯƠNG TRÌNH QUẢN LÝ TÀI KHOẢN NGÂN HÀNG --");
            System.out.println("1. Thêm mới");
            System.out.println("2. Xóa");
            System.out.println("3. Xem danh sách");
            System.out.println("4. Tìm kiếm");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");

            String chon = scanner.nextLine();

            // Dùng switch-case cổ điển
            switch (chon) {
                case "1":
                    themMoi();
                    break;
                case "2":
                    xoa();
                    break;
                case "3":
                    hienThi();
                    break;
                case "4":
                    timKiem();
                    break;
                case "5":
                    System.out.println("Thoát chương trình.");
                    System.exit(0);
                default:
                    System.out.println("Chọn sai, vui lòng chọn lại!");
            }
        }
    }

    public static void themMoi() {
        System.out.println("1. Tài khoản Tiết Kiệm");
        System.out.println("2. Tài khoản Thanh Toán");
        System.out.print("Chọn loại tài khoản: ");
        String loai = scanner.nextLine();

        if (!loai.equals("1") && !loai.equals("2")) {
            System.out.println("Lựa chọn không đúng.");
            return;
        }

        try {
            int id = service.getNewId();
            System.out.print("Nhập mã tài khoản: ");
            String ma = scanner.nextLine();

            System.out.print("Nhập tên chủ tài khoản: ");
            String ten = scanner.nextLine();

            System.out.print("Ngày tạo (dd/MM/yyyy): ");
            LocalDate ngayTao = LocalDate.parse(scanner.nextLine(), TaiKhoanNganHang.DATE_FORMAT);

            if (loai.equals("1")) {
                double tienGui = nhapSoDuong("Nhập số tiền gửi: ");

                System.out.print("Ngày gửi (dd/MM/yyyy): ");
                LocalDate ngayGui = LocalDate.parse(scanner.nextLine(), TaiKhoanNganHang.DATE_FORMAT);

                double laiSuat = nhapSoDuong("Nhập lãi suất: ");
                int kyHan = (int) nhapSoDuong("Nhập kỳ hạn (tháng): ");

                TaiKhoanTietKiem tk = new TaiKhoanTietKiem(id, ma, ten, ngayTao, tienGui, ngayGui, laiSuat, kyHan);
                service.add(tk);

            } else {
                System.out.print("Nhập số thẻ: ");
                String soThe = scanner.nextLine();

                double soTien = nhapSoDuong("Nhập số tiền trong TK: ");

                TaiKhoanThanhToan tk = new TaiKhoanThanhToan(id, ma, ten, ngayTao, soThe, soTien);
                service.add(tk);
            }

            System.out.println("Thêm mới thành công!");

        } catch (Exception e) {
            System.out.println("Lỗi nhập dữ liệu (Sai định dạng ngày hoặc số). Vui lòng nhập lại.");
        }
    }

    public static void xoa() {
        System.out.print("Nhập mã tài khoản cần xóa: ");
        String ma = scanner.nextLine();

        try {
            if (service.checkExist(ma)) {
                System.out.print("Bạn có chắc chắn xóa? (Yes/No): ");
                String xacNhan = scanner.nextLine();

                if (xacNhan.equalsIgnoreCase("Yes")) {
                    service.delete(ma);
                    System.out.println("Đã xóa thành công.");
                    hienThi();
                } else {
                    System.out.println("Đã hủy xóa.");
                }
            } else {
                throw new NotFoundBankAccountException("Tài khoản không tồn tại.");
            }
        } catch (NotFoundBankAccountException e) {
            System.err.println(e.getMessage());
        }
    }

    public static void hienThi() {
        List<TaiKhoanNganHang> list = service.getAll();
        if (list.isEmpty()) {
            System.out.println("Danh sách trống.");
        } else {
            for (TaiKhoanNganHang tk : list) {
                System.out.println(tk);
                System.out.println("--------------------");
            }
        }
    }

    public static void timKiem() {
        System.out.print("Nhập mã hoặc tên cần tìm: ");
        String keyword = scanner.nextLine();
        List<TaiKhoanNganHang> list = service.search(keyword);

        if (list.isEmpty()) {
            System.out.println("Không tìm thấy kết quả nào.");
        } else {
            for (TaiKhoanNganHang tk : list) {
                System.out.println(tk);
                System.out.println("--------------------");
            }
        }
    }

    public static double nhapSoDuong(String message) {
        double number = 0;
        while (true) {
            try {
                System.out.print(message);
                number = Double.parseDouble(scanner.nextLine());
                if (number > 0) {
                    break;
                }
                System.out.println("Vui lòng nhập số dương!");
            } catch (NumberFormatException e) {
                System.out.println("Định dạng số không hợp lệ.");
            }
        }
        return number;
    }
}
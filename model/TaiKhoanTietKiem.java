package model;

import java.time.LocalDate;

public class TaiKhoanTietKiem extends TaiKhoanNganHang {

    private double soTienGui;
    private LocalDate ngayGui;
    private double laiSuat;
    private int kyHan;

    public TaiKhoanTietKiem(int id, String ma, String tenChuTaiKhoan, LocalDate ngayTao,
                            double soTienGui, LocalDate ngayGui, double laiSuat, int kyHan) {
        super(id, ma, tenChuTaiKhoan, ngayTao);
        this.soTienGui = soTienGui;
        this.ngayGui = ngayGui;
        this.laiSuat = laiSuat;
        this.kyHan = kyHan;
    }

    @Override
    public String toCsvLine() {
        return String.join(",",
                String.valueOf(getId()),
                getMa(),
                getTenChuTaiKhoan(),
                getNgayTao().format(DATE_FORMAT),
                String.valueOf(soTienGui),
                ngayGui.format(DATE_FORMAT),
                String.valueOf(laiSuat),
                String.valueOf(kyHan)
        );
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nLoại: Tiết kiệm"
                + "\nSố tiền gửi: " + (long)soTienGui
                + "\nNgày gửi: " + ngayGui.format(DATE_FORMAT)
                + "\nLãi suất: " + laiSuat + "%"
                + "\nKỳ hạn (tháng): " + kyHan;
    }
}

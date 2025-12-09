package model;

import java.time.LocalDate;

public class TaiKhoanThanhToan extends TaiKhoanNganHang {

    private String soThe;
    private double soTien;

    public TaiKhoanThanhToan(int id, String ma, String tenChuTaiKhoan, LocalDate ngayTao,
                             String soThe, double soTien) {
        super(id, ma, tenChuTaiKhoan, ngayTao);
        this.soThe = soThe;
        this.soTien = soTien;
    }

    @Override
    public String toCsvLine() {
        return String.join(",",
                String.valueOf(getId()),
                getMa(),
                getTenChuTaiKhoan(),
                getNgayTao().format(DATE_FORMAT),
                soThe,
                String.valueOf(soTien)
        );
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nLoại: Thanh toán"
                + "\nSố thẻ: " + soThe
                + "\nSố tiền trong tài khoản: " + (long)soTien;
    }
}

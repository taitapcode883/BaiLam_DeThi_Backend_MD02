package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class TaiKhoanNganHang {
    private int id;
    private String ma;
    private String tenChuTaiKhoan;
    private LocalDate ngayTao;

    public static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public TaiKhoanNganHang(int id, String ma, String tenChuTaiKhoan, LocalDate ngayTao) {
        this.id = id;
        this.ma = ma;
        this.tenChuTaiKhoan = tenChuTaiKhoan;
        this.ngayTao = ngayTao;
    }

    public abstract String toCsvLine();

    public int getId() { return id; }
    public String getMa() { return ma; }
    public String getTenChuTaiKhoan() { return tenChuTaiKhoan; }
    public LocalDate getNgayTao() { return ngayTao; }

    @Override
    public String toString() {
        return "Id: " + id + ", Mã: " + ma + ", Tên: " + tenChuTaiKhoan + ", Ngày tạo: " + ngayTao.format(DATE_FORMAT);
    }
}
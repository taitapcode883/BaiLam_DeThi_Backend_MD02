package service;

import exception.NotFoundBankAccountException;
import model.*;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BankAccountService {
    private List<TaiKhoanNganHang> accounts = new ArrayList<>();
    private final String PATH_FILE = "data/bank_accounts.csv";

    public BankAccountService() {
        loadFromFile();
    }

    public void loadFromFile() {
        accounts.clear();
        File file = new File(PATH_FILE);
        if (!file.exists()) {
            return;
        }

        try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] arr = line.split(",");
                if (arr[0].contains("ID")) continue;

                int id = Integer.parseInt(arr[0]);
                String ma = arr[1];
                String ten = arr[2];
                LocalDate ngayTao = LocalDate.parse(arr[3], TaiKhoanNganHang.DATE_FORMAT);

                if (arr.length == 8) {
                    double tienGui = Double.parseDouble(arr[4]);
                    LocalDate ngayGui = LocalDate.parse(arr[5], TaiKhoanNganHang.DATE_FORMAT);
                    double laiSuat = Double.parseDouble(arr[6]);
                    int kyHan = Integer.parseInt(arr[7]);
                    accounts.add(new TaiKhoanTietKiem(id, ma, ten, ngayTao, tienGui, ngayGui, laiSuat, kyHan));
                } else if (arr.length == 6) {
                    String soThe = arr[4];
                    double soTien = Double.parseDouble(arr[5]);
                    accounts.add(new TaiKhoanThanhToan(id, ma, ten, ngayTao, soThe, soTien));
                }
            }
            br.close();
            fr.close();
        } catch (Exception e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
    }

    public void saveToFile() {
        try {
            FileWriter fw = new FileWriter(PATH_FILE);
            BufferedWriter bw = new BufferedWriter(fw);

            for (TaiKhoanNganHang tk : accounts) {
                bw.write(tk.toCsvLine());
                bw.newLine();
            }

            bw.close();
            fw.close();
        } catch (IOException e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }

    public int getNewId() {
        int maxId = 0;
        for (TaiKhoanNganHang tk : accounts) {
            if (tk.getId() > maxId) {
                maxId = tk.getId();
            }
        }
        return maxId + 1;
    }

    public void add(TaiKhoanNganHang tk) {
        accounts.add(tk);
        saveToFile();
    }

    public List<TaiKhoanNganHang> getAll() {
        return accounts;
    }

    public void delete(String maTk) throws NotFoundBankAccountException {
        TaiKhoanNganHang tkCanXoa = null;

        for (TaiKhoanNganHang tk : accounts) {
            if (tk.getMa().equals(maTk)) {
                tkCanXoa = tk;
                break;
            }
        }

        if (tkCanXoa == null) {
            throw new NotFoundBankAccountException("Tài khoản không tồn tại.");
        } else {
            accounts.remove(tkCanXoa);
            saveToFile();
        }
    }

    public List<TaiKhoanNganHang> search(String tuKhoa) {
        List<TaiKhoanNganHang> ketQua = new ArrayList<>();
        for (TaiKhoanNganHang tk : accounts) {
            if (tk.getMa().contains(tuKhoa) || tk.getTenChuTaiKhoan().contains(tuKhoa)) {
                ketQua.add(tk);
            }
        }
        return ketQua;
    }

    public boolean checkExist(String ma) {
        for (TaiKhoanNganHang tk : accounts) {
            if (tk.getMa().equals(ma)) return true;
        }
        return false;
    }
}
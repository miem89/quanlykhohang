package app;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.*;

public class HoaDonForm extends JPanel {

    private JTabbedPane tabPane;

    // TRA CỨU
    private JTable tableTraCuu;
    private DefaultTableModel modelTraCuu;
    private JTextField txtMaHD, txtLoaiHD, txtNgay;

    // HÓA ĐƠN MỚI
    private JTextField txtTenKH, txtDiaChi, txtHinhThuc, txtTenHang, txtDonVi, txtSoLuong, txtDonGia, txtThanhTien;
    private JComboBox<String> cmbSanPham;
    private DefaultTableModel modelKho;
    private JTable tableKho;

    private java.util.List<String[]> dsHoaDon = new java.util.ArrayList<>();

    private DecimalFormat df = new DecimalFormat("#,###");

    public HoaDonForm() {
        setLayout(new BorderLayout());
        tabPane = new JTabbedPane();

        tabPane.add("Tra cứu hóa đơn", taoTabTraCuu());
        tabPane.add("Tạo hóa đơn mới", taoTabTaoHoaDon());

        add(tabPane, BorderLayout.CENTER);

        docFileHoaDon();
    }

    // ---------------------- TAB TRA CỨU ----------------------
    private JPanel taoTabTraCuu() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel pnlTop = new JPanel();

        pnlTop.add(new JLabel("Mã HĐ:"));
        txtMaHD = new JTextField(8);
        pnlTop.add(txtMaHD);

        pnlTop.add(new JLabel("Loại HĐ:"));
        txtLoaiHD = new JTextField(8);
        pnlTop.add(txtLoaiHD);

        pnlTop.add(new JLabel("Ngày:"));
        txtNgay = new JTextField(8);
        pnlTop.add(txtNgay);

        JButton btnTim = new JButton("Tìm hóa đơn");
        pnlTop.add(btnTim);

        panel.add(pnlTop, BorderLayout.NORTH);

        String[] cols = {"Mã HĐ", "Ngày", "Loại", "Khách hàng/Cty", "Tổng tiền"};
        modelTraCuu = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        tableTraCuu = new JTable(modelTraCuu);
        tableTraCuu.getTableHeader().setReorderingAllowed(false);
        tableTraCuu.getTableHeader().setResizingAllowed(false);
        panel.add(new JScrollPane(tableTraCuu), BorderLayout.CENTER);

        btnTim.addActionListener(e -> timHoaDon());

        return panel;
    }

    private void timHoaDon() {
        modelTraCuu.setRowCount(0);
        String ma = txtMaHD.getText().trim().toLowerCase();
        String loai = txtLoaiHD.getText().trim().toLowerCase();
        String ngay = txtNgay.getText().trim().toLowerCase();

        for (String[] hd : dsHoaDon) {
            if ((ma.isEmpty() || hd[0].toLowerCase().contains(ma)) &&
                (loai.isEmpty() || hd[2].toLowerCase().contains(loai)) &&
                (ngay.isEmpty() || hd[1].toLowerCase().contains(ngay))) {
                modelTraCuu.addRow(new Object[]{hd[0], hd[1], hd[2], hd[3], hd[4]});
            }
        }
    }

    // ---------------------- TAB TẠO HÓA ĐƠN ----------------------
    private JPanel taoTabTaoHoaDon() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel pnlForm = new JPanel(new GridLayout(8, 2, 5, 5));
        pnlForm.setBorder(BorderFactory.createTitledBorder("Thông tin hóa đơn bán hàng"));

        txtTenKH = new JTextField();
        txtDiaChi = new JTextField();
        txtHinhThuc = new JTextField();
        txtTenHang = new JTextField();
        txtDonVi = new JTextField();
        txtSoLuong = new JTextField();
        txtDonGia = new JTextField();
        txtThanhTien = new JTextField();
        txtThanhTien.setEditable(false);

        pnlForm.add(new JLabel("Tên KH/Cty:")); pnlForm.add(txtTenKH);
        pnlForm.add(new JLabel("Địa chỉ:")); pnlForm.add(txtDiaChi);
        pnlForm.add(new JLabel("Hình thức thanh toán:")); pnlForm.add(txtHinhThuc);
        pnlForm.add(new JLabel("Tên hàng:")); pnlForm.add(txtTenHang);
        pnlForm.add(new JLabel("Đơn vị tính:")); pnlForm.add(txtDonVi);
        pnlForm.add(new JLabel("Số lượng:")); pnlForm.add(txtSoLuong);
        pnlForm.add(new JLabel("Đơn giá:")); pnlForm.add(txtDonGia);
        pnlForm.add(new JLabel("Thành tiền:")); pnlForm.add(txtThanhTien);

        panel.add(pnlForm, BorderLayout.NORTH);

        // --- DANH SÁCH HÀNG TRONG KHO ---
        String[] cols = {"Mã SP", "Tên sản phẩm", "Loại", "Số lượng", "Đơn giá"};
        modelKho = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tableKho = new JTable(modelKho);
        tableKho.getTableHeader().setReorderingAllowed(false);
        tableKho.getTableHeader().setResizingAllowed(false);
        loadHangTrongKho();

        tableKho.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tableKho.getSelectedRow();
                if (row >= 0) {
                    txtTenHang.setText(modelKho.getValueAt(row, 1).toString());
                    txtDonVi.setText("Cái");
                    txtDonGia.setText(modelKho.getValueAt(row, 4).toString());
                }
            }
        });

        panel.add(new JScrollPane(tableKho), BorderLayout.CENTER);

        JButton btnTinh = new JButton("Tính tiền");
        JButton btnLuu = new JButton("Lưu hóa đơn");

        JPanel pnlBtn = new JPanel();
        pnlBtn.add(btnTinh);
        pnlBtn.add(btnLuu);
        panel.add(pnlBtn, BorderLayout.SOUTH);

        btnTinh.addActionListener(e -> tinhThanhTien());
        btnLuu.addActionListener(e -> luuHoaDon());

        return panel;
    }

    private void tinhThanhTien() {
        try {
            int soLuong = Integer.parseInt(txtSoLuong.getText());
            double donGia = Double.parseDouble(txtDonGia.getText());
            double thanhTien = soLuong * donGia;
            txtThanhTien.setText(df.format(thanhTien));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng số lượng và đơn giá!");
        }
    }

    private void loadHangTrongKho() {
        modelKho.setRowCount(0);
        for (Object[] sp : DataSample.getSanPham()) {
            modelKho.addRow(new Object[]{sp[0], sp[1], sp[2], sp[3], sp[4]});
        }
    }

    private void luuHoaDon() {
        if (txtTenKH.getText().trim().isEmpty() || txtThanhTien.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đủ thông tin trước khi lưu!");
            return;
        }

        String maHD = taoMaHDMoi();
        String ngay = LocalDate.now().toString();
        String loai = "Bán hàng";
        String khach = txtTenKH.getText();
        String tong = txtThanhTien.getText();

        dsHoaDon.add(new String[]{maHD, ngay, loai, khach, tong});
        ghiFileHoaDon();

        JOptionPane.showMessageDialog(this, "Đã lưu hóa đơn mới: " + maHD);

        txtTenKH.setText("");
        txtDiaChi.setText("");
        txtHinhThuc.setText("");
        txtTenHang.setText("");
        txtDonVi.setText("");
        txtSoLuong.setText("");
        txtDonGia.setText("");
        txtThanhTien.setText("");

        timHoaDon(); // cập nhật tra cứu ngay
    }

    private String taoMaHDMoi() {
        int max = 0;
        for (String[] hd : dsHoaDon) {
            try {
                int n = Integer.parseInt(hd[0].substring(2));
                if (n > max) max = n;
            } catch (Exception ignored) {}
        }
        return String.format("HD%03d", max + 1);
    }

    private void docFileHoaDon() {
        File f = new File("hoadon.csv");
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length >= 5) dsHoaDon.add(p);
            }
            timHoaDon();
        } catch (Exception ignored) {}
    }

    private void ghiFileHoaDon() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("hoadon.csv"))) {
            for (String[] hd : dsHoaDon) {
                pw.println(String.join(",", hd));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

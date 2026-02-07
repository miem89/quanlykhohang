package app;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;


public class ThongKeForm extends JPanel {
    private JComboBox<String> cmbLoaiHang;
    private JTable table;
    private DefaultTableModel model;

    public ThongKeForm() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("THỐNG KÊ KHO", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(new Color(40, 70, 120));
        add(lblTitle, BorderLayout.NORTH);

        // --- DANH SÁCH LOẠI HÀNG ---
        JPanel pnlTop = new JPanel();
        pnlTop.add(new JLabel("Loại hàng:"));
        cmbLoaiHang = new JComboBox<>();
        cmbLoaiHang.addItem("Tất cả");
        for (String loai : DataSample.getLoaiHang()) {
            cmbLoaiHang.addItem(loai);
        }
        pnlTop.add(cmbLoaiHang);
        add(pnlTop, BorderLayout.NORTH);

        // --- BẢNG SẢN PHẨM ---
        String[] cols = {"Mã SP", "Tên sản phẩm", "Loại hàng", "Số lượng", "Đơn giá", "Nhà cung cấp", "Hạn bảo hành", "Ngày nhập hàng"};
        model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false; // Không cho sửa
            }
        };

        table = new JTable(model);
        table.getTableHeader().setReorderingAllowed(false); // Không kéo cột
        table.getTableHeader().setResizingAllowed(false);   // Không resize
        JScrollPane sp = new JScrollPane(table);
        add(sp, BorderLayout.CENTER);

        // --- SỰ KIỆN CHỌN LOẠI HÀNG ---
        cmbLoaiHang.addActionListener(e -> hienThiDuLieuTheoLoai());

        // --- HIỂN THỊ TẤT CẢ LÚC ĐẦU ---
        hienThiDuLieuTheoLoai();
    }

    private void hienThiDuLieuTheoLoai() {
        model.setRowCount(0); // Xóa dữ liệu cũ

        String loaiChon = cmbLoaiHang.getSelectedItem().toString();
        List<Object[]> dsSP = DataSample.getSanPham();

        for (Object[] sp : dsSP) {
            String loai = sp[2].toString();
            if (loaiChon.equals("Tất cả") || loai.equalsIgnoreCase(loaiChon)) {
                model.addRow(sp);
            }
        }
    }
}

package app;

import javax.swing.*;
import java.awt.*;

public class SanPhamForm {
    private JPanel panel;

    public SanPhamForm() {
        panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("<html><h2>Chi tiết sản phẩm</h2><p>Hiển thị thông tin sản phẩm khi chọn từ Thống kê.</p></html>"), BorderLayout.CENTER);
    }

    public JPanel getPanel() {
        return panel;
    }
}

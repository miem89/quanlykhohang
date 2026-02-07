package app;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainForm extends JFrame {

    private JPanel pnlMenu, pnlContent;
    private JButton btnTrangChu, btnDoanhThu, btnHoaDon, btnKho, btnDangXuat;
    private boolean daDangNhap = false;

    public MainForm() {
        setTitle("Quản Lý Kho Hàng");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        taoMenu();
        taoNoiDungTrangChu();

        setVisible(true);
    }

    private void taoMenu() {
        pnlMenu = new JPanel();
        pnlMenu.setLayout(new GridLayout(8, 1, 5, 5));
        pnlMenu.setBackground(new Color(40, 60, 90));
        pnlMenu.setPreferredSize(new Dimension(200, 0));

        JLabel lblMenu = new JLabel("MENU", SwingConstants.CENTER);
        lblMenu.setFont(new Font("Arial", Font.BOLD, 20));
        lblMenu.setForeground(Color.WHITE);
        pnlMenu.add(lblMenu);

        btnTrangChu = taoNut("Trang chủ");
        btnDoanhThu = taoNut("Doanh thu");
        btnHoaDon = taoNut("Hóa đơn");
        btnKho = taoNut("Thống kê kho");
        btnDangXuat = taoNut("Đăng xuất");

        pnlMenu.add(btnTrangChu);
        pnlMenu.add(btnDoanhThu);
        pnlMenu.add(btnHoaDon);
        pnlMenu.add(btnKho);
        pnlMenu.add(btnDangXuat);

        // Sự kiện bấm nút
        btnTrangChu.addActionListener(e -> {
            if (!daDangNhap) {
                hienTrangChu();
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng đăng xuất để quay lại trang chủ!");
            }
        });

        btnDoanhThu.addActionListener(e -> {
            if (kiemTraDangNhap()) hienNoiDung(new DoanhThuForm());
        });

        btnHoaDon.addActionListener(e -> {
            if (kiemTraDangNhap()) hienNoiDung(new HoaDonForm());
        });

        btnKho.addActionListener(e -> {
            if (kiemTraDangNhap()) hienNoiDung(new ThongKeForm());
        });

        btnDangXuat.addActionListener(e -> {
            if (daDangNhap) {
                daDangNhap = false;
                JOptionPane.showMessageDialog(this, "Đã đăng xuất thành công!");
                hienTrangChu();
            } else {
                JOptionPane.showMessageDialog(this, "Bạn chưa đăng nhập!");
            }
        });

        add(pnlMenu, BorderLayout.WEST);
    }

    private JButton taoNut(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(60, 90, 130));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(90, 130, 180));
            }

            public void mouseExited(MouseEvent e) {
                btn.setBackground(new Color(60, 90, 130));
            }
        });

        return btn;
    }

    private void taoNoiDungTrangChu() {
        pnlContent = new JPanel(new BorderLayout());
        hienTrangChu();
        add(pnlContent, BorderLayout.CENTER);
    }

    private void hienTrangChu() {
        pnlContent.removeAll();
        JPanel home = new JPanel();
        home.setLayout(new BorderLayout());
        home.setBackground(Color.BLUE);

        JLabel lblTitle = new JLabel("HỆ THỐNG QUẢN LÝ KHO HÀNG", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Times New Roman", Font.BOLD, 35));
        lblTitle.setForeground(new Color(255,255,255));
        home.add(lblTitle, BorderLayout.NORTH);

        // 🔹 Thay vì có chi nhánh, chỉ có khung đăng nhập
        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(new Color(51, 204, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

      // Label
      JLabel lblUser = new JLabel("Tên đăng nhập:");
      lblUser.setFont(new Font("Arial", Font.BOLD, 20));

      JLabel lblPass = new JLabel("Mật khẩu:");
      lblPass.setFont(new Font("Arial", Font.BOLD, 20));

       // Ô nhập
       JTextField txtUser = new JTextField(20);
       txtUser.setFont(new Font("Arial", Font.PLAIN, 20));
       txtUser.setBorder(BorderFactory.createLineBorder(new Color(0, 120, 215), 2));

       JPasswordField txtPass = new JPasswordField(20);
       txtPass.setFont(new Font("Arial", Font.PLAIN, 20));
       txtPass.setBorder(BorderFactory.createLineBorder(new Color(0, 120, 215), 2));

       // Nút đăng nhập đẹp
       JButton btnLogin = new JButton("Đăng nhập");
       btnLogin.setFont(new Font("Arial", Font.BOLD, 20));
       btnLogin.setFocusPainted(false);
       btnLogin.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
       btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));

      



        gbc.gridx = 0; gbc.gridy = 0; loginPanel.add(lblUser, gbc);
        gbc.gridx = 1; gbc.gridy = 0; loginPanel.add(txtUser, gbc);
        gbc.gridx = 0; gbc.gridy = 1; loginPanel.add(lblPass, gbc);
        gbc.gridx = 1; gbc.gridy = 1; loginPanel.add(txtPass, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; loginPanel.add(btnLogin, gbc);

        home.add(loginPanel, BorderLayout.CENTER);

        btnLogin.addActionListener(e -> {
            String user = txtUser.getText().trim();
            String pass = new String(txtPass.getPassword()).trim();

            if (user.equals("admin") && pass.equals("123")) {
                daDangNhap = true;
                JOptionPane.showMessageDialog(this, "Đăng nhập thành công!");
                hienNoiDung(new JLabel("<html><h2 style='text-align:center;'>Chào mừng bạn đến với hệ thống quản lý kho!</h2></html>", SwingConstants.CENTER));
            } else {
                JOptionPane.showMessageDialog(this, "Sai tên đăng nhập hoặc mật khẩu!");
            }
        });

        pnlContent.add(home, BorderLayout.CENTER);
        pnlContent.revalidate();
        pnlContent.repaint();
    }

    private boolean kiemTraDangNhap() {
        if (!daDangNhap) {
            JOptionPane.showMessageDialog(this, "Vui lòng đăng nhập để sử dụng chức năng này!");
            return false;
        }
        return true;
    }

    private void hienNoiDung(JComponent comp) {
        pnlContent.removeAll();
        pnlContent.add(comp, BorderLayout.CENTER);
        pnlContent.revalidate();
        pnlContent.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainForm());
    }
}

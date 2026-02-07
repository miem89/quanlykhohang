/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package app;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.*;

public class DoanhThuForm extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private java.util.List<String[]> dsDoanhThu = new ArrayList<>();
    private File fileData = new File("doanhthu.csv");

    public DoanhThuForm() {
        setLayout(new BorderLayout());
        setBackground(new Color(250, 250, 250));

        JLabel lblTitle = new JLabel("THỐNG KÊ DOANH THU", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(30, 80, 160));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(lblTitle, BorderLayout.NORTH);

        String[] cols = {"Tháng", "Năm", "Số hoá đơn", "Tổng doanh thu (VND)", "Lợi nhuận (VND)"};
        model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(model);
        table.getTableHeader().setReorderingAllowed(false);
        table.setRowHeight(25);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Bảng thống kê"));
        add(scroll, BorderLayout.CENTER);

        loadData();
    }

    private void loadData() {
        model.setRowCount(0);
        dsDoanhThu.clear();

        if (fileData.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(fileData))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length == 5) dsDoanhThu.add(parts);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            // Dữ liệu mẫu
            String[][] sample = {
                {"1", "2025", "15", "125000000", "22000000"},
                {"2", "2025", "18", "134000000", "23000000"},
                {"3", "2025", "20", "156000000", "26000000"},
                {"4", "2025", "25", "184000000", "30000000"},
                {"5", "2025", "28", "195000000", "31500000"},
                {"6", "2025", "32", "210000000", "34000000"},
                {"7", "2025", "35", "225000000", "37000000"},
                {"8", "2025", "30", "215000000", "35000000"},
                {"9", "2025", "31", "218000000", "35500000"},
                {"10", "2025", "33", "230000000", "37000000"}
            };
            for (String[] d : sample) dsDoanhThu.add(d);
            saveToFile();
        }

        for (String[] d : dsDoanhThu) model.addRow(d);
    }

    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileData))) {
            for (String[] d : dsDoanhThu) {
                pw.println(String.join(",", d));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


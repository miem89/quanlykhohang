package app;

import java.util.*;
import java.io.File;


public class DataSample {


    // Dữ liệu mẫu cho phần sản phẩm
    public static List<String> getLoaiHang() {
    List<String> loai = new ArrayList<>();
    loai.add("Laptop");
    loai.add("Phụ kiện");
    loai.add("Linh kiện");
    return loai;
}   
    public static List<Object[]> getSanPham() {
    List<Object[]> ds = new ArrayList<>();
    ds.add(new Object[]{"SP001", "Laptop Dell XPS 13", "Laptop", 10, 25000000, "Dell Việt Nam", "12 tháng", "2025-02-12"});
    ds.add(new Object[]{"SP002", "Chuột Logitech M331", "Phụ kiện", 50, 350000, "Logitech", "6 tháng", "2025-03-01"});
    ds.add(new Object[]{"SP003", "Mainboard MSI B450", "Linh kiện", 15, 2700000, "MSI Việt Nam", "24 tháng", "2025-01-20"});
    ds.add(new Object[]{"SP004", "Tai nghe Razer Kraken", "Phụ kiện", 20, 1500000, "Razer", "12 tháng", "2025-04-10"});
    ds.add(new Object[]{"SP005", "CPU Ryzen 7 5800X", "Linh kiện", 8, 7500000, "AMD Việt Nam", "36 tháng", "2025-02-05"});
    return ds;
}


    // Dữ liệu mẫu cho phần doanh thu
    public static List<String[]> getDoanhThuMau() {
        List<String[]> list = new ArrayList<>();
        list.add(new String[]{"1", "2025", "15", "125,000,000", "22,000,000"});
        list.add(new String[]{"2", "2025", "18", "134,000,000", "23,000,000"});
        list.add(new String[]{"3", "2025", "20", "156,000,000", "26,000,000"});
        list.add(new String[]{"4", "2025", "25", "184,000,000", "30,000,000"});
        list.add(new String[]{"5", "2025", "28", "195,000,000", "31,500,000"});
        list.add(new String[]{"6", "2025", "32", "210,000,000", "34,000,000"});
        list.add(new String[]{"7", "2025", "35", "225,000,000", "37,000,000"});
        list.add(new String[]{"8", "2025", "30", "215,000,000", "35,000,000"});
        list.add(new String[]{"9", "2025", "31", "218,000,000", "35,500,000"});
        list.add(new String[]{"10", "2025", "33", "230,000,000", "37,000,000"});
        return list;
    }

    // Sinh mã hoá đơn tự động (HD001, HD002, ...)
    public static String generateMaHoaDon() {
        File file = new File("hoadon.csv");
        int count = 1;
        if (file.exists()) {
            try (Scanner sc = new Scanner(file)) {
                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();
                    if (!line.isEmpty()) count++;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return String.format("HD%03d", count);
    }

    // Lấy ngày hiện tại dạng dd/MM/yyyy
    public static String getNgayHienTai() {
        java.time.LocalDate now = java.time.LocalDate.now();
        return String.format("%02d/%02d/%d", now.getDayOfMonth(), now.getMonthValue(), now.getYear());
    }
}

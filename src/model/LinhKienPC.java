/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

/**
 *
 * @author Administrator
 */
public class LinhKienPC extends SanPham {
    private String loaiLinhKien;  // Mainboard, RAM, SSD, VGA...
    private String hangSX;        // ASUS, MSI, Kingston...
    private String thongSo;       // Ví dụ: DDR4 16GB 3200MHz

    public LinhKienPC(String maSP, String tenSP, int soLuong, double gia,
                      String loaiLinhKien, String hangSX, String thongSo) {
        super(maSP, tenSP, "Linh kiện PC", soLuong, gia);
        this.loaiLinhKien = loaiLinhKien;
        this.hangSX = hangSX;
        this.thongSo = thongSo;
    }

    @Override
    public String toString() {
        return super.toString() + 
               " | Loại: " + loaiLinhKien +
               ", Hãng: " + hangSX +
               ", Thông số: " + thongSo;
    }
}

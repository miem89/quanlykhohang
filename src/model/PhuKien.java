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
public class PhuKien extends SanPham {
    private String loaiPhuKien;
    private String hangSX;

    public PhuKien(String maSP, String tenSP, int soLuong, double gia, String loaiPhuKien, String hangSX) {
        super(maSP, tenSP, "Phụ kiện", soLuong, gia);
        this.loaiPhuKien = loaiPhuKien;
        this.hangSX = hangSX;
    }

    @Override
    public String toString() {
        return super.toString() + " | Loại: " + loaiPhuKien + ", Hãng: " + hangSX;
    }
}
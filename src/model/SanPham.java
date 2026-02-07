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
public class SanPham {
    protected String maSP;
    protected String tenSP;
    protected String loaiSP;
    protected int soLuong;
    protected double gia;

    public SanPham(String maSP, String tenSP, String loaiSP, int soLuong, double gia) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.loaiSP = loaiSP;
        this.soLuong = soLuong;
        this.gia = gia;
    }

    public String getMaSP() { return maSP; }
    public String getTenSP() { return tenSP; }
    public String getLoaiSP() { return loaiSP; }
    public int getSoLuong() { return soLuong; }
    public void setSoLuong() {this.soLuong = soLuong;}
    public double getGia() { return gia; }

    @Override
    public String toString() {
        return tenSP + " (" + loaiSP + ") - SL: " + soLuong + ", Giá: " + gia + " VNĐ";
    }
}

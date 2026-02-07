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
public class Laptop extends SanPham {
    private String cpu;
    private int ram;
    private String cardDoHoa;

    public Laptop(String maSP, String tenSP, int soLuong, double gia, String cpu, int ram, String cardDoHoa) {
        super(maSP, tenSP, "Laptop", soLuong, gia);
        this.cpu = cpu;
        this.ram = ram;
        this.cardDoHoa = cardDoHoa;
    }

    @Override
    public String toString() {
        return super.toString() + " | CPU: " + cpu + ", RAM: " + ram + "GB, GPU: " + cardDoHoa;
    }
}
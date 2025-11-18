package com.example.ghichu;

public class GhiChu {
    private int id;
    private String tenGhiChu;

    public GhiChu(int id, String tenGhiChu) {
        this.id = id;
        this.tenGhiChu = tenGhiChu;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTenGhiChu() {
        return tenGhiChu;
    }

    public void setTenGhiChu(String tenGhiChu) {
        this.tenGhiChu = tenGhiChu;
    }
}

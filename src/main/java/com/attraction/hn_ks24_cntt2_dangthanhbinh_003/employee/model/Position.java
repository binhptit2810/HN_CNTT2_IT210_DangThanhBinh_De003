package com.attraction.hn_ks24_cntt2_dangthanhbinh_003.employee.model;

public enum Position {
    TRUONG_PHONG("Trưởng phòng"),
    NHAN_VIEN("Nhân viên"),
    THUC_TAP_SINH("Thực tập sinh");

    private final String label;

    Position(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}


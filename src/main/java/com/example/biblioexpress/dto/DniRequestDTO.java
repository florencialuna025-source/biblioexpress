package com.example.biblioexpress.dto;

import java.util.List;

public class DniRequestDTO {
    private List<String> dnis;

    public DniRequestDTO() {}

    public List<String> getDnis() {
        return dnis;
    }

    public void setDnis(List<String> dnis) {
        this.dnis = dnis;
    }
}
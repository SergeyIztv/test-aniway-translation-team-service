package com.example.testaniwaytranslationteamservice.dto.weather;

import lombok.Data;

public class Current {
    public double temp_c;
    public double temp_f;
    public Condition condition;

    @Data
    public static class Condition {
        public String text;
        public String icon;
    }
}

package com.Weather.Util;

public class CsvValueUtil {

    private static boolean isInvalid(String v) {
        return v == null|| v.trim().isEmpty()|| v.equalsIgnoreCase("N/A")|| v.equalsIgnoreCase("NA") || v.equals("-9999");
    }

    public static Integer toInteger(String v) {
        if (isInvalid(v)) {
            return null;
        }
        return Integer.parseInt(v.trim());
    }

    public static Double toDouble(String v) {
        if (isInvalid(v)) {
            return null;
        }
        return Double.parseDouble(v.trim());
    }

    public static String toStringValue(String v) {
        if (v == null || v.trim().isEmpty() || v.equalsIgnoreCase("N/A")) {
            return null;
        }
        return v.trim();
    }
}
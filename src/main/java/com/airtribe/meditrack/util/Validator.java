package com.airtribe.meditrack.util;
public final class Validator {
    private Validator() {}
    public static void requireText(String value,String field){if(value==null||value.isBlank())throw new IllegalArgumentException(field+" is required");}
    public static void requirePositive(int value,String field){if(value<=0)throw new IllegalArgumentException(field+" must be positive");}
}

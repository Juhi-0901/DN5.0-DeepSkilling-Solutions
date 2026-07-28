package com.deepskilling.factory;

public class ExcelDocument implements Document {
    @Override public void open() { System.out.println("Opening Excel (.xlsx) document"); }
    @Override public void save() { System.out.println("Saving Excel (.xlsx) document"); }
    @Override public void close() { System.out.println("Closing Excel (.xlsx) document"); }
    @Override public String getType() { return "Excel"; }
}

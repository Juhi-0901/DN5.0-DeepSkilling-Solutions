package com.deepskilling.factory;

public class WordDocument implements Document {
    @Override public void open() { System.out.println("Opening Word (.docx) document"); }
    @Override public void save() { System.out.println("Saving Word (.docx) document"); }
    @Override public void close() { System.out.println("Closing Word (.docx) document"); }
    @Override public String getType() { return "Word"; }
}

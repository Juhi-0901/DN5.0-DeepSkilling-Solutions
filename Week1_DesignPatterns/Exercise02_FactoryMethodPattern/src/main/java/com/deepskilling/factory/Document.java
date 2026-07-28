package com.deepskilling.factory;

public interface Document {
    void open();
    void save();
    void close();
    String getType();
}

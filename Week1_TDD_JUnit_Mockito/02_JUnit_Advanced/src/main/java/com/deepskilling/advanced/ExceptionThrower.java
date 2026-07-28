package com.deepskilling.advanced;

public class ExceptionThrower {
    public void throwException(int code) {
        if (code == 1) throw new IllegalArgumentException("bad arg");
        if (code == 2) throw new IllegalStateException("bad state");
        if (code == 3) throw new NullPointerException("nothing here");
    }
}

package com.deepskilling.command;
public class Fan {
    private final String location;
    private int speed; // 0-3
    public Fan(String location) { this.location = location; }
    public void setSpeed(int s) {
        if (s < 0 || s > 3) throw new IllegalArgumentException("speed 0-3");
        speed = s;
        System.out.println(location + " fan speed = " + speed);
    }
    public int getSpeed() { return speed; }
}

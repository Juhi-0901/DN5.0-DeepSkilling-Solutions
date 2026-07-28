package com.deepskilling.command;
public class FanSpeedCommand implements Command {
    private final Fan fan;
    private final int targetSpeed;
    private int previousSpeed;
    public FanSpeedCommand(Fan fan, int targetSpeed) { this.fan = fan; this.targetSpeed = targetSpeed; }
    @Override public void execute() {
        previousSpeed = fan.getSpeed();
        fan.setSpeed(targetSpeed);
    }
    @Override public void undo() { fan.setSpeed(previousSpeed); }
}

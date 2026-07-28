package com.deepskilling.command;

public class CommandTest {
    public static void main(String[] args) {
        Light livingRoom = new Light("Living Room");
        Fan bedroomFan = new Fan("Bedroom");
        RemoteControl remote = new RemoteControl();

        remote.setCommand(new LightOnCommand(livingRoom));
        remote.pressButton();

        remote.setCommand(new FanSpeedCommand(bedroomFan, 3));
        remote.pressButton();

        remote.setCommand(new LightOffCommand(livingRoom));
        remote.pressButton();

        System.out.println("-- undo x3 --");
        remote.pressUndo(); remote.pressUndo(); remote.pressUndo();
    }
}

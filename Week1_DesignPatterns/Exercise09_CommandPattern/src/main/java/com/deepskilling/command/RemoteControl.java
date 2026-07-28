package com.deepskilling.command;
import java.util.ArrayDeque;
import java.util.Deque;

public class RemoteControl {
    private Command slot;
    private final Deque<Command> history = new ArrayDeque<>();
    public void setCommand(Command command) { this.slot = command; }
    public void pressButton() {
        if (slot == null) return;
        slot.execute();
        history.push(slot);
    }
    public void pressUndo() {
        if (history.isEmpty()) return;
        history.pop().undo();
    }
}

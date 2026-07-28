package com.deepskilling.command;
public interface Command {
    void execute();
    default void undo() {}
}

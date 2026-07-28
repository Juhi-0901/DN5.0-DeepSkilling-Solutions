package com.deepskilling.task;

public class TaskDemo {
    public static void main(String[] args) {
        TaskList list = new TaskList();
        list.addLast(new Task(1, "Setup repo",   "OPEN"));
        list.addLast(new Task(2, "Write API",    "OPEN"));
        list.addLast(new Task(3, "Write tests",  "IN_PROGRESS"));
        list.addFirst(new Task(0, "Kickoff",     "DONE"));

        System.out.println("--- traverse ---"); list.traverse();
        System.out.println("--- search 2 ---" + list.search(2));
        System.out.println("--- delete 1 ---" + list.delete(1));
        System.out.println("--- traverse ---"); list.traverse();
    }
}

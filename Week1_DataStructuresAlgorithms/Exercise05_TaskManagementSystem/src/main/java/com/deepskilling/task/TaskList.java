package com.deepskilling.task;

/** Singly linked list of Tasks. */
public class TaskList {
    private Task head;
    private int size;

    // O(1) - insert at head
    public void addFirst(Task t) { t.next = head; head = t; size++; }

    // O(n) - insert at tail
    public void addLast(Task t) {
        if (head == null) { head = t; size++; return; }
        Task cur = head;
        while (cur.next != null) cur = cur.next;
        cur.next = t;
        size++;
    }
    // O(n)
    public Task search(int id) {
        for (Task cur = head; cur != null; cur = cur.next) if (cur.getTaskId() == id) return cur;
        return null;
    }
    // O(n)
    public void traverse() {
        for (Task cur = head; cur != null; cur = cur.next) System.out.println(cur);
    }
    // O(n)
    public boolean delete(int id) {
        if (head == null) return false;
        if (head.getTaskId() == id) { head = head.next; size--; return true; }
        for (Task cur = head; cur.next != null; cur = cur.next) {
            if (cur.next.getTaskId() == id) { cur.next = cur.next.next; size--; return true; }
        }
        return false;
    }
    public int size() { return size; }
}

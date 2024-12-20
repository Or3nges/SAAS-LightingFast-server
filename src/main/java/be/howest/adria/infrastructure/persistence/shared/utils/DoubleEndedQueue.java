package be.howest.adria.infrastructure.persistence.shared.utils;

import java.util.ArrayDeque;
import java.util.Deque;

public class DoubleEndedQueue<T> {
    private final Deque<T> deque;

    public DoubleEndedQueue() {
        this.deque = new ArrayDeque<>();
    }

    public void addBothSides(T element1, T element2) {
        deque.addFirst(element1);
        deque.addLast(element2);
    }

    public Deque<T> getDeque() {
        return deque;
    }
}
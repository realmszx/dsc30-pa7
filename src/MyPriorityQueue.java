/*
 * Name: Rachit Jain
 * PID: A18942551
 */

import java.util.NoSuchElementException;

/**
 * A priority queue of Float values in which the smallest value is at the
 * head. It adapts a 4-ary min-heap (dHeap) to the queue interface.
 *
 * @author Rachit Jain
 * @since 2026-11-27
 */
public class MyPriorityQueue {
    private static final int BRANCHING_FACTOR = 4;

    private dHeap pQueue;

    /**
     * Creates an empty priority queue backed by a 4-ary min-heap.
     *
     * @param initialSize the initial capacity of the underlying heap
     */
    public MyPriorityQueue(int initialSize) {
        pQueue = new dHeap(BRANCHING_FACTOR, initialSize, false);
    }

    /**
     * Inserts the given value into the priority queue.
     *
     * @param value the value to insert
     * @return true once the value has been inserted
     * @throws NullPointerException if value is null
     */
    public boolean offer(Float value) {
        if (value == null) {
            throw new NullPointerException();
        }
        pQueue.add(value);
        return true;
    }

    /**
     * Removes and returns the smallest value in the queue.
     *
     * @return the smallest value, or null if the queue is empty
     */
    public Float poll() {
        if (isEmpty()) {
            return null;
        }
        return pQueue.remove();
    }

    /**
     * Removes all values from the queue.
     */
    public void clear() {
        pQueue.clear();
    }

    /**
     * Returns the smallest value in the queue without removing it.
     *
     * @return the smallest value, or null if the queue is empty
     */
    public Float peek() {
        try {
            return pQueue.element();
        } catch (NoSuchElementException e) {
            return null;
        }
    }

    /**
     * Checks whether the queue is empty.
     *
     * @return true if the queue has no values, false otherwise
     */
    public boolean isEmpty() {
        return pQueue.size() == 0;
    }
}

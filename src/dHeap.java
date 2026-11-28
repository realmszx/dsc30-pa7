/*
 * Name: Rachit Jain
 * PID: A18942551
 */

import java.util.NoSuchElementException;

/**
 * An array-backed d-ary heap of Float values that can act as either a
 * max-heap or a min-heap. The root is stored at index 0, the children of
 * index j are at d * j + 1 through d * j + d, and the parent of index j is
 * at (j - 1) / d.
 *
 * @author Rachit Jain
 * @since 2026-11-27
 */
public class dHeap {
    private static final int DEFAULT_CAPACITY = 10;
    private static final int BINARY_HEAP = 2;
    private static final int RESIZE_FACTOR = 2;

    private Float[] heap;
    private int d;
    private int nelems;
    private boolean isMaxHeap;

    /**
     * Creates a binary max-heap with the default initial capacity of 10.
     */
    public dHeap() {
        this(BINARY_HEAP, DEFAULT_CAPACITY, true);
    }

    /**
     * Creates a binary max-heap with the given initial capacity.
     *
     * @param heapSize the initial capacity of the heap
     */
    public dHeap(int heapSize) {
        this(BINARY_HEAP, heapSize, true);
    }

    /**
     * Creates a d-ary heap with the given branching factor and capacity.
     *
     * @param d the branching factor of the heap
     * @param heapSize the initial capacity of the heap
     * @param isMaxHeap true for a max-heap, false for a min-heap
     * @throws IllegalArgumentException if d is less than 1
     */
    public dHeap(int d, int heapSize, boolean isMaxHeap) {
        if (d < 1) {
            throw new IllegalArgumentException();
        }
        this.d = d;
        this.isMaxHeap = isMaxHeap;
        this.heap = new Float[heapSize];
        this.nelems = 0;
    }

    /**
     * Returns the number of entries stored in the heap.
     *
     * @return the number of entries in the heap
     */
    public int size() {
        return nelems;
    }

    /**
     * Adds the given entry to the heap, resizing the backing array if full.
     *
     * @param value the entry to add
     * @throws NullPointerException if value is null
     */
    public void add(Float value) {
        if (value == null) {
            throw new NullPointerException();
        }
        if (nelems == heap.length) {
            resize();
        }
        heap[nelems] = value;
        nelems++;
        bubbleUp(nelems - 1);
    }

    /**
     * Removes and returns the root entry of the heap.
     *
     * @return the root entry (largest for a max-heap, smallest for a min-heap)
     * @throws NoSuchElementException if the heap is empty
     */
    public Float remove() {
        if (nelems == 0) {
            throw new NoSuchElementException();
        }
        Float root = heap[0];
        nelems--;
        heap[0] = heap[nelems];
        heap[nelems] = null;
        if (nelems > 0) {
            trickleDown(0);
        }
        return root;
    }

    /**
     * Removes all entries from the heap, keeping its current capacity.
     */
    public void clear() {
        heap = new Float[heap.length];
        nelems = 0;
    }

    /**
     * Returns the root entry of the heap without removing it.
     *
     * @return the root entry
     * @throws NoSuchElementException if the heap is empty
     */
    public Float element() {
        if (nelems == 0) {
            throw new NoSuchElementException();
        }
        return heap[0];
    }

    /**
     * Returns the index of the parent of the node at the given index.
     *
     * @param index the index of a non-root node
     * @return the index of its parent
     */
    private int parent(int index) {
        return (index - 1) / d;
    }

    /**
     * Moves the entry at the given index up until its parent has higher
     * priority than or equal priority to it.
     *
     * @param index the index of the entry to move up
     */
    private void bubbleUp(int index) {
        int current = index;
        while (current > 0 && hasHigherPriority(heap[current], heap[parent(current)])) {
            swap(current, parent(current));
            current = parent(current);
        }
    }

    /**
     * Moves the entry at the given index down, swapping it with its
     * highest-priority child, until no child has higher priority.
     *
     * @param index the index of the entry to move down
     */
    private void trickleDown(int index) {
        int current = index;
        while (true) {
            int firstChild = d * current + 1;
            if (firstChild >= nelems) {
                return;
            }
            int lastChild = Math.min(firstChild + d, nelems);
            int best = firstChild;
            for (int child = firstChild + 1; child < lastChild; child++) {
                if (hasHigherPriority(heap[child], heap[best])) {
                    best = child;
                }
            }
            if (!hasHigherPriority(heap[best], heap[current])) {
                return;
            }
            swap(current, best);
            current = best;
        }
    }

    /**
     * Doubles the capacity of the backing array, keeping all entries.
     */
    private void resize() {
        Float[] larger = new Float[Math.max(1, heap.length * RESIZE_FACTOR)];
        System.arraycopy(heap, 0, larger, 0, nelems);
        heap = larger;
    }

    /**
     * Checks whether the first value belongs strictly above the second value
     * in this heap: larger for a max-heap, smaller for a min-heap.
     *
     * @param first the first value
     * @param second the second value
     * @return true if first has strictly higher priority than second
     */
    private boolean hasHigherPriority(Float first, Float second) {
        int comparison = first.compareTo(second);
        return isMaxHeap ? comparison > 0 : comparison < 0;
    }

    /**
     * Swaps the entries at two indices of the backing array.
     *
     * @param first the first index
     * @param second the second index
     */
    private void swap(int first, int second) {
        Float temp = heap[first];
        heap[first] = heap[second];
        heap[second] = temp;
    }
}

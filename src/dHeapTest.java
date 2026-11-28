/*
 * Name: Rachit Jain
 * PID: A18942551
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for dHeap: constructors, size, add, remove, clear, element,
 * min- and max-heaps, branching factors 1-5, resizing, duplicates,
 * and all specified exceptions.
 */
public class dHeapTest {
    private dHeap maxHeap;
    private dHeap minHeap;

    @BeforeEach
    public void setUp() {
        maxHeap = new dHeap();
        minHeap = new dHeap(4, 10, false);
    }

    private static void addAll(dHeap heap, float... values) {
        for (float v : values) {
            heap.add(v);
        }
    }

    private static void assertRemovesInOrder(dHeap heap, float... expected) {
        for (float v : expected) {
            assertEquals(Float.valueOf(v), heap.remove());
        }
        assertEquals(0, heap.size());
    }

    // ---------- constructors ----------

    @Test
    public void testDefaultConstructor() {
        dHeap heap = new dHeap();
        assertEquals(0, heap.size());
        addAll(heap, 1f, 5f, 3f);
        assertEquals(5f, heap.element());
        // default capacity 10 must still grow past 10
        for (int i = 0; i < 20; i++) {
            heap.add((float) i);
        }
        assertEquals(23, heap.size());
        assertEquals(19f, heap.element());
    }

    @Test
    public void testCapacityConstructor() {
        dHeap heap = new dHeap(1);
        assertEquals(0, heap.size());
        addAll(heap, 2f, 9f, 4f, 7f);
        assertEquals(4, heap.size());
        assertEquals(9f, heap.element()); // binary max-heap by default
        assertRemovesInOrder(heap, 9f, 7f, 4f, 2f);
    }

    @Test
    public void testFullConstructorMaxAndMin() {
        dHeap max3 = new dHeap(3, 5, true);
        dHeap min3 = new dHeap(3, 5, false);
        addAll(max3, 4f, 8f, 1f);
        addAll(min3, 4f, 8f, 1f);
        assertEquals(8f, max3.element());
        assertEquals(1f, min3.element());
        assertEquals(0, new dHeap(1, 1, true).size());
    }

    @Test
    public void testConstructorInvalidD() {
        assertThrows(IllegalArgumentException.class, () -> new dHeap(0, 10, true));
        assertThrows(IllegalArgumentException.class, () -> new dHeap(-1, 10, false));
        assertThrows(IllegalArgumentException.class, () -> new dHeap(-100, 1, true));
    }

    // ---------- size ----------

    @Test
    public void testInitialSize() {
        assertEquals(0, maxHeap.size());
        assertEquals(0, minHeap.size());
    }

    @Test
    public void testSizeAfterAddAndRemove() {
        addAll(maxHeap, 1f, 2f, 3f);
        assertEquals(3, maxHeap.size());
        maxHeap.remove();
        assertEquals(2, maxHeap.size());
        maxHeap.remove();
        maxHeap.remove();
        assertEquals(0, maxHeap.size());
    }

    // ---------- add / element ----------

    @Test
    public void testAddAndElement() {
        Float value = 2.5f;
        maxHeap.add(value);

        assertEquals(1, maxHeap.size());
        assertEquals(value, maxHeap.element());
    }

    @Test
    public void testAddKeepsRootCorrect() {
        addAll(maxHeap, 3f, 10f, -2f, 7f);
        assertEquals(10f, maxHeap.element());
        addAll(minHeap, 3f, 10f, -2f, 7f);
        assertEquals(-2f, minHeap.element());
        maxHeap.add(100f);
        minHeap.add(-100f);
        assertEquals(100f, maxHeap.element());
        assertEquals(-100f, minHeap.element());
    }

    @Test
    public void testAddNullThrows() {
        assertThrows(NullPointerException.class, () -> maxHeap.add(null));
        assertThrows(NullPointerException.class, () -> minHeap.add(null));
        maxHeap.add(1f);
        assertThrows(NullPointerException.class, () -> maxHeap.add(null));
        assertEquals(1, maxHeap.size());
    }

    @Test
    public void testAddResizes() {
        dHeap heap = new dHeap(2, 1, false);
        for (int i = 50; i > 0; i--) {
            heap.add((float) i);
        }
        assertEquals(50, heap.size());
        assertEquals(1f, heap.element());
        for (int i = 1; i <= 50; i++) {
            assertEquals(Float.valueOf(i), heap.remove());
        }
    }

    @Test
    public void testElementDoesNotRemove() {
        addAll(minHeap, 5f, 2f);
        assertEquals(2f, minHeap.element());
        assertEquals(2f, minHeap.element());
        assertEquals(2, minHeap.size());
    }

    @Test
    public void testElementEmptyThrows() {
        assertThrows(NoSuchElementException.class, () -> maxHeap.element());
        assertThrows(NoSuchElementException.class, () -> minHeap.element());
        maxHeap.add(1f);
        maxHeap.remove();
        assertThrows(NoSuchElementException.class, () -> maxHeap.element());
    }

    // ---------- remove ----------

    @Test
    public void testRemoveMaxHeapOrder() {
        addAll(maxHeap, 25f, 2f, 15f, 30f, 68f, 5f, 59f, 31f, 75f, 70f, 84f, 1f);
        assertRemovesInOrder(maxHeap, 84f, 75f, 70f, 68f, 59f, 31f, 30f, 25f, 15f, 5f, 2f, 1f);
    }

    @Test
    public void testRemoveMinHeapOrder() {
        addAll(minHeap, 4.5f, -1f, 3f, 0f, 9f, 2.25f);
        assertRemovesInOrder(minHeap, -1f, 0f, 2.25f, 3f, 4.5f, 9f);
    }

    @Test
    public void testRemoveDuplicates() {
        addAll(maxHeap, 5f, 5f, 3f, 5f, 3f);
        assertRemovesInOrder(maxHeap, 5f, 5f, 5f, 3f, 3f);
        addAll(minHeap, 7f, 7f, 7f);
        assertRemovesInOrder(minHeap, 7f, 7f, 7f);
    }

    @Test
    public void testRemoveEmptyThrows() {
        assertThrows(NoSuchElementException.class, () -> maxHeap.remove());
        assertThrows(NoSuchElementException.class, () -> minHeap.remove());
        minHeap.add(1f);
        minHeap.remove();
        assertThrows(NoSuchElementException.class, () -> minHeap.remove());
    }

    @Test
    public void testDifferentBranchingFactors() {
        float[] values = {33f, 36f, 38f, 25f, 27f, 79f, 43f, 60f, 65f, 11f, 4f, 65f, 19f, 82f, 14f, 10f};
        float[] descending = {82f, 79f, 65f, 65f, 60f, 43f, 38f, 36f, 33f, 27f, 25f, 19f, 14f, 11f, 10f, 4f};
        for (int d = 1; d <= 5; d++) {
            dHeap max = new dHeap(d, 3, true);
            dHeap min = new dHeap(d, 3, false);
            addAll(max, values);
            addAll(min, values);
            assertRemovesInOrder(max, descending);
            for (int i = descending.length - 1; i >= 0; i--) {
                assertEquals(Float.valueOf(descending[i]), min.remove());
            }
        }
    }

    @Test
    public void testInterleavedAddRemove() {
        dHeap heap = new dHeap(3, 2, true);
        addAll(heap, 78f, 52f, 55f);
        assertEquals(78f, heap.remove());
        heap.add(100f);
        assertEquals(100f, heap.element());
        heap.add(60f);
        assertEquals(100f, heap.remove());
        assertEquals(60f, heap.remove());
        assertEquals(55f, heap.remove());
    }

    // ---------- clear ----------

    @Test
    public void testClear() {
        addAll(maxHeap, 1f, 2f, 3f);
        maxHeap.clear();
        assertEquals(0, maxHeap.size());
        assertThrows(NoSuchElementException.class, () -> maxHeap.element());
        maxHeap.add(4f);
        assertEquals(4f, maxHeap.element());
    }

    @Test
    public void testClearEmptyAndReuse() {
        minHeap.clear();
        assertEquals(0, minHeap.size());
        addAll(minHeap, 9f, 8f);
        minHeap.clear();
        addAll(minHeap, 3f, 1f, 2f);
        assertRemovesInOrder(minHeap, 1f, 2f, 3f);
    }
}

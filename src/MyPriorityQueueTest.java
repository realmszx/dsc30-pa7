/*
 * Name: Rachit Jain
 * PID: A18942551
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for MyPriorityQueue (smallest value at the head).
 */
public class MyPriorityQueueTest {
    private MyPriorityQueue queue;

    @BeforeEach
    public void setUp() {
        queue = new MyPriorityQueue(5);
    }

    // ---------- constructor ----------

    @Test
    public void testConstructor() {
        assertTrue(queue.isEmpty());
        assertNull(queue.peek());
        MyPriorityQueue tiny = new MyPriorityQueue(1);
        assertTrue(tiny.isEmpty());
        assertNull(tiny.poll());
    }

    @Test
    public void testConstructorSmallCapacityGrows() {
        MyPriorityQueue tiny = new MyPriorityQueue(1);
        for (int i = 20; i >= 1; i--) {
            assertTrue(tiny.offer((float) i));
        }
        assertFalse(tiny.isEmpty());
        assertEquals(1f, tiny.peek());
        for (int i = 1; i <= 20; i++) {
            assertEquals(Float.valueOf(i), tiny.poll());
        }
        assertTrue(tiny.isEmpty());
    }

    // ---------- offer ----------

    @Test
    public void testOfferReturnsTrue() {
        assertTrue(queue.offer(3f));
        assertTrue(queue.offer(1f));
        assertTrue(queue.offer(1f));
        assertEquals(1f, queue.peek());
    }

    @Test
    public void testOfferNullThrows() {
        assertThrows(NullPointerException.class, () -> queue.offer(null));
        queue.offer(2f);
        assertThrows(NullPointerException.class, () -> queue.offer(null));
        assertEquals(2f, queue.poll());
        assertTrue(queue.isEmpty());
    }

    // ---------- poll ----------

    @Test
    public void testPollOrder() {
        float[] values = {33f, 36f, 38f, 25f, 27f, 79f, 43f, 60f, 65f, 11f, 4f, 65f};
        for (float v : values) {
            queue.offer(v);
        }
        float[] sorted = {4f, 11f, 25f, 27f, 33f, 36f, 38f, 43f, 60f, 65f, 65f, 79f};
        for (float v : sorted) {
            assertEquals(Float.valueOf(v), queue.poll());
        }
        assertTrue(queue.isEmpty());
    }

    @Test
    public void testPollEmptyReturnsNull() {
        assertNull(queue.poll());
        queue.offer(1.5f);
        assertEquals(1.5f, queue.poll());
        assertNull(queue.poll());
    }

    @Test
    public void testPollNegativesAndDuplicates() {
        queue.offer(-2f);
        queue.offer(0f);
        queue.offer(-2f);
        queue.offer(-7.5f);
        assertEquals(-7.5f, queue.poll());
        assertEquals(-2f, queue.poll());
        assertEquals(-2f, queue.poll());
        assertEquals(0f, queue.poll());
    }

    // ---------- clear ----------

    @Test
    public void testClear() {
        queue.offer(1f);
        queue.offer(2f);
        queue.clear();
        assertTrue(queue.isEmpty());
        assertNull(queue.peek());
        assertNull(queue.poll());
    }

    @Test
    public void testClearThenReuse() {
        queue.clear();
        assertTrue(queue.isEmpty());
        queue.offer(9f);
        queue.offer(4f);
        assertEquals(4f, queue.peek());
    }

    // ---------- peek ----------

    @Test
    public void testPeekDoesNotRemove() {
        queue.offer(8f);
        queue.offer(3f);
        assertEquals(3f, queue.peek());
        assertEquals(3f, queue.peek());
        assertEquals(3f, queue.poll());
        assertEquals(8f, queue.peek());
    }

    @Test
    public void testPeekEmptyReturnsNull() {
        assertNull(queue.peek());
        queue.offer(1f);
        queue.poll();
        assertNull(queue.peek());
        queue.clear();
        assertNull(queue.peek());
    }

    // ---------- isEmpty ----------

    @Test
    public void testIsEmpty() {
        assertTrue(queue.isEmpty());
        queue.offer(5f);
        assertFalse(queue.isEmpty());
        queue.poll();
        assertTrue(queue.isEmpty());
    }
}

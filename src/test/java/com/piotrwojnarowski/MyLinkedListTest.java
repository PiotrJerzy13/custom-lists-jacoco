package com.piotrwojnarowski;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MyLinkedListTest {

    /**
     * Test case for adding elements to the linked list using the add(T t) method.
     */
    @Test
    void testAddSingleElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(42);

        assertEquals(1, list.size());
        assertEquals(42, list.get(0));
    }

    /**
     * Test case for adding multiple elements to the linked list.
     */
    @Test
    void testAddMultipleElements() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        assertEquals(3, list.size());   // clean, no hack
        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
        assertEquals(3, list.get(2));
    }

    /**
     * Test case for adding all elements from a collection to the linked list.
     */
    @Test
    void testAddAll() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addAll(List.of(1, 2, 3));

        assertEquals(3, list.size());
        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
        assertEquals(3, list.get(2));
    }

    /**
     * Test case for adding an element at an invalid index.
     */
    @Test
    void testAddAtNegativeIndex() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(1);

        assertThrows(IndexOutOfBoundsException.class, () -> list.add(-1, 99));
    }

    /**
     * Test case for adding an element at an index greater than the size of the list.
     */
    @Test
    void testAddAtIndexGreaterThanSize() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(1);

        assertThrows(IndexOutOfBoundsException.class, () -> list.add(2, 99));
    }

    /**
     * Test case for adding an element at the head of the list.
     */
    @Test
    void testAddAtHead() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.add("B");
        list.add(0, "A");
        assertEquals(2, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
    }

    /**
     * Test case for adding an element at the tail of the list.
     */
    @Test
    void testAddInMiddle() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(1);
        list.add(3);
        list.add(1, 2);

        assertEquals(3, list.size());
        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
        assertEquals(3, list.get(2));
    }

    /**
     * Test case for removing an element from the linked list.
     */
    @Test
    void testRemoveReducesSize(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.remove(1);

        assertEquals(2, list.size());
    }

    /**
     * Test case for removing an element from the linked list at a specific index.
     */
    @Test
    void testRemoveAtIndex(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        Integer removed = list.remove(1);

        assertEquals(2, removed);
        assertEquals(1, list.get(0));
        assertEquals(3, list.get(1));
        assertEquals(2, list.size());
    }

    /**
     * Test case for removing an element from the linked list at an invalid index.
     */
    @Test
    void testRemoveElementOutOfBounds(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(2));
    }

    /**
     * Test case for removing an element from the linked list at a negative index.
     */
    @Test
    void testRemoveElementNotPositiveIndex(){
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
    }

    /**
     * Test case for removing an element from the linked list at the head.
     */
    @Test
    void remove_middle_triggersLoop_currentNext() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        Integer removed = list.remove(2);

        assertEquals(3, removed);
        assertEquals(3, list.size());
        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
        assertEquals(4, list.get(2));
    }

    /**
     * Test case for removing an element from the linked list at the tail.
     */
    @Test
    void remove_deepMiddle_triggersLoopMultipleTimes() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        Integer removed = list.remove(3);

        assertEquals(4, removed);
        assertEquals(4, list.size());
        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
        assertEquals(3, list.get(2));
        assertEquals(5, list.get(3));
    }

    /**
     * Test case for iterating over the linked list.
     */
    @Test
    void testIteration() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.add("A");
        list.add("B");
        list.add("C");

        java.util.List<String> expected = java.util.List.of("A", "B", "C");

        java.util.List<String> actual = new java.util.ArrayList<>();
        for (String s : list) {
            actual.add(s);
        }
        assertEquals(expected, actual);
    }

    /**
     * Test case for removing an element from the head of the list.
     */
    @Test
    void remove_index0_hits_headBranch() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(1);
        list.add(2);

        Integer removed = list.remove(0); // executes:

        assertEquals(1, removed);
        assertEquals(1, list.size());
        assertEquals(2, list.get(0)); // new head is old second node
    }

    /**
     * Test case for getting an element from the linked list.
     */
    @Test
    void get_onEmptyList_index0_throws() {
        MyLinkedList<String> list = new MyLinkedList<>();
        IndexOutOfBoundsException ex = assertThrows(
                IndexOutOfBoundsException.class,
                () -> list.get(0)
        );
        assertEquals("Index out of bounds", ex.getMessage());
    }

    /**
     * Test case for getting an element from the linked list.
     */
    @Test
    void get_negativeIndex_throws() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.add(123);

        IndexOutOfBoundsException ex = assertThrows(
                IndexOutOfBoundsException.class,
                () -> list.get(-1)
        );
        assertEquals("Index out of bounds", ex.getMessage());
    }
}
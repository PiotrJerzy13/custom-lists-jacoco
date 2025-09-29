package com.piotrwojnarowski;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


class MyArrayListTest {

    /**
     * Test class for the `add` methods in the `MyArrayList` class.
     * The `add` methods of `MyArrayList` allow adding elements to the end
     * of the list, adding elements at specific indices, and adding
     * multiple elements from a collection.
     */

    @Test
    void testAddElementToEnd() {
        MyArrayList<String> list = new MyArrayList<>(2);
        list.add("A");

        assertEquals(1, list.size());
        assertEquals("A", list.get(0));
    }

    /**
     * Test case for adding an element to the end of the list when the list is already full.
     */
    @Test
    void testAddElementToEndOverCapacity() {
        MyArrayList<String> list = new MyArrayList<>(1);
        list.add("A");
        list.add("B");

        assertEquals(2, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
    }

    /**
     * Test case for adding an element at a specific index.
     */
    @Test
    void testAddElementAtSpecificIndex() {
        MyArrayList<String> list = new MyArrayList<>(3);
        list.add("A");
        list.add("C");
        list.add(1, "B");

        assertEquals(3, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
    }

    /**
     * Test case for adding an element at index 0.
     */
    @Test
    void testAddElementAtIndexZero() {
        MyArrayList<String> list = new MyArrayList<>(2);
        list.add("B");
        list.add(0, "A");

        assertEquals(2, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
    }

    /**
     * Test case for adding an element at index 1 when the list is already full.
     */
    @Test
    void testAddElementAtInvalidIndex() {
        MyArrayList<String> list = new MyArrayList<>(2);
        list.add("A");

        Exception exception = assertThrows(IndexOutOfBoundsException.class, () -> list.add(-1, "B"));
        assertEquals("Index out of bounds", exception.getMessage());

        exception = assertThrows(IndexOutOfBoundsException.class, () -> list.add(2, "C"));
        assertEquals("Index out of bounds", exception.getMessage());
    }

    /**
     * Test case for the `MyArrayList` constructor.
     */
    @Test
    void constructor_negativeCapacity_throwsIllegalArgumentException() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new MyArrayList<String>(-1)
        );
        assertEquals("Capacity cannot be negative", ex.getMessage());
    }

    /**
     * Test case for adding multiple elements from a collection to the list.
     */
    @Test
    void testAddAllElementsFromCollection() {
        MyArrayList<String> list = new MyArrayList<>(2);
        list.add("A");

        java.util.List<String> collectionToAdd = java.util.List.of("B", "C"); // JDK collection
        list.addAll(collectionToAdd);

        assertEquals(3, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
    }

    /**
     * Test case for getting an element from the list.
     */
    @Test
    void get_negativeIndex_throwsIndexOutOfBoundsException() {
        MyArrayList<String> list = new MyArrayList<>(2);
        IndexOutOfBoundsException ex = assertThrows(
                IndexOutOfBoundsException.class,
                () -> list.get(-1)
        );
        assertEquals("Index out of bounds", ex.getMessage());
    }

    /**
     * Test case for getting an element from the list.
     */
    @Test
    void get_indexEqualToSize_throwsIndexOutOfBoundsException() {
        MyArrayList<String> list = new MyArrayList<>(2);
        list.add("A"); // size == 1
        IndexOutOfBoundsException ex = assertThrows(
                IndexOutOfBoundsException.class,
                () -> list.get(1) // index == size
        );
        assertEquals("Index out of bounds", ex.getMessage());
    }

    /**
     * Test case for getting an element from the list.
     */
    @Test
    void get_indexGreaterThanSize_throwsIndexOutOfBoundsException() {
        MyArrayList<String> list = new MyArrayList<>(2);
        list.add("A"); // size == 1
        IndexOutOfBoundsException ex = assertThrows(
                IndexOutOfBoundsException.class,
                () -> list.get(2) // index > size
        );
        assertEquals("Index out of bounds", ex.getMessage());
    }

    /**
     * Test case for adding multiple elements from an empty collection to the list.
     */
    @Test
    void testAddAllEmptyCollection() {
        MyArrayList<String> list = new MyArrayList<>(2);
        list.add("A");

        java.util.List<String> empty = java.util.List.of(); // JDK collection
        list.addAll(empty);

        assertEquals(1, list.size());
        assertEquals("A", list.get(0));
    }

    /**
     * Test case for removing an element from the list.
     */
    @Test
    void testRemoveElement() {
        MyArrayList<String> list = new MyArrayList<>(2);
        list.add("A");
        list.add("B");
        list.remove(0);

        assertEquals(1, list.size());
        assertEquals("B", list.get(0));
    }

    /**
     * Test case for removing an element from the list when the list is empty.
     */
    @Test
    void testRemoveElementOutOfBounds() {
        MyArrayList<String> list = new MyArrayList<>(2);
        list.add("A");
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(2));
    }

    /**
     * Test case for iterating over the list.
     */
    @Test
    void testIteration() {
        MyArrayList<String> list = new MyArrayList<>(2);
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
}
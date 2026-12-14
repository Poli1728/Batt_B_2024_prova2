package it.unical.demacs;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlgorithmsTest {

    private Algorithms algorithms;

    @BeforeEach
    void setUp() {
        algorithms = new Algorithms();
    }

    // TEST METODO checkAcronym()

    @Test
    void testCheckAcronymCorrect() {
        assertTrue(algorithms.checkAcronym("INPS",
                "Istituto Nazionale Previdenza Sociale"));
    }

    @Test
    void testCheckAcronymIncorrect() {
        assertFalse(algorithms.checkAcronym("ABC", "Istituto Nazionale Previdenza"));
    }

    @Test
    void testCheckAcronymDifferentLength() {
        assertFalse(algorithms.checkAcronym("ONU", "Organizzazione Nazioni Unite Italiane"));
    }

    @Test
    void testCheckAcronymWithLowercase() {
        assertTrue(algorithms.checkAcronym("fbi",
                "Federal Bureau Investigation"));
    }

    @Test
    void testCheckAcronymWithHyphen() {
        assertTrue(algorithms.checkAcronym("FBI",
                "Federal-Bureau-Investigation"));
    }

    @Test
    void testCheckAcronymWithNullAcronym() {
        assertThrows(IllegalArgumentException.class,
                () -> algorithms.checkAcronym(null, "Federal Bureau Investigation"));
    }

    @Test
    void testCheckAcronymWithNullPhrase() {
        assertThrows(IllegalArgumentException.class,
                () -> algorithms.checkAcronym("FBI", null));
    }

    // TEST METODO sort()

    @Test
    void testSortUnorderedArray() {
        int[] array = {5, 2, 8, 1, 3};

        algorithms.sort(array);

        assertArrayEquals(new int[]{1, 2, 3, 5, 8}, array);
    }

    @Test
    void testSortOrderedArray() {
        int[] array = {1, 2, 3, 4, 5};

        algorithms.sort(array);

        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, array);
    }

    @Test
    void testSortArrayWithDuplicates() {
        int[] array = {4, 2, 4, 1, 2};

        algorithms.sort(array);

        assertArrayEquals(new int[]{1, 2, 2, 4, 4}, array);
    }

    @Test
    void testSortArrayWithNegativeNumbers() {
        int[] array = {3, -1, 5, -4, 0};

        algorithms.sort(array);

        assertArrayEquals(new int[]{-4, -1, 0, 3, 5}, array);
    }

    @Test
    void testSortEmptyArray() {
        int[] array = {};

        algorithms.sort(array);

        assertArrayEquals(new int[]{}, array);
    }

    @Test
    void testSortSingleElementArray() {
        int[] array = {7};

        algorithms.sort(array);

        assertArrayEquals(new int[]{7}, array);
    }

    @Test
    void testSortWithNullArray() {
        assertThrows(IllegalArgumentException.class,
                () -> algorithms.sort(null));
    }
}
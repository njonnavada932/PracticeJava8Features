package com.question.practice;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

class BeginnerLevelTest {

    BeginnerLevel beginnerLevel = new BeginnerLevel();

    @Test
    void testGetEvenNumbers() {

        List<Integer> input = Arrays.asList(1,2,3,4,5,6);

        List<Integer> result = beginnerLevel.getEvenNumbers(input);

        assertEquals(Arrays.asList(2,4,6), result);
    }

    @Test
    void testGetOddNumbers() {

        List<Integer> input = Arrays.asList(1,2,3,4,5,6);

        List<Integer> result = beginnerLevel.getOddNumbers(input);

        assertEquals(Arrays.asList(1,3,5), result);
    }

    @Test
    void testGetSquares() {

        List<Integer> input = Arrays.asList(1,2,3);

        List<Integer> result = beginnerLevel.getSquares(input);

        assertEquals(Arrays.asList(1,4,9), result);
    }

    @Test
    void testConvertToUpperCase() {

        List<String> input = Arrays.asList("java", "python");

        List<String> result = beginnerLevel.convertToUpperCase(input);

        assertEquals(Arrays.asList("JAVA", "PYTHON"), result);
    }

    @Test
    void testGetStringLengths() {

        List<String> input = Arrays.asList("java", "python");

        List<Integer> result = beginnerLevel.getStringLengths(input);

        assertEquals(Arrays.asList(4,6), result);
    }

    @Test
    void testGetDistinctElements() {

        List<Integer> input = Arrays.asList(1,1,2,2,3);

        List<Integer> result = beginnerLevel.getDistinctElements(input);

        assertEquals(Arrays.asList(1,2,3), result);
    }

    @Test
    void testSortAscending() {

        List<Integer> input = Arrays.asList(5,2,1,4);

        List<Integer> result = beginnerLevel.sortAscending(input);

        assertEquals(Arrays.asList(1,2,4,5), result);
    }

    @Test
    void testSortDescending() {

        List<Integer> input = Arrays.asList(5,2,1,4);

        List<Integer> result = beginnerLevel.sortDescending(input);

        assertEquals(Arrays.asList(5,4,2,1), result);
    }

    @Test
    void testCountEvenNumbers() {

        List<Integer> input = Arrays.asList(1,2,3,4,6);

        long result = beginnerLevel.countEvenNumbers(input);

        assertEquals(3, result);
    }

    @Test
    void testGetSum() {

        List<Integer> input = Arrays.asList(1,2,3,4);

        int result = beginnerLevel.getSum(input);

        assertEquals(10, result);
    }
}
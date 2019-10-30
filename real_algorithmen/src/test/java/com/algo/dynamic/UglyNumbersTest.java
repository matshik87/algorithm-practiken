package com.algo.dynamic;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class UglyNumbersTest {
    @Test
    public void simpleIsUglyNumberReturnsTrueOn300() {
        //Given
        final int value = 300;
        //When
        boolean result = UglyNumbers.isUglySimple(value);
        //Then

        assertThat(result).isTrue();
    }
    @Test
    public void simpleIsUglyNumberReturnsFalseOn303() {
        //Given
        final int value = 303;
        //When
        boolean result = UglyNumbers.isUglySimple(value);
        //Then

        assertThat(result).isFalse();
    }

    @Test
    public void findNthUglyNumberFor150Returns5832() {
        //Given
        int value = 150;
        final int expectedResult = 5832;
        //When
        final int result = UglyNumbers.findNthUglyNumber(value);
        //Then
        assertThat(result).isEqualTo(expectedResult);
    }

    @Test
    public void findNthUglyDynamicFor150Returns5832() {
        //Given
        int value = 150;
        final int expectedResult = 5832;
        //When
        final int result = UglyNumbers.findNthUglyDynamic(value);
        //Then
        assertThat(result).isEqualTo(expectedResult);
    }
}
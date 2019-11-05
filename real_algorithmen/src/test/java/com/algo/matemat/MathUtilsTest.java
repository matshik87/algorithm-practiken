package com.algo.matemat;

import org.junit.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class MathUtilsTest {
    @Test
    public void lcmOf15And20MustBe60() {
        //given
        final int i = 15;
        final int j = 20;
        final int expected = 60;
        //when
        final int result = MathUtils.lowestComonMultiplier(i,j);
        //then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    public void gcdOf15And20Is5() {
        //given
        final int i = 15;
        final int j = 20;
        final int expected = 5;
        //when
        final int result = MathUtils.greatestCommonDivider(i,j);
        //then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    public void lcmFromArrayShouldBeCorrect() {
        //given
        int[] vals = {2, 7, 3, 9, 4};
        int expectedResult = 252;
        //when
        final int result = MathUtils.lcm(vals);
        //then

        assertThat(result).isEqualTo(expectedResult);
    }
}
package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class SimpleTests {

    // Вариант первый - написать вручную тестовый метод
    @Test
    public void testTwoLessThanThree(){
        int a = 2;
        int b = 3;
        Assertions.assertTrue(a<b, "Число " + a + " больше, чем число " + b); // проверка на правдивость выражения a<b
    }

    // Вариант второй - нажать Alt + Insert, выбрать Test Method
    @Test
    @DisplayName("Math calc result 2+3=5")
    void noads() {
        int a = 3;
        int b = 2;
        int sum = a + b;
        Assertions.assertEquals(5, sum);
    }
}

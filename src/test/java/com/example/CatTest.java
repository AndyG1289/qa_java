package com.example;

import org.junit.Test;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class CatTest {

    @Test
    public void getFoodReturnsMeat() throws Exception {
        Feline feline = mock(Feline.class);
        when(feline.eatMeat())
                .thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Cat cat = new Cat(feline);
        List<String> food = cat.getFood();

        assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
    }

    @Test
    public void catShouldMeow() {
        Feline feline = new Feline();
        Cat cat = new Cat(feline);

        assertEquals("Мяу", cat.getSound());
    }
}

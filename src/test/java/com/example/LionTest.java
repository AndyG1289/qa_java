package com.example;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class LionTest {

    @Test
    public void maleLionHasMane() throws Exception {
        Feline feline = mock(Feline.class);

        Lion lion = new Lion("Самец", feline);

        assertTrue(lion.doesHaveMane());
    }

    @Test
    public void femaleLionDoesNotHaveMane() throws Exception {
        Feline feline = mock(Feline.class);

        Lion lion = new Lion("Самка", feline);

        assertFalse(lion.doesHaveMane());
    }

    @Test
    public void incorrectSexThrowsException() {
        Feline feline = mock(Feline.class);

        Exception exception = assertThrows(
                Exception.class,
                () -> new Lion("Кот", feline)
        );

        assertEquals(
                "Используйте допустимые значения пола животного - самец или самка",
                exception.getMessage()
        );
    }

    @Test
    public void getKittensReturnsFelineKittens() throws Exception {
        Feline feline = mock(Feline.class);
        when(feline.getKittens()).thenReturn(2);

        Lion lion = new Lion("Самец", feline);

        int kittens = lion.getKittens();

        assertEquals(2, kittens);
        verify(feline).getKittens();
    }

    @Test
    public void getFoodReturnsPredatorFood() throws Exception {
        Feline feline = mock(Feline.class);
        when(feline.eatMeat())
                .thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion("Самец", feline);

        List<String> food = lion.getFood();

        assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
        verify(feline).eatMeat();
    }
}
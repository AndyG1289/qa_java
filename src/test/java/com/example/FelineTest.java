package com.example;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class FelineTest {

    @Test
    public void eatMeatReturnsCorrectFood() throws Exception {
        Feline feline = new Feline();

        List<String> food = feline.eatMeat();

        List<String> expected = List.of("Животные", "Птицы", "Рыба");
        assertEquals(expected, food);
    }

    @Test
    public void getFamilyReturnsFelineFamily() {
        Feline feline = new Feline();

        String family = feline.getFamily();

        assertEquals("Кошачьи", family);
    }

    @Test
    public void getKittensReturnsDefaultValue() {
        Feline feline = new Feline();

        int kittens = feline.getKittens();

        assertEquals(1, kittens);
    }
}

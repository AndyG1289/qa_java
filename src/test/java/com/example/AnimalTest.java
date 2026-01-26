package com.example;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class AnimalTest {

    @Test
    public void getFoodForHerbivoreReturnsPlants() throws Exception {
        Animal animal = new Animal();

        List<String> food = animal.getFood("Травоядное");

        assertEquals(List.of("Трава", "Различные растения"), food);
    }

    @Test
    public void getFoodForPredatorReturnsMeat() throws Exception {
        Animal animal = new Animal();

        List<String> food = animal.getFood("Хищник");

        assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
    }

    @Test
    public void getFoodForUnknownAnimalThrowsException() {
        Animal animal = new Animal();

        Exception exception = assertThrows(
                Exception.class,
                () -> animal.getFood("Робот")
        );

        assertEquals(
                "Неизвестный вид животного, используйте значение Травоядное или Хищник",
                exception.getMessage()
        );
    }

    @Test
    public void getFamilyReturnsFamilies() {
        Animal animal = new Animal();

        String family = animal.getFamily();

        assertEquals(
                "Существует несколько семейств: заячьи, беличьи, мышиные, кошачьи, псовые, медвежьи, куньи",
                family
        );
    }
}

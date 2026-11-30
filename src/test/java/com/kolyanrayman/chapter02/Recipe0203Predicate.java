package com.kolyanrayman.chapter02;

import org.junit.Before;
import org.junit.Test;
import org.junit.experimental.runners.Enclosed;
import org.junit.runner.RunWith;

import java.util.Arrays;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.Assert.assertEquals;

@RunWith(Enclosed.class)
public class Recipe0203Predicate {

    public static class ImplementPredicate {

        /**
         * Константы для типичных случаев
         */
        public static final Predicate<String> LENGTH_FIVE = s -> s.length() == 5;
        public static final Predicate<String> START_WITH_S = s -> s.startsWith("S");

        private ImplementPredicate demo = this;
        private String[] names;

        @Before
        public void setUp() {
            names = Stream.of("Mal", "Wash", "Kaylee", "Inara", "Zoe", "Jayne", "Simon", "River", "Shepherd Book")
                    .sorted()
                    .toArray(String[]::new);
        }

        @Test
        public void getNamesOfLength5() throws Exception {
            assertEquals("Inara, Jayne, River, Simon",
                    demo.getNamesOfLength(5, names));
        }

        @Test
        public void getNamesStartWithS() throws Exception {
            assertEquals("Shepherd Book, Simon",
                    demo.getNamesStartWith("S", names));
        }

        @Test
        public void getNamesSatisfyingCondition() throws Exception {
            assertEquals("Inara, Jayne, River, Simon",
                    demo.getNamesSatisfyingCondition(s -> s.length() == 5, names));
            assertEquals("Shepherd Book, Simon",
                    demo.getNamesSatisfyingCondition(s -> s.startsWith("S"), names));
            assertEquals("Inara, Jayne, River, Simon",
                    demo.getNamesSatisfyingCondition(LENGTH_FIVE, names));
            assertEquals("Shepherd Book, Simon",
                    demo.getNamesSatisfyingCondition(START_WITH_S, names));
        }

        @Test
        public void composedPredicate() throws Exception {
            assertEquals("Simon",
                    demo.getNamesSatisfyingCondition(LENGTH_FIVE.and(START_WITH_S), names)); //Композиция
            assertEquals("Inara, Jayne, River, Shepherd Book, Simon",
                    demo.getNamesSatisfyingCondition(
                            LENGTH_FIVE.or(START_WITH_S), names
                    )); //Композиция
            assertEquals("Kaylee, Mal, Shepherd Book, Wash, Zoe",
                    demo.getNamesSatisfyingCondition(
                            LENGTH_FIVE.negate(), names
                    )); //Отрицание
        }



        public String getNamesSatisfyingCondition(
                Predicate<String> condition, String... names) {
            System.out.println("_____________Нахождение строк, удовлетворяющих произвольному предикату_____________");
            return Arrays.stream(names)
                    .filter(condition)
                    .collect(Collectors.joining(", "));
        }


        public String getNamesOfLength(int length, String... names) {
            System.out.println("_____________Нахождение строк заданной длины_____________");
            return Arrays.stream(names)
                    .filter(s -> s.length() == length)
                    .collect(Collectors.joining(", "));
        }

        public String getNamesStartWith(String s, String... names) {
            System.out.println("_____________Нахождение строк с заданным префиксом_____________");
            return Arrays.stream(names)
                    .filter(name -> name.startsWith(s))
                    .collect(Collectors.joining(", ")); // Предикат для поиска строк с заданным префиксом
        }


    }

}

package com.kolyanrayman.chapter02;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.DoubleSupplier;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class Recipe0202Supplier {

    public static void main(String[] args) {
        System.out.println("_____________Использование Math.random() в качестве Supplier_____________");
        Logger logger = Logger.getLogger("...");

        DoubleSupplier randomSupplier = new DoubleSupplier() {
            @Override
            public double getAsDouble() {
                return Math.random();
            }
        }; // Реализация с помощью анонимного внутреннего класса

        randomSupplier = () -> Math.random(); // Лямбда выражение
        randomSupplier = Math::random; // Ссылка на метод
        logger.info(Double.toString(randomSupplier.getAsDouble()));

        System.out.println("_____________Поиск имени коллекции_____________");

        List<String> names = Arrays.asList("Mal", "Wash", "Kaylee", "Inara", "Zoe", "Jayne", "Simon", "River", "Shepherd Book");

        Optional<String> first = names.stream()
                .filter(name -> name.startsWith("K"))
                .findFirst();

        System.out.println(first);
        System.out.println(first.orElse("None"));

        System.out.println(first.orElse(String.format("Ничего не найдено в %s",
                names.stream().collect(Collectors.joining(", "))))); // Коллекция с запятой-разделителем строится, даже если имя не найдено

        System.out.println(first.orElseGet(() ->
                String.format("Ничего не найдено в %s",
                        names.stream().collect(Collectors.joining(", "))))); // Коллекция с запятой-разделителем строится, только когда Optional пусто

    }


}

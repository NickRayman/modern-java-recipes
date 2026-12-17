package com.kolyanrayman.chapter02;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Recipe0204Function {


    public static void main(String[] args) {

        System.out.println("_____________Отображение строки на ее длину_____________");

        List<String> names = Arrays.asList("Mal", "Wash", "Kaylee", "Kaylee", "Inara", "Zoe", "Jayne", "Simon", "River", "Shepherd Book");

        List<Integer> nameLengths = names.stream()
                .map(new Function<String, Integer>() {
                    @Override
                    public Integer apply(String s) {
                        return s.length();
                    }
                })
                .collect(Collectors.toList()); // Анонимный класс

        nameLengths = names.stream()
                .map(s -> s.length())
                .collect(Collectors.toList()); // Лямбда-выражение

        nameLengths = names.stream()
                .map(String::length)
                .collect(Collectors.toList()); // Ссылка на метод

        System.out.printf("nameLengths = %s%n", nameLengths);


    }
}

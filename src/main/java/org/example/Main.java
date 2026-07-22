package org.example;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Test oggetto = new Test();
//        Test oggetto2 = new Test();


        // metodi astratti
//        oggetto.saluta();
//        oggetto.welcome();

        // default e static implementati


//        oggetto.counter++;
//        System.out.println(oggetto.counter);
//
//
//        oggetto2.counter++;
//        System.out.println(oggetto2.counter);

//        Test.countMore();

        InterfaceF interfaccia = s -> {
            s = "Pippo Baudo";
            return s;
        };

        List<String> studenti = List.of("Antonio", "Luca", "Mario");



        // studenti = studenti.stream().filter(s -> s.length() >= 5).toList();

//        studenti = studenti.stream().filter(s -> {
//            boolean condizione = s.length() >= 5;
//            return  condizione;
//        } ).toList();

        System.out.println(studenti);

        studenti = studenti.stream()
                .filter(s -> s.length() >= 5)
                .sorted(Comparator.reverseOrder())
                .map(s -> s.toUpperCase())
                .toList();

        System.out.println(studenti);

//        for (String s : studenti){
//            System.out.println(s);
//        }

        // lambda
       // studenti.forEach(s -> System.out.println(s));

        // Method Reference
        studenti.forEach(System.out::println);




        HashMap<Integer, String> mappaNomi = new HashMap<>();


    }
}
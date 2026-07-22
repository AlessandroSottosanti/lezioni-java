package org.example;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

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

//        InterfaceF interfaccia = s -> {
//            s = "Pippo Baudo";
//            return s;
//        };
//
//        List<String> studenti = List.of("Antonio", "Luca", "Mario");
//


        // studenti = studenti.stream().filter(s -> s.length() >= 5).toList();

//        studenti = studenti.stream().filter(s -> {
//            boolean condizione = s.length() >= 5;
//            return  condizione;
//        } ).toList();

//        System.out.println(studenti);
//
//        studenti = studenti.stream()
//                .filter(s -> s.length() >= 5)
//                .sorted(Comparator.reverseOrder())
//                .map(s -> s.toUpperCase())
//                .toList();
//
//        System.out.println(studenti);

//        for (String s : studenti){
//            System.out.println(s);
//        }

        // lambda
       // studenti.forEach(s -> System.out.println(s));

        // Method Reference
//        studenti.forEach(System.out::println);
//
//        System.out.println();



//        HashMap<Integer, String> mappaNomi = new HashMap<>();

       // for (String s : mappaNomi.values()){}

//        mappaNomi.put(1, "mario");
//        mappaNomi.put(2, "gino");
//
//        for (Map.Entry<Integer, String> entry : mappaNomi.entrySet()){
//            Integer key = entry.getKey();
//            String value = entry.getValue();
//
//            System.out.println("key: " + key + ", value: " + value);
//        }



        boolean isFinished = false;
        Student student;
        Utils utils = new Utils();
        StudentRepository repository = new StudentRepository();

        repository.initialize();

        do {
            switch (utils.menu()){
                case 0:
                    isFinished = true;
                    break;
                case 1:
                    student = new Student();
                    utils.setStudent(student);
                    repository.insertStudent(student);
                    break;
                case 2:
                    utils.printAll(repository.getRepo());
                    break;
                case 3:
                    HashMap<Integer, Student> rep = repository.getRepo();

                    rep = rep.entrySet().stream()
                            .sorted( (s1, s2) ->
                                    {
                                        String cognome1 = s1.getValue().getCognome();
                                        String cognome2 = s2.getValue().getCognome();
                                        return cognome1.compareTo(cognome2);
                                    })
                            .collect(Collectors.toMap(
                                    e -> e.getKey(),
                                    e -> e.getValue(),
                                    (v1, v2) -> v1,
                                    LinkedHashMap::new
                            ));
                    utils.printAll(rep);
                    break;

                case 4:
                    HashMap<Integer, Student> rep1 = repository.getRepo();

                    rep1 = rep1.entrySet().stream()
                            .sorted( (s1, s2) ->
                            {
                                LocalDate date1 = s1.getValue().getDateOfBirth();
                                LocalDate date2 = s2.getValue().getDateOfBirth();
                                return date1.compareTo(date2);
                            })
                            .collect(Collectors.toMap(
                                    e -> e.getKey(),
                                    e -> e.getValue(),
                                    (v1, v2) -> v1,
                                    LinkedHashMap::new
                            ));
                    utils.printAll(rep1);
                    break;

                case 5:
                    HashMap<Integer, Student> rep2 = repository.getRepo();

                    rep2 = rep2.entrySet().stream()
                            //TODO: ordina per voto da più grande a più piccolo
                            .sorted( (s1, s2) ->
                            {
                                Float avg1 = s1.getValue().getAvgVoto();
                                Float avg2 = s2.getValue().getAvgVoto();
                                return avg2.compareTo(avg1);
                            })
                            .collect(Collectors.toMap(
                                    e -> e.getKey(),
                                    e -> e.getValue(),
                                    (v1, v2) -> v1,
                                    LinkedHashMap::new
                            ));
                    utils.printAll(rep2);
                    break;

                default :
                    System.out.println("Scelta non valida");
            }
        }
        while (!isFinished);




    }
}
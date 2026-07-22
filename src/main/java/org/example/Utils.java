package org.example;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Utils {
    Scanner sc = new Scanner(System.in);

    public int menu() {
        System.out.println("1 per Inserire");
        System.out.println("2 per stampare tutto");
        System.out.println("3 per ordinare per cognome");
        System.out.println("4 Ordina per anno di nascita");
        System.out.println("5 Ordina per media voto");
        System.out.println("6 Ordina per media voto maggiore o uguale a 25, età maggiore di 26 anni e ordinati per cognome ");
        System.out.println("0 per Annullare");

        return Integer.parseInt(sc.nextLine());
    }

    public String setValue(String value){
        System.out.println(value);
        return sc.nextLine();
    }

    public LocalDate setDate(String value){
        System.out.println(value);
        return LocalDate.parse(sc.nextLine());
    }

    public void setStudent(Student student){
        student.setNome(setValue("Inserire il nome"));
        student.setCognome(setValue("Inserire cognome"));
        student.setCf(setValue("Inserire Codice Fiscale"));
        student.setDateOfBirth(setDate("Inserire Data di nascita"));
        student.setAvgVoto(Float.valueOf(setValue("aggiungere voto medio")));
    }

    public void printAll(HashMap<Integer, Student> map){
        for (Map.Entry<Integer, Student> entry : map.entrySet()){
            Integer key = entry.getKey();
            Student value = entry.getValue();

            System.out.println("key: " + key + ", value: " + value);
        }
    }

}

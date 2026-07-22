package org.example;

import java.time.LocalDate;

public class Student {
    private String nome;
    private String cognome;
    private String cf;
    private Float avgVoto;
    private LocalDate dateOfBirth;

    public Student(String nome, String cognome, String cf, Float avgVoto, LocalDate dateOfBirth) {
        this.nome = nome;
        this.cognome = cognome;
        this.cf = cf;
        this.avgVoto = avgVoto;
        this.dateOfBirth = dateOfBirth;
    }

    public Student() {}

    public String getNome(){
        return this.nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getCognome(){
        return this.cognome;
    }

    public void setCognome(String cognome){
        this.cognome = cognome;
    }

    public String getCf(){
        return this.cf;
    }

    public void setCf(String cf){
        this.cf = cf;
    }

    public Float getAvgVoto() {
        return this.avgVoto;
    }

    public LocalDate getDateOfBirth() {
        return this.dateOfBirth;
    }

    public void setAvgVoto(Float avgVoto) {
        this.avgVoto = avgVoto;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    @Override
    public String toString() {
        return "Student{" +
                "nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", cf='" + cf + '\'' +
                ", avgVoto=" + avgVoto +
                ", dateOfBirth=" + dateOfBirth +
                '}';
    }
}

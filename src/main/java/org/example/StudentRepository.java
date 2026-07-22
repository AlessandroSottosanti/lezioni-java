package org.example;

import java.time.LocalDate;
import java.util.HashMap;

public class StudentRepository {
    private HashMap<Integer, Student> repo = new HashMap<>();
    private static Integer key = 0;

    public StudentRepository() {
    }

    public StudentRepository(HashMap<Integer, Student> repo) {
        setRepo(repo);
    }


    public HashMap<Integer, Student> getRepo() {
        return this.repo;
    }

    public void setRepo(HashMap<Integer, Student> repo) {
        this.repo = repo;
    }

    public void insertStudent(Student student){
        this.repo.put(++key, student);
    }

    public void initialize(){
        repo.put(++key, new Student("Mario", "Tartaro", "sfajnksajfio32435", 29.5f, LocalDate.of(2000, 12, 24)));
        repo.put(++key, new Student("Marco", "Lo Bianco", "SAUJLFjsa30-3t345r", 26.7f, LocalDate.of(2005, 8, 30)));
        repo.put(++key, new Student("Piero", "Di Blasi", "GLFNOEDSSDfsifaf34", 18.0f, LocalDate.of(1998, 7, 24)));
        repo.put(++key, new Student("Abacchio", "Alba", "OPJIDBFIP$#%32453", 21.0f, LocalDate.of(2000, 9, 12)));
        repo.put(++key, new Student("Franco", "Lo Bianco", "SAUJLFjsa30-3t345r", 30.7f, LocalDate.of(1995, 2, 24)));
        repo.put(++key, new Student("Gino", "Di Blasi", "GLFNOEDSSDfsifaf34", 28.0f, LocalDate.of(1996, 3, 2)));
        repo.put(++key, new Student("Peppe", "Alba", "OPJIDBFIP$#%32453", 27.0f, LocalDate.of(2005, 5, 20)));
    }
}

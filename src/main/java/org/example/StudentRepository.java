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
        repo.put(++key, new Student("Mario", "Tartaro", "sfajnksajfio32435", 22.5f, LocalDate.of(2000, 12, 24)));
        repo.put(++key, new Student("Marco", "Lo Bianco", "SAUJLFjsa30-3t345r", 26.7f, LocalDate.of(1994, 12, 24)));
        repo.put(++key, new Student("Piero", "Di Blasi", "GLFNOEDSSDfsifaf34", 18.0f, LocalDate.of(1998, 12, 24)));
        repo.put(++key, new Student("Abacchio", "Alba", "OPJIDBFIP$#%32453", 21.0f, LocalDate.of(2005, 12, 24)));
    }
}

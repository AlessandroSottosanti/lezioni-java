package org.example;

public class Test implements InterfaceA{

    public static int counter = 0;

    public Test(){}

    @Override
    public void saluta() {
        System.out.println("Ciao!");
    }

    @Override
    public void welcome() {
        System.out.println("Benvenuto!");
    }

    public static void countMore(){
        counter++;
        System.out.println("Counter: " + counter);
    }


}

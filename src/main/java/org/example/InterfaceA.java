package org.example;


public interface InterfaceA {
    String proprieta = "";

    public void saluta();

    public void welcome();

    public default void implementato(){
        System.out.println("Metodo default implementato!");
    }

    public static void implementatos(){
        System.out.println("Metodo default Statico!");
    }
}

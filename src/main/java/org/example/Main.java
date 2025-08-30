package org.example;

public class Main {
    public static void main(String[] args) {
        Persona persona1 = new Persona();
        Persona persona2 = new Persona("nacho",22);

        persona1.setNombre("juanchi");
        persona2.setEdad(80);


        System.out.println(persona2);
        System.out.println(persona1);




    }
}
package org.example;

import org.example.animals.*;
import org.example.figures.*;

public class Main {
    public static void main(String[] args) {

        // ---- ANIMALS ----
        Animal dog = new Dog("Rex");
        Animal cat = new Cat("Mosh");
        Animal duck = new Duck("Donald");

        dog.sound();
        cat.sound();
        duck.sound();

        System.out.println("\n---- FIGURES ----");

        GeometricFigure triangle = new Triangle(3,4,5);
        GeometricFigure rectangle = new Rectangle(4,6);
        GeometricFigure trapezium = new Trapezium(5,7,4);

        System.out.println("Triangle area: " + triangle.area());
        System.out.println("Rectangle area: " + rectangle.area());
        System.out.println("Trapezium area: " + trapezium.area());
    }
}

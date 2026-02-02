package org.example.figures;

public class Trapezium extends GeometricFigure {

    private double sideA;
    private double sideB;
    private double height;

    public Trapezium(double sideA, double sideB, double height) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.height = height;
    }

    @Override
    public double area() {
        return (sideA + sideB) / 2 * height;
    }

    @Override
    public double perimeter() {
        return 2 * (sideA + sideB); // soddalashtirilgan variant
    }
}



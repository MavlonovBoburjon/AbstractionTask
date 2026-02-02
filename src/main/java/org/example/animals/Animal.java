package org.example.animals;

public abstract class Animal {
    private String name;   // Encapsulation

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {   // getter
        return name;
    }

    public void setName(String name) { // setter
        this.name = name;
    }

    public abstract void sound(); // Abstraction
}


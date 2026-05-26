package ua.khpi.oop.lab14.model;
public class Customer {
    private final String id;
    private final String name;
    public Customer(String id, String name) { this.id = id; this.name = name; }
    public String getName() { return name; }
    @Override public String toString() { return name; }
}
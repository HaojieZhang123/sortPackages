package org.exercise.java.parcels;

public abstract class Package {

    private String id;
    private double weight;
    private Destination destination;

    public Package(String id, double weight, Destination destination) {
        this.id = id;
        this.weight = weight;
        this.destination = destination;
    }

    public Package(String id, double weight, String city, String address) {
        this.destination = new Destination(city, address);
        this.id = id;
        this.weight = weight;
    }

    public String getId() {
        return id;
    }

    public double getWeight() {
        return weight;
    }

    public Destination getDestination() {
        return destination;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setDestination(Destination destination) {
        this.destination = destination;
    }

    @Override
    public String toString() {
        return "id:" + id + '\n' +
                "weight:" + weight + '\n' +
                destination + '\n';
    }

}

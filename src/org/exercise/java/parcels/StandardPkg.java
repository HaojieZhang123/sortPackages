package org.exercise.java.parcels;

public class StandardPkg extends Package {

    private double cost;

    public StandardPkg(String id, double weight, Destination destination) {
        super(id, weight, destination);
        this.cost = weight;
    }

    public StandardPkg(String id, double weight, String city, String address) {
        super(id, weight, city, address);
        this.cost = weight;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "Standard Package:\n" +
                super.toString() +
                "shipping cost:" + cost + '\n';
    }

}

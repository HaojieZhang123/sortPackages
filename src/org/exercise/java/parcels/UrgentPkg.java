package org.exercise.java.parcels;

public class UrgentPkg extends Package {
    private double cost;

    public UrgentPkg(String id, double weight, Destination destination) {
        super(id, weight, destination);
        this.cost = weight * 2;
    }

    public UrgentPkg(String id, double weight, String city, String address) {
        super(id, weight, city, address);
        this.cost = weight * 2;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "Urgent Package:\n" +
                super.toString() +
                "shipping cost:" + cost + '\n';
    }

}

package org.exercise.java.parcels;

public class FragilePkg extends Package {
    private double cost;

    public FragilePkg(String id, double weight, String city, String address) {
        super(id, weight, city, address);
        this.cost = (weight * 1.5) + 5.0;
    }

    public FragilePkg(String id, double weight, Destination destination) {
        super(id, weight, destination);
        this.cost = (weight * 1.5) + 5.0;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "Fragile Package:\n" +
                super.toString() +
                "shipping cost:" + cost + '\n';
    }

}

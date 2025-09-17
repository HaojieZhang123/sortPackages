package org.exercise.java;

import org.exercise.java.parcels.Package;

public class Bin {
    private String name;
    private Package[] packages;
    private int count;

    public Bin(String name, int capacity) {
        this.name = name;
        this.packages = new Package[capacity];
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public Package[] getPackages() {
        return packages;
    }

    public int getCount() {
        return count;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPackages(Package[] packages) {
        this.packages = packages;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public boolean addPackage(Package pkg) {
        if (count < packages.length) {
            packages[count] = pkg;
            count++;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        String result = "Bin Name: " + name + "\n\nPackages:\n";
        for (int i = 0; i < count; i++) {
            result += packages[i].toString() + "\n";
        }
        return result;
    }

}

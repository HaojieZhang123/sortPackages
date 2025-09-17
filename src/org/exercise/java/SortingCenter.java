package org.exercise.java;

import org.exercise.java.parcels.Package;

public class SortingCenter {

    private Package[] packages;
    private Bin[] bins;
    private int packageCount;
    private int binCount;

    public SortingCenter(int packageCapacity, int binCapacity) {
        this.packages = new Package[packageCapacity];
        this.bins = new Bin[binCapacity];
        this.packageCount = 0;
        this.binCount = 0;
    }

    public Package[] getPackages() {
        return packages;
    }

    public Bin[] getBins() {
        return bins;
    }

    public int getPackageCount() {
        return packageCount;
    }

    public int getBinCount() {
        return binCount;
    }

    public void setPackages(Package[] packages) {
        this.packages = packages;
    }

    public void setBins(Bin[] bins) {
        this.bins = bins;
    }

    public void setPackageCount(int packageCount) {
        this.packageCount = packageCount;
    }

    public void setBinCount(int binCount) {
        this.binCount = binCount;
    }

    public boolean addPackage(Package pkg) {
        if (packageCount < packages.length) {
            packages[packageCount] = pkg;
            packageCount++;
            return true;
        }
        return false;
    }

    public boolean addBin(Bin bin) {
        if (binCount < bins.length) {
            bins[binCount] = bin;
            binCount++;
            return true;
        }
        return false;
    }

    public void printBins() {
        for (int i = 0; i < binCount; i++) {
            // System.out.println("Bin: " + bins[i].getName());
            System.out.println(bins[i]);
        }
    }

    public void sortPackages() {
        for (int i = 0; i < packageCount; i++) {
            for (int j = 0; j < binCount; j++) {
                if (bins[j].getName().equals(packages[i].getDestination().getCity())) {
                    bins[j].addPackage(packages[i]);
                    packages[i] = null; // Mark package as sorted
                    break;
                }
            }
        }
    }

}

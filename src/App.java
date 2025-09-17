import org.exercise.java.parcels.Destination;
import org.exercise.java.parcels.FragilePkg;
import org.exercise.java.parcels.StandardPkg;
import org.exercise.java.parcels.UrgentPkg;

import org.exercise.java.Bin;
import org.exercise.java.SortingCenter;

public class App {
    public static void main(String[] args) throws Exception {
        Destination dest1 = new Destination("New York", "123 Main St");
        Destination dest2 = new Destination("Los Angeles", "456 Elm St");
        Destination dest3 = new Destination("Chicago", "789 Oak St");

        StandardPkg pkg1 = new StandardPkg("ABC123", 2.5, dest1);
        FragilePkg pkg2 = new FragilePkg("DEF456", 3.0, dest2);
        UrgentPkg pkg3 = new UrgentPkg("GHI789", 1.5, dest3);
        StandardPkg pkg4 = new StandardPkg("JKL012", 4.0, dest1);
        StandardPkg pkg5 = new StandardPkg("MNO345", 2.0, dest2);
        StandardPkg pkg6 = new StandardPkg("PQR678", 3.5, dest3);

        Bin bin1 = new Bin("New York", 5);
        Bin bin2 = new Bin("Los Angeles", 5);
        Bin bin3 = new Bin("Chicago", 5);

        SortingCenter sortingCenter = new SortingCenter(10, 10);
        sortingCenter.addBin(bin1);
        sortingCenter.addBin(bin2);
        sortingCenter.addBin(bin3);
        sortingCenter.addPackage(pkg1);
        sortingCenter.addPackage(pkg2);
        sortingCenter.addPackage(pkg3);
        sortingCenter.addPackage(pkg4);
        sortingCenter.addPackage(pkg5);
        sortingCenter.addPackage(pkg6);

        sortingCenter.printBins();

        System.out.println("-------------------------------");
        System.out.println("Sorting packages...\n");

        sortingCenter.sortPackages();
        sortingCenter.printBins();
    }
}

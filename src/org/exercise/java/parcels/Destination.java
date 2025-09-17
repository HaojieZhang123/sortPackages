package org.exercise.java.parcels;

public class Destination {
    private String city;
    private String address;

    public Destination(String city, String address) {
        this.city = city;
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public String getAddress() {
        return address;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Destination: \n" +
                "city=" + city + '\n' +
                "address=" + address;
    }

}

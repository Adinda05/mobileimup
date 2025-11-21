package com.example.mobileimup;

public class DisposalLocation {
    public String name;
    public String address;
    public double lat;
    public double lng;

    public DisposalLocation(String name, String address, double lat, double lng) {
        this.name = name;
        this.address = address;
        this.lat = lat;
        this.lng = lng;
    }
}

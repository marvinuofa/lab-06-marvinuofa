package com.example.listycity;

/**
 * This class represents a city
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    public City(String city, String province){
        this.city = city;
        this.province = province;

    }
    public String getCityName() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }

    public String getProvinceName() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    /**
     *
     * @param o the object to be compared.
     * @return
     */
    @Override
    public int compareTo(City o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }
}

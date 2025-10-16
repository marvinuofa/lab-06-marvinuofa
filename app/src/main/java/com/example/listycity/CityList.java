package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This class holds the city type object in a list
 */
public class CityList {
    private List<City>cities=  new ArrayList <>();

    /**
     * This method adds a City object to the cities list
     * @param city
     *          This is a city object we want to add to the list
     * @throws IllegalArgumentException if the city is already in list
     *
     */
    public void add(City city){
        if(cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     *      Return the sorted list
     */
    public List<City> getCities(){
        List<City> list  = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This returns whether or not city belongs in the list
     * @param city
     *      This is the city we want to check belongs in the list
     */
    public boolean hasCity(City city){
        for(City c: cities){
            if(c.equals(city)){
                return true;
            }
        }
        return false;
    }

    /**
     * This deletes a City if the city is in the list
     * @param city
     *          This is the city to be deleted from the list
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("City not found: " + city.getCityName());
        }
        cities.remove(city);
    }

    /**
     * This returns how many cities are in the list
     * @return
     */
    public int countCities(){
        return cities.size();
    }
}

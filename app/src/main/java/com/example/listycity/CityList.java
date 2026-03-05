package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Maintains an ordered collection of unique City objects.
 */
public class CityList {

    private final List<City> cityCollection = new ArrayList<>();

    /**
     * Returns how many cities are stored in the list.
     * @return number of cities
     */
    public int countCities() {
        return cityCollection.size();
    }

    /**
     * Inserts a city into the collection.
     * Duplicate cities are not allowed.
     * @param newCity the city to insert
     * @throws IllegalArgumentException if the city already exists
     */
    public void add(City newCity) {
        if (cityCollection.contains(newCity)) {
            throw new IllegalArgumentException("Duplicate city: already in the list");
        }
        cityCollection.add(newCity);
    }

    /**
     * Removes a city from the collection.
     * @param target the city to remove
     * @throws IllegalArgumentException if the city is not present
     */
    public void delete(City target) {
        if (!cityCollection.contains(target)) {
            throw new IllegalArgumentException("Cannot delete: city not found");
        }
        cityCollection.remove(target);
    }

    /**
     * Checks whether a given city is already in the collection.
     * @param target the city to look for
     * @return true if found, false otherwise
     */
    public boolean hasCity(City target) {
        return cityCollection.contains(target);
    }

    /**
     * Returns a sorted copy of all cities, ordered alphabetically by name.
     * @return sorted list of cities
     */
    public List<City> getCities() {
        List<City> sorted = cityCollection;
        Collections.sort(sorted);
        return sorted;
    }
}

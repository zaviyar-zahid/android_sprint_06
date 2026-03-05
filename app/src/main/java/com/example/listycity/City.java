package com.example.listycity;

import java.util.Objects;

/**
 * Represents a city along with the province it belongs to.
 * Implements Comparable so that cities can be sorted alphabetically by name.
 */
public class City implements Comparable<Object> {

    private String cityName;
    private String provinceName;

    /**
     * Constructs a City with the given name and province.
     * @param cityName    name of the city
     * @param provinceName name of the province
     */
    City(String cityName, String provinceName) {
        this.cityName = cityName;
        this.provinceName = provinceName;
    }

    /**
     * Returns the name of this city.
     * @return city name
     */
    String getCityName() {
        return cityName;
    }

    /**
     * Returns the province this city is located in.
     * @return province name
     */
    String getProvinceName() {
        return provinceName;
    }

    /**
     * Compares this city to another city alphabetically by name.
     * @param other the object to compare against
     * @return a negative, zero, or positive integer
     */
    @Override
    public int compareTo(Object other) {
        City otherCity = (City) other;
        return this.cityName.compareTo(otherCity.getCityName());
    }

    /**
     * Two cities are considered equal if they share the same name and province.
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        City that = (City) other;
        return cityName.equals(that.cityName) && provinceName.equals(that.provinceName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cityName, provinceName);
    }
}


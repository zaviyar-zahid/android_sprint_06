package com.example.listycity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class CityListTest {

    /**
     * Helper that builds a CityList pre-loaded with one sample city.
     */
    private CityList createSampleList() {
        CityList list = new CityList();
        list.add(sampleCity());
        return list;
    }

    /**
     * Helper that returns a reusable sample City.
     */
    private City sampleCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testCountCitiesOnEmptyAndNonEmptyList() {
        CityList list = new CityList();
        assertEquals(0, list.countCities());

        list.add(sampleCity());
        assertEquals(1, list.countCities());
    }

    @Test
    void testAddSingleCity() {
        CityList list = createSampleList();
        assertEquals(1, list.getCities().size());

        City regina = new City("Regina", "Saskatchewan");
        list.add(regina);

        assertEquals(2, list.getCities().size());
        assertTrue(list.getCities().contains(regina));
    }

    @Test
    void testAddDuplicateThrowsException() {
        CityList list = createSampleList();
        City duplicate = new City("Yellowknife", "Northwest Territories");
        list.add(duplicate);

        assertThrows(IllegalArgumentException.class, () -> list.add(duplicate));
    }

    @Test
    void testGetCitiesReturnsSortedOrder() {
        CityList list = createSampleList();
        // The only city should match our sample
        assertEquals(0, sampleCity().compareTo(list.getCities().get(0)));

        // "Charlottetown" comes before "Edmonton" alphabetically
        City charlottetown = new City("Charlottetown", "Prince Edward Island");
        list.add(charlottetown);

        assertEquals(0, charlottetown.compareTo(list.getCities().get(0)));
        assertEquals(0, sampleCity().compareTo(list.getCities().get(1)));
    }

    @Test
    void testHasCityReturnsTrueWhenPresent() {
        CityList list = new CityList();
        City yellowknife = new City("Yellowknife", "NWT");
        list.add(yellowknife);

        assertTrue(list.hasCity(yellowknife));
    }

    @Test
    void testHasCityReturnsFalseWhenAbsent() {
        CityList list = new CityList();
        City yellowknife = new City("Yellowknife", "NWT");
        list.add(yellowknife);

        City vancouver = new City("Vancouver", "BC");
        assertFalse(list.hasCity(vancouver));
    }

    @Test
    void testDeleteRemovesCitySuccessfully() {
        CityList list = createSampleList();
        City regina = new City("Regina", "Saskatchewan");
        list.add(regina);

        assertEquals(2, list.countCities());
        list.delete(regina);
        assertEquals(1, list.countCities());
        assertFalse(list.hasCity(regina));
    }

    @Test
    void testDeleteNonExistentCityThrowsException() {
        CityList list = createSampleList();
        City tokyo = new City("Tokyo", "Japan");

        assertThrows(IllegalArgumentException.class, () -> list.delete(tokyo));
    }
}

package com.example.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CityListTest {

    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    // ---- original 3 tests from the lab PDF ----
    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> cityList.add(city));
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        // first item equals mockCity when sorted
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);

        // Now sorted order should be: Charlottetown, Edmonton
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    // ---- new tests for participation exercise ----
    @Test
    void testHasCity() {
        CityList cityList = new CityList();
        City edm = new City("Edmonton", "Alberta");
        cityList.add(edm);

        assertTrue(cityList.hasCity(edm)); // same instance present

        City cal = new City("Calgary", "Alberta");
        assertFalse(cityList.hasCity(cal)); // different instance, equals not overridden
    }

    @Test
    void testDelete() {
        CityList cityList = new CityList();
        City regina = new City("Regina", "Saskatchewan");
        cityList.add(regina);

        cityList.delete(regina);
        assertFalse(cityList.getCities().contains(regina));
        assertEquals(0, cityList.countCities());
    }

    @Test
    void testDeleteException() {
        CityList cityList = new CityList();
        City yn = new City("Yellowknife", "Northwest Territories");
        assertThrows(IllegalArgumentException.class, () -> cityList.delete(yn));
    }

    @Test
    void testCountCities() {
        CityList cityList = new CityList();
        assertEquals(0, cityList.countCities());

        City a = new City("Charlottetown", "Prince Edward Island");
        City b = new City("Edmonton", "Alberta");
        cityList.add(a);
        cityList.add(b);
        assertEquals(2, cityList.countCities());
    }
}

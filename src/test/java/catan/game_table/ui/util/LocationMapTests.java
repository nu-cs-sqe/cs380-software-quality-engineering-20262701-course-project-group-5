package catan.game_table.ui.util;

import catan.game_table.domain.board.Location;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class LocationMapTests {

    @Test
    public void CreateLocationMap_GivenEmptyMap_ExpectEmptyLocationMap() {

        Map<String, Location> locations = new HashMap<>();

        LocationMap locationMap = LocationMap.createLocationMap(locations);

        assertTrue(locationMap.getAllIDs().isEmpty());
        assertTrue(locationMap.getAllLocations().isEmpty());

        assertNotSame(locationMap.getAllIDs(), locationMap.getAllIDs());
        assertNotSame(locationMap.getAllLocations(), locationMap.getAllLocations());

    }

    @Test
    public void CreateLocationMap_GivenSize1Map_ExpectSize1LocationMap() {

        Location location1 = EasyMock.createMock(Location.class);
        String ID1 = "MyLocation";

        Map<String, Location> locations = new HashMap<>();
        locations.put(ID1, location1);

        LocationMap locationMap = LocationMap.createLocationMap(locations);

        int expectedSize = 1;

        assertEquals(expectedSize, locationMap.getAllIDs().size());
        assertEquals(expectedSize, locationMap.getAllLocations().size());

        assertNotSame(locationMap.getAllIDs(), locationMap.getAllIDs());
        assertNotSame(locationMap.getAllLocations(), locationMap.getAllLocations());

    }

    @Test
    public void CreateLocationMap_GivenSize2Map_ExpectSize2LocationMap() {

        Location location1 = EasyMock.createMock(Location.class);
        Location location2 = EasyMock.createMock(Location.class);
        String ID1 = "MyLocation";
        String ID2 = "YourLocation";

        Map<String, Location> locations = new HashMap<>();
        locations.put(ID1, location1);
        locations.put(ID2, location2);

        LocationMap locationMap = LocationMap.createLocationMap(locations);

        int expectedSize = 2;

        assertEquals(expectedSize, locationMap.getAllIDs().size());
        assertEquals(expectedSize, locationMap.getAllLocations().size());

        assertNotSame(locationMap.getAllIDs(), locationMap.getAllIDs());
        assertNotSame(locationMap.getAllLocations(), locationMap.getAllLocations());

    }

    @Test
    public void CreateLocationMap_GivenMapWithDuplicateValues_ExpectIllegalArgumentException() {

        Location location1 = EasyMock.createMock(Location.class);
        String ID1 = "MyLocation";
        String ID2 = "YourLocation";

        Map<String, Location> locations = new HashMap<>();
        locations.put(ID1, location1);
        locations.put(ID2, location1);

        assertThrows(IllegalArgumentException.class, () -> LocationMap.createLocationMap(locations));

    }

    @Test
    public void GetLocationFromID_GivenValidID_ExpectMappedLocation() {

        Location location1 = EasyMock.createMock(Location.class);
        String ID1 = "MyLocation";

        Map<String, Location> locations = new HashMap<>();
        locations.put(ID1, location1);

        LocationMap locationMap = LocationMap.createLocationMap(locations);

        Location expectedLocation = location1;
        Location actualLocation = locationMap.getLocationFromID(ID1);

        assertEquals(expectedLocation, actualLocation);

    }

    @Test
    public void GetLocationFromID_GivenInvalidID_ExpectNoSuchElementException() {

        Map<String, Location> locations = new HashMap<>();

        LocationMap locationMap = LocationMap.createLocationMap(locations);

        assertThrows(NoSuchElementException.class, () -> locationMap.getLocationFromID("Fake ID"));

    }

    @Test
    public void GetLocationFromID_GivenValidID_AndBiggerMap_ExpectMappedLocation() {

        Location location1 = EasyMock.createMock(Location.class);
        Location location2 = EasyMock.createMock(Location.class);
        String ID1 = "MyLocation";
        String ID2 = "YourLocation";

        Map<String, Location> locations = new HashMap<>();
        locations.put(ID1, location1);
        locations.put(ID2, location2);

        LocationMap locationMap = LocationMap.createLocationMap(locations);

        Location expectedLocation = location1;
        Location actualLocation = locationMap.getLocationFromID(ID1);

        assertEquals(expectedLocation, actualLocation);

    }

    @Test
    public void GetIDFromLocation_GivenValidLocation_ExpectMappedID() {

        Location location1 = EasyMock.createMock(Location.class);
        String ID1 = "MyLocation";

        Map<String, Location> locations = new HashMap<>();
        locations.put(ID1, location1);

        LocationMap locationMap = LocationMap.createLocationMap(locations);

        String expectedID = ID1;
        String actualID = locationMap.getIDFromLocation(location1);

        assertEquals(expectedID, actualID);

    }

    @Test
    public void GetIDFromLocation_GivenInvalidLocation_ExpectNoSuchElementException() {

        Location fakeLocation = EasyMock.createMock(Location.class);

        Map<String, Location> locations = new HashMap<>();

        LocationMap locationMap = LocationMap.createLocationMap(locations);

        assertThrows(NoSuchElementException.class, () -> locationMap.getIDFromLocation(fakeLocation));

    }

    @Test
    public void GetIDFromLocation_GivenValidLocation_AndBiggerMap_ExpectMappedID() {

        Location location1 = EasyMock.createMock(Location.class);
        Location location2 = EasyMock.createMock(Location.class);
        String ID1 = "MyLocation";
        String ID2 = "YourLocation";

        Map<String, Location> locations = new HashMap<>();
        locations.put(ID1, location1);
        locations.put(ID2, location2);

        LocationMap locationMap = LocationMap.createLocationMap(locations);

        String expectedID = ID1;
        String actualID = locationMap.getIDFromLocation(location1);

        assertEquals(expectedID, actualID);

    }

    @Test
    public void GetAllIDs_ExpectMutableSetCopy() {

        Location location1 = EasyMock.createMock(Location.class);
        Location location2 = EasyMock.createMock(Location.class);
        String ID1 = "MyLocation";
        String ID2 = "YourLocation";

        Map<String, Location> locations = new HashMap<>();
        locations.put(ID1, location1);
        locations.put(ID2, location2);

        LocationMap locationMap = LocationMap.createLocationMap(locations);

        Set<String> originalIDSet = locations.keySet();
        Set<String> resultIDSet = locationMap.getAllIDs();

        assertEquals(originalIDSet, resultIDSet);
        assertDoesNotThrow(() -> resultIDSet.add(""));

        Set<String> resultIDSet2 = locationMap.getAllIDs();
        assertNotSame(resultIDSet, resultIDSet2);

    }

    @Test
    public void GetAllLocations_ExpectMutableSetCopy() {

        Location location1 = EasyMock.createMock(Location.class);
        Location location2 = EasyMock.createMock(Location.class);
        String ID1 = "MyLocation";
        String ID2 = "YourLocation";
        Location fakeLocation = EasyMock.createMock(Location.class);

        Map<String, Location> locations = new HashMap<>();
        locations.put(ID1, location1);
        locations.put(ID2, location2);

        LocationMap locationMap = LocationMap.createLocationMap(locations);

        Set<Location> originalLocationSet = new HashSet<>(locations.values());
        Set<Location> resultLocationSet = locationMap.getAllLocations();

        assertEquals(originalLocationSet, resultLocationSet);
        assertDoesNotThrow(() -> resultLocationSet.add(fakeLocation));

        Set<Location> resultLocationSet2 = locationMap.getAllLocations();
        assertNotSame(resultLocationSet, resultLocationSet2);

    }

}

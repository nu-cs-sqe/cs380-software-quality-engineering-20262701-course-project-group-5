package catan.game_table.ui.util;

import catan.game_table.domain.board.Location;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LocationMapTests {

    @Test
    public void GetLocationFromID_GivenValidID_ExpectMappedLocation() {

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

}

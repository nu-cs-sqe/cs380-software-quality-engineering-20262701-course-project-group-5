package catan.game_table.ui.util;

import catan.game_table.domain.board.Location;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public class LocationMap {

    private final Map<String, Location> IDsToLocations;

    private LocationMap(Map<String, Location> locations) {
        this.IDsToLocations = new HashMap<>();
        IDsToLocations.putAll(locations);
    }

    public static LocationMap createLocationMap(Map<String, Location> locations) {
        return new LocationMap(locations);
    }

    public String getIDFromLocation(Location location) {
        return null;
    }

    public Location getLocationFromID(String ID) {
        if (!IDsToLocations.containsKey(ID)) {
            throw new NoSuchElementException();
        }
        return IDsToLocations.get(ID);
    }

}

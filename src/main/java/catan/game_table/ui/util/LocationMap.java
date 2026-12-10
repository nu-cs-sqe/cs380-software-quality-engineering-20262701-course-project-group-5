package catan.game_table.ui.util;

import catan.game_table.domain.board.Location;

import java.util.*;

public class LocationMap {

    private final Map<String, Location> IDsToLocations;
    private final Map<Location, String> locationsToIDs;

    private LocationMap(Map<String, Location> locations) {
        this.IDsToLocations = new HashMap<>();
        this.locationsToIDs = new HashMap<>();
        IDsToLocations.putAll(locations);
        locations.forEach((ID, location) -> locationsToIDs.put(location, ID));
    }

    public static LocationMap createLocationMap(Map<String, Location> locations) {

        Set<Location> locationSet = new HashSet<>(locations.values());
        if (locationSet.size() != locations.size()) {
            throw new IllegalArgumentException();
        }

        return new LocationMap(locations);

    }

    public String getIDFromLocation(Location location) {
        if (!locationsToIDs.containsKey(location)) {
            throw new NoSuchElementException();
        }
        return locationsToIDs.get(location);
    }

    public Location getLocationFromID(String ID) {
        if (!IDsToLocations.containsKey(ID)) {
            throw new NoSuchElementException();
        }
        return IDsToLocations.get(ID);
    }

    public Set<String> getAllIDs() {
        return new HashSet<>(IDsToLocations.keySet());
    }

    public Set<Location> getAllLocations() {
        return new HashSet<>(locationsToIDs.keySet());
    }

}

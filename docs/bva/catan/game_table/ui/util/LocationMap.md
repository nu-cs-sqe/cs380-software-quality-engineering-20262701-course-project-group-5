# Class LocationMap

Classpath: catan.game_table.ui.util.LocationMap

## `public class LocationMap`

Class for holding a bidirectional mapping between `Location` objects and the `String` identifiers used by `View` classes
in UI implementation.

### `public static LocationMap createLocationMap(Map<String, Location> locations)`

Constructs a `LocationMap` with a one-to-one correspondence between each `String` and `Location` in `locations`.

Throws `IllegalArgumentException` if `locations` has duplicate values.

### `public Location getLocationFromID(String ID)`

Returns the stored `Location` corresponding to `ID`.

Throws `NoSuchElementException` if no mapping exists for `ID`.

### `public String getIDFromLocation(Location location)`

Returns the stored `String` corresponding to `location`.

Throws `NoSuchElementException` if no mapping exists for `location`.

### `public Set<String> getAllIDs()`

Returns a mutable copy of the full set of identifiers stored in this instance.

### `public Set<Location> getAllLocations()`

Returns a mutable copy of the full set of locations stored in this instance.

## Boundary-Value Analysis

### Test: `public static LocationMap createLocationMap(Map<String, Location> locations)`

Note: Requires implementations of `getAllIDs` and `getAllLocations`.

|             | Input                                            | Expected output                                                                                                  | Implemented?       |
|-------------|--------------------------------------------------|------------------------------------------------------------------------------------------------------------------|--------------------|
| Test Case 1 | `locations` is empty                             | A `LocationMap` is returned. `getAllIDs` and `getAllLocations` return copies of empty sets.                      | :white_check_mark: |
| Test Case 2 | `locations` is a proper one-to-one map of size 1 | A `LocationMap` is returned. `getAllIDs` and `getAllLocations` return copies of the original key and value sets. | :white_check_mark: |
| Test Case 3 | `locations` is a proper one-to-one map of size 2 | A `LocationMap` is returned. `getAllIDs` and `getAllLocations` return copies of the original key and value sets. | :white_check_mark: |
| Test Case 4 | `locations` has a duplicate value                | `IllegalArgumentException`                                                                                       | :x:                |

### Test: `public Location getLocationFromID(String ID)`

|             | Input                                                        | Expected output          | Implemented?       |
|-------------|--------------------------------------------------------------|--------------------------|--------------------|
| Test Case 1 | `ID` is mapped to some `Location` X                          | X is returned            | :white_check_mark: |
| Test Case 2 | `ID` is not mapped to anything                               | `NoSuchElementException` | :white_check_mark: |
| Test Case 3 | `ID` is mapped to some `Location` X, other map entries exist | X is returned            | :white_check_mark: |

### Test: `public String getIDFromLocation(Location location)`

|             | Input                                                            | Expected output          | Implemented?       |
|-------------|------------------------------------------------------------------|--------------------------|--------------------|
| Test Case 1 | `Location` is mapped to some `String` Y                          | Y is returned            | :white_check_mark: |
| Test Case 2 | `Location` is not mapped to anything                             | `NoSuchElementException` | :white_check_mark: |
| Test Case 3 | `Location` is mapped to some `String` Y, other map entries exist | Y is returned            | :white_check_mark: |

### Test: `public Set<String> getAllIDs()`

|             | Input                                                    | Expected output                                                                   | Implemented?       |
|-------------|----------------------------------------------------------|-----------------------------------------------------------------------------------|--------------------|
| Test Case 1 | This `LocationMap` is initialized with some set of IDs X | A mutable `Set `copy of X is returned; adding an element is a supported operation | :white_check_mark: |

### Test: `public Set<Location> getAllLocations()`

|             | Input                                                          | Expected output                                                                   | Implemented?       |
|-------------|----------------------------------------------------------------|-----------------------------------------------------------------------------------|--------------------|
| Test Case 1 | This `LocationMap` is initialized with some set of locations Y | A mutable `Set `copy of Y is returned; adding an element is a supported operation | :white_check_mark: |
package parking_lot.repository.entry;

import parking_lot.domain.entry.Floor;

import java.util.*;

public class FloorRepository {

    /*
        Maps to store floors and floorNumberToId
            - we know we are need to mimic the database flow repository is actually connecting to DB in real app.
            - here we are using maps to do that to handle relationships

            - floors map have the ID and Floor here ID acts like the primary Key in Database and Floor Object has all the details about particular ID floor
            - floorsNumberToId map is used for faster lookups.
     */
    private Map<UUID,Floor> floors = new HashMap<>();
    private Map<Integer,UUID> floorNumberToId = new HashMap<>();

    /*
        Why we return the floor object is when in the original db connection the api returns what we added into the db.
    */

    // This is  similar to insert into floors table
    public Floor save(Floor floor){
        floors.put(floor.getId(),floor);
        floorNumberToId.put(floor.getFloorNumber(),floor.getId());
        return floor;
    }

    /*
        Optional is primarily intended for use as a method return type where there is a clear need to represent "no result,"
        and where using null is likely to cause errors.
        A variable whose type is Optional should never itself be null; it should always point to an Optional instance
        ofNullable() - Returns an Optional describing the given value, if non-null, otherwise returns an empty Optional
    */

    // This is similar to select query with id
    public Optional<Floor> findById(UUID floorId){
        return Optional.ofNullable(floors.get(floorId));
    }

    // This is similar to select query with floorNumber
    public Optional<Floor> findByFloorNumber(int floorNumber){
        UUID floorId = floorNumberToId.get(floorNumber);
        return floorId != null ? Optional.ofNullable(floors.get(floorId)) : Optional.empty();
    }

    // This is similar to select query with *
    public List<Floor> findAll(){
        return new ArrayList<>(floors.values());
    }

    // Just checking whether it is existing or not
    public boolean existsByNumber(int floorNumber){
        return floorNumberToId.containsKey(floorNumber);
    }
}

package hotelservice.service;

import java.util.List;

import hotelservice.entity.Hotel;

public interface HotelService {

    // create

    Hotel create(Hotel hotel);

    // getby id

    Hotel getById(String id);

    // getAll

    List<Hotel> getAll();

    // delete by id

    void delete(String id);

    // update
    Hotel updateHotel(String id, Hotel hotel);
}

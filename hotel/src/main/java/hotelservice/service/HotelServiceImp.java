package hotelservice.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import hotelservice.entity.Hotel;
import hotelservice.exception.ResourseNotFoundException;
import hotelservice.repository.HotelRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HotelServiceImp implements HotelService {

    private final HotelRepository hotelRepository;

    @Override
    public Hotel create(Hotel hotel) {

        hotel.setId(null);
        return hotelRepository.save(hotel);

    }

    @Override
    public List<Hotel> getAll() {
        return hotelRepository.findAll();

    }

    @Override
    public Hotel getById(String id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new ResourseNotFoundException("Hotel with given id is not found!"));
    }

    @Override
    public Hotel updateHotel(String id, Hotel hotel) {

        Hotel existingHotel = getById(id);

        existingHotel.setName(hotel.getName());
        existingHotel.setLocation(hotel.getLocation());
        existingHotel.setAbout(hotel.getAbout());

        return hotelRepository.save(existingHotel);

    }

    // Delted by id;
    @Override
    public ResponseEntity<String> delete(String id) {
        if (!hotelRepository.existsById(id)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Hotel_Not Found with this id");
        }
        hotelRepository.deleteById(id);
        return ResponseEntity.ok("Hotel Deleted Successfully");

    }

}

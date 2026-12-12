package hotelservice.service;

import java.util.List;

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
    public void delete(String id) {
        hotelRepository.deleteById(id);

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

}

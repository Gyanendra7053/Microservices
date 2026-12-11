package hotelservice.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import hotelservice.entity.Hotel;
import hotelservice.exception.ResourceoNotFoundException;
import hotelservice.repository.HotelRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HotelServiceImp implements HotelService {

    private final HotelRepository hotelRepository;

    @Override
    public Hotel create(Hotel hotel) {

        String hotelId = UUID.randomUUID().toString();
        hotel.setId(hotelId);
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
                .orElseThrow(() -> new ResourceoNotFoundException("Hotel with given id is not found!"));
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

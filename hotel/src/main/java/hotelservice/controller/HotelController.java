package hotelservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hotelservice.entity.Hotel;
import hotelservice.service.HotelServiceImp;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelController {

    private final HotelServiceImp hotelServiceImp;

    @PostMapping
    public Hotel createHotel(@RequestBody Hotel hotel) {
        return hotelServiceImp.create(hotel);
    }

    // get All hotel

    @GetMapping
    List<Hotel> getALlHotels() {
        return hotelServiceImp.getAll();

    }

    // get by id

    @GetMapping("/{id}")
    public Hotel getHotelById(@PathVariable String id) {
        return hotelServiceImp.getById(id);

    }

    // delete Hotel

    @DeleteMapping("/{id}")
    public void deleteHotel(@PathVariable String id) {
        hotelServiceImp.delete(id);
    }

    // update Hotel;

    @PutMapping("/{id}")
    public Hotel updateHotel(@RequestBody Hotel hotel, @PathVariable String id) {

        Hotel updateHotel = hotelServiceImp.updateHotel(id, hotel);

        return updateHotel;

    }
}

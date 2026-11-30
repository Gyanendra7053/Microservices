package hotelservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import hotelservice.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, String> {

}

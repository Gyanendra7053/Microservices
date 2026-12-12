package ratingservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import ratingservice.entity.Rating;
import ratingservice.repository.RatingRepository;

@RequiredArgsConstructor
@Service
public class RatingServiceImp implements RatingService {

    private final RatingRepository ratingRepository;

    @Override
    public Rating createRating(Rating rating) {
        return ratingRepository.save(rating);
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {
        return ratingRepository.findByUserId(userId);
    }

    @Override
    public List<Rating> getRatingByHotelIdl(String hotelId) {
        return ratingRepository.findByHotelId(hotelId);
    }

@Override
   public  List<Rating> getAllRatings()
    {
        return ratingRepository.findAll();
    }
}

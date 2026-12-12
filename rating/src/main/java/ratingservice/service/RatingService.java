package ratingservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import ratingservice.entity.Rating;

@Service

public interface RatingService {

    // create rating

    Rating createRating(Rating rating);

    // get rating

    List<Rating> getRatingByUserId(String userId);

    // get all rating by hotelId

    List<Rating> getRatingByHotelIdl(String hotelId);

    // GetAll Ratings
    List<Rating> getAllRatings();

}

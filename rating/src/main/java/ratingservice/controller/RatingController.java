package ratingservice.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import ratingservice.entity.Rating;
import ratingservice.service.RatingServiceImp;

@RestController
@RequestMapping("/ratings")
@RequiredArgsConstructor

public class RatingController {

    private final RatingServiceImp ratingServiceImp;

    @PostMapping
    public ResponseEntity<Rating> create(@RequestBody Rating rating) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ratingServiceImp.createRating(rating));

    }

    // getAll rating

    @GetMapping
    public ResponseEntity <List<Rating>> getAllRating(){
        return ResponseEntity.ok(ratingServiceImp.getAllRatings());
        
    }

    // get by hotelID;

    @GetMapping("hotels/{hotelId}")
    public ResponseEntity<List<Rating>> getRatingByHotelId(String hotelId){
        return ResponseEntity.ok(ratingServiceImp.getRatingByHotelIdl(hotelId));
    }

    

    // get rating by user id;
    @GetMapping("users/{userId}")
    public ResponseEntity<List<Rating>> getRatingByUserId(String userId){
        return ResponseEntity.ok(ratingServiceImp.getRatingByUserId(userId));
    }

}

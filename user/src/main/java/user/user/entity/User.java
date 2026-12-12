package user.user.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity 
@Data 
@Table (name="user")
public class User {

    @Id 
    private String userId;

    private String name;
    private String email;
    private String about;

    private List<Rating> rating;



}

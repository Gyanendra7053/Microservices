package user.user.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="userService")
public class User {

    @Id 
    private String userId;

    private String name;
    private String email;
    private String about;



}

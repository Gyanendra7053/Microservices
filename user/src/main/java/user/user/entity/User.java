package user.user.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;

@Entity
@Data
@Table(name = "user")
public class User {

    @Id
    private String userId;

    private String name;
    private String email;
    private String about;
    @Transient
    private List<Rating> rating = new ArrayList<>();

}

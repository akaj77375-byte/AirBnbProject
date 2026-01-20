package java20.entity;

import jakarta.persistence.*;
import java20.enums.HouseType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Entity
@Table(name = "houses")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)

public class House {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    HouseType houseType;
    BigDecimal price;
    Double rating;
    String description;
    int room;
    Boolean furniture;
    @OneToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    Address address;
    @ManyToOne(cascade = {CascadeType.DETACH, CascadeType.MERGE, CascadeType.REFRESH},fetch = FetchType.EAGER,optional = false)
    Owner owner;
}

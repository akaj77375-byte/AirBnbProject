package java20.entity;

import jakarta.persistence.*;
import java20.enums.FamilyStatus;
import java20.enums.Gender;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "customers")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String firstname;
    String lastname;
    @Column(unique = true)
    String email;
    LocalDate dateOfBirth;
    @Enumerated(EnumType.STRING)
            @Column(name = "gender")
    Gender gender;
    String nationality;
    FamilyStatus familyStatus;
    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    List<RentInfo>rentInfos;


}
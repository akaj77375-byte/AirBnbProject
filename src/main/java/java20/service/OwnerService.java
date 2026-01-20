package java20.service;

import java20.entity.House;
import java20.entity.Owner;

import java.util.List;

public interface OwnerService {
    String saveOwner(Owner owner);


    String saveOwnerWithHouse(Owner owner, House house);


    String assignOwnerToAgency(Long ownerId, Long agencyId);


    String deleteOwner(Long ownerId);

    List<Owner> getOwnersByAgency(Long agencyId);

    List<Object[]> getOwnerNamesAndAges();
}

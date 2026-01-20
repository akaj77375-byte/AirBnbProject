package java20.service;

import java20.entity.House;

import java.time.LocalDate;
import java.util.List;

public interface HouseService {
    String saveHouse(House house, Long ownerId);

    House getById(Long id);

    List<House> getAll();

    String deleteHouse(Long houseId);

    List<House> getHousesByRegion(String region);

    List<House> getHousesByAgency(Long agencyId);

    List<House> getHousesByOwner(Long ownerId);

    List<House> getHousesByCheckInBetween(LocalDate start, LocalDate end);
}

package java20.dao;

import java20.entity.House;

import java.time.LocalDate;
import java.util.List;

public interface HouseDao {

    // CREATE
    // House түзүлгөндө бир Owner-ге тиешелүү болуп түзүлөт
    String saveHouse(House house, Long ownerId);

    // READ
    House getById(Long id);

    List<House> getAll();

    // DELETE (логика менен)
    String deleteHouse(Long houseId);

    // QUERIES
    // Бир региондогу бардык үйлөр
    List<House> getHousesByRegion(String region);

    // Бир агентствого тиешелүү бардык үйлөр
    List<House> getHousesByAgency(Long agencyId);

    // Бир owner-ге тиешелүү бардык үйлөр
    List<House> getHousesByOwner(Long ownerId);

    // Эки датанын ортосунда checkIn болгон бардык үйлөр
    List<House> getHousesByCheckInBetween(LocalDate start, LocalDate end);
}

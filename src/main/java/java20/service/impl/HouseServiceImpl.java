package java20.service.impl;

import java20.dao.HouseDao;
import java20.dao.daoImpl.HouseDaoImpl;
import java20.entity.House;
import java20.service.HouseService;

import java.time.LocalDate;
import java.util.List;

public class HouseServiceImpl implements HouseService {
    HouseDao houseDao=new HouseDaoImpl();
    @Override
    public String saveHouse(House house, Long ownerId) {
        return houseDao.saveHouse(house,ownerId);
    }

    @Override
    public House getById(Long id) {
        return houseDao.getById(id);
    }

    @Override
    public List<House> getAll() {
        return houseDao.getAll();
    }

    @Override
    public String deleteHouse(Long houseId) {
        return houseDao.deleteHouse(houseId);
    }

    @Override
    public List<House> getHousesByRegion(String region) {
        return houseDao.getHousesByRegion(region);
    }

    @Override
    public List<House> getHousesByAgency(Long agencyId) {
        return houseDao.getHousesByAgency(agencyId);
    }

    @Override
    public List<House> getHousesByOwner(Long ownerId) {
        return List.of();
    }

    @Override
    public List<House> getHousesByCheckInBetween(LocalDate start, LocalDate end) {
        return List.of();
    }
}

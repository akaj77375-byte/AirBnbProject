package java20.service.impl;

import java20.dao.OwnerDao;
import java20.dao.daoImpl.OwnerDaoImpl;
import java20.entity.House;
import java20.entity.Owner;
import java20.service.OwnerService;

import java.util.List;

public class OwnerServiceImpl implements OwnerService {
    OwnerDao ownerDao=new OwnerDaoImpl();
    @Override
    public String saveOwner(Owner owner) {
        return "";
    }

    @Override
    public String saveOwnerWithHouse(Owner owner, House house) {
        return "";
    }

    @Override
    public String assignOwnerToAgency(Long ownerId, Long agencyId) {
        return "";
    }

    @Override
    public String deleteOwner(Long ownerId) {
        return "";
    }

    @Override
    public List<Owner> getOwnersByAgency(Long agencyId) {
        return List.of();
    }

    @Override
    public List<Object[]> getOwnerNamesAndAges() {
        return List.of();
    }
}

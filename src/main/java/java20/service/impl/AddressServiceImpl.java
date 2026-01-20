package java20.service.impl;

import java20.dao.AddressDao;
import java20.dao.daoImpl.AddressDaoImpl;
import java20.entity.Address;
import java20.entity.Agency;
import java20.service.AddressService;

import java.util.List;
import java.util.Map;

public class AddressServiceImpl implements AddressService {
    AddressDao addressDao=new AddressDaoImpl();
    @Override
    public List<Address> getAll() {
        return addressDao.getAll();
    }

    @Override
    public Address getById(Long id) {
        return addressDao.getById();
    }

    @Override
    public String update(Long id, Address newAddress) {
        return addressDao.update(id,newAddress);
    }

    @Override
    public Map<Address, List<Agency>> getAddressesWithAgencies() {
        return addressDao.getAddressesWithAgencies();
    }

    @Override
    public Long countAgenciesByCity(String city) {
        return addressDao.countAgenciesByCity(city);
    }

    @Override
    public Map<String, List<Agency>> groupByRegion() {
        return addressDao.groupByRegion();
    }
}

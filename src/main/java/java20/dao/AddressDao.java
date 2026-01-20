package java20.dao;

import java20.entity.Address;
import java20.entity.Agency;

import java.util.List;
import java.util.Map;

public interface AddressDao {
List<Address> getAll();
Address getById(Long id);
String update(Long id,Address newAddress);
Map<Address, List<Agency>> getAddressesWithAgencies() ;
Long countAgenciesByCity(String city);
Map<String, List<Agency>> groupByRegion();
}

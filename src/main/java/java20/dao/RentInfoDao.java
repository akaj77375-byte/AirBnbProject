package java20.dao;

import java20.entity.RentInfo;

import java.time.LocalDate;
import java.util.List;

public interface RentInfoDao {
    List<RentInfo> getRentInfosByCheckOutBetween(LocalDate start, LocalDate end);
    Long countRentedHousesByAgencyToday(Long agencyId) ;
}

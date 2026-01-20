package java20.service;

import java20.entity.RentInfo;

import java.time.LocalDate;
import java.util.List;

public interface RentInfoService {
    List<RentInfo> getRentInfosByCheckOutBetween(LocalDate start, LocalDate end);
    Long countRentedHousesByAgencyToday(Long agencyId) ;
}

package java20.service.impl;

import java20.dao.RentInfoDao;
import java20.dao.daoImpl.RentInfoDaoImpl;
import java20.entity.RentInfo;
import java20.service.RentInfoService;

import java.time.LocalDate;
import java.util.List;

public class RentInfoServiceImpl implements RentInfoService {
    RentInfoDao rentInfoDao=new RentInfoDaoImpl();
    @Override
    public List<RentInfo> getRentInfosByCheckOutBetween(LocalDate start, LocalDate end) {
        return List.of();
    }

    @Override
    public Long countRentedHousesByAgencyToday(Long agencyId) {
        return 0L;
    }
}

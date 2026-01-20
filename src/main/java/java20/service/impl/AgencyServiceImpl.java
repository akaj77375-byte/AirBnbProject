package java20.service.impl;

import java20.dao.AgencyDao;
import java20.dao.daoImpl.AgencyDaoImpl;
import java20.entity.Agency;
import java20.service.AgencyService;

import java.util.List;

public class AgencyServiceImpl implements AgencyService {
    AgencyDao agencyDao=new AgencyDaoImpl();
    @Override
    public String saveAgency(Agency agency) {
        return agencyDao.saveAgency(agency);
    }

    @Override
    public Agency getById(Long id) {
        return agencyDao.getById(id);
    }

    @Override
    public List<Agency> getAll() {
        return agencyDao.getAll();
    }

    @Override
    public String update(Long id, Agency newAgency) {
        return agencyDao.update(id,newAgency);
    }

    @Override
    public String delete(Long id) {
        return agencyDao.delete(id);
    }
}

package java20.dao.daoImpl;

import jakarta.persistence.EntityManager;
import java20.config.HibernateConfig;
import java20.dao.RentInfoDao;
import java20.entity.RentInfo;

import java.time.LocalDate;
import java.util.List;

public class RentInfoDaoImpl implements RentInfoDao {
    @Override
    public List<RentInfo> getRentInfosByCheckOutBetween(LocalDate start, LocalDate end) {
        EntityManager em = HibernateConfig.getEntityManagerFactory().createEntityManager();

        List<RentInfo> result = em.createQuery(
                        "select r from RentInfo r " +
                                "where r.checkOut between :start and :end",
                        RentInfo.class
                )
                .setParameter("start", start)
                .setParameter("end", end)
                .getResultList();

        em.close();
        return result;
    }


    @Override
    public Long countRentedHousesByAgencyToday(Long agencyId) {
        EntityManager em = HibernateConfig.getEntityManagerFactory().createEntityManager();

        LocalDate today = LocalDate.now();

        Long count = em.createQuery(
                        "select count(r) from RentInfo r " +
                                "where r.agency.id = :agencyId " +
                                "and :today between r.checkin and r.checkOut",
                        Long.class
                )
                .setParameter("agencyId", agencyId)
                .setParameter("today", today)
                .getSingleResult();

        em.close();
        return count;
    }
}

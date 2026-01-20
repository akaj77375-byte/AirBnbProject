package java20.service;

import java20.entity.Agency;

import java.util.List;

public interface AgencyService {
    String saveAgency(Agency agency);
    Agency getById(Long id);
    List<Agency> getAll();
    String update(Long id,Agency newAgency);
    String delete(Long id);
}

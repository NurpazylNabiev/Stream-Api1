package service.impl;

import dao.PhoneDaoService;
import dao.daoImpl.PhoneDaoImpl;
import models.Phone;
import service.PhoneService;

import java.util.List;

public class PhoneServiceImpl implements PhoneService {
    PhoneDaoService phoneDaoService = new PhoneDaoImpl();

    @Override
    public String addPhone(Phone phone) {
        return phoneDaoService.addPhone(phone);
    }

    @Override
    public Phone getPhoneById(Long phoneId) {
        return phoneDaoService.getPhoneById(phoneId);
    }

    @Override
    public Phone updatePhoneNameById(Long phoneId, String newName) {
        return phoneDaoService.updatePhoneNameById(phoneId, newName);
    }

    @Override
    public List<Phone> getAllPhones() {
        return phoneDaoService.getAllPhones();
    }

    @Override
    public List<Phone> getAllPhonesByBrand(String brand) {
        return phoneDaoService.getAllPhonesByBrand(brand);
    }

    @Override
    public void deletePhoneById(Long phoneId) {
        phoneDaoService.deletePhoneById(phoneId);
    }
}

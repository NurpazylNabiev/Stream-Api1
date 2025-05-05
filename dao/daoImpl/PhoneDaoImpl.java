package dao.daoImpl;

import dao.PhoneDaoService;
import db.DataBase;
import models.Phone;

import java.util.List;

public class PhoneDaoImpl implements PhoneDaoService {
    @Override
    public String addPhone(Phone phone) {
        DataBase.phones.add(phone);
        return "Success";
    }

    @Override
    public Phone getPhoneById(Long phoneId) {
        return DataBase.phones.stream()
                .filter(phone -> phone.getId().equals(phoneId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException(phoneId + " not found!"));
    }

    @Override
    public Phone updatePhoneNameById(Long phoneId, String newName) {
        Phone updatedPhone = DataBase.phones.stream().filter(phone -> phone.getId().equals(phoneId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException(phoneId + " not found!"));
        updatedPhone.setName(newName);
        return updatedPhone;
    }

    @Override
    public List<Phone> getAllPhones() {
        return DataBase.phones.stream().toList();
    }

    @Override
    public List<Phone> getAllPhonesByBrand(String brand) {
        return DataBase.phones.stream().filter(phone -> phone.getBrand().equalsIgnoreCase(brand)).toList();
    }

    @Override
    public void deletePhoneById(Long phoneId) {
        DataBase.phones.removeIf((phone) -> phone.getId().equals(phoneId));
        System.out.println("Deleted");
    }
}

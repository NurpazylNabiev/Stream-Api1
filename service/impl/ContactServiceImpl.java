package service.impl;

import dao.ContactDaoService;
import dao.daoImpl.ContactDaoImpl;
import models.Contact;
import service.ContactService;

import java.util.List;

public class ContactServiceImpl implements ContactService {
    ContactDaoService contactDaoService = new ContactDaoImpl();

    @Override
    public String addContactToPhone(Long phoneId, Contact contact) {
        return contactDaoService.addContactToPhone(phoneId, contact);
    }

    @Override
    public Contact findContactByName(Long phoneId, String contactName) {
        return contactDaoService.findContactByName(phoneId, contactName);
    }

    @Override
    public Contact findContactByPhoneNumber(Long phoneId, String phoneNumber) {
        return contactDaoService.findContactByPhoneNumber(phoneId, phoneNumber);
    }

    @Override
    public List<Contact> sortContactsByName(Long phoneId) {
        return contactDaoService.sortContactsByName(phoneId);
    }

    @Override
    public void deleteContactByNameFromPhone(Long phoneId, String contactName) {
        contactDaoService.deleteContactByNameFromPhone(phoneId, contactName);
    }
}

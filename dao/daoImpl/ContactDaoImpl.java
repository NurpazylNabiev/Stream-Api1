package dao.daoImpl;

import dao.ContactDaoService;
import db.DataBase;
import models.Contact;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class ContactDaoImpl implements ContactDaoService {
    @Override
    public String addContactToPhone(Long phoneId, Contact contact) {
        DataBase.phones.stream()
                .filter(p -> p.getId().equals(phoneId))
                .findFirst()
                .ifPresent(p1 -> {
                    if (p1.getContacts() == null)
                        p1.setContacts(new LinkedList<>());
                    List<Contact> contacts = p1.getContacts();
                    contacts.add(contact);
                    p1.setContacts(contacts);
                });
        return "Success";
    }

    @Override
    public Contact findContactByName(Long phoneId, String contactName) {
        return DataBase.phones.stream()
                .filter(p -> p.getId().equals(phoneId))
                .flatMap(c -> c.getContacts().stream())
                .filter(contact -> contact.getName().equalsIgnoreCase(contactName))
                .findFirst()
                .orElse(null);

    }

    @Override
    public Contact findContactByPhoneNumber(Long phoneId, String phoneNumber) {
        return DataBase.phones.stream()
                .filter(p -> p.getId().equals(phoneId))
                .flatMap(c -> c.getContacts().stream())
                .filter(contact -> contact.getPhoneNumber().equals(phoneNumber))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Contact> sortContactsByName(Long phoneId) {
        return DataBase.phones.stream()
                .filter(p -> p.getId().equals(phoneId))
                .flatMap(c -> c.getContacts().stream())
                .sorted(Comparator.comparing(Contact::getName))
                .toList();
    }

    @Override
    public void deleteContactByNameFromPhone(Long phoneId, String contactName) {
        DataBase.phones.stream()
                .filter(p -> p.getId().equals(phoneId))
                .forEach(c -> c.getContacts().removeIf(contact -> contact.getName().equals(contactName)));
        System.out.println("Deleted");
    }
}

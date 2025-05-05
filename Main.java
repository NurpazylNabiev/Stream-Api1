import db.GenerateId;
import models.Contact;
import models.Phone;
import service.ContactService;
import service.PhoneService;
import service.impl.ContactServiceImpl;
import service.impl.PhoneServiceImpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PhoneService phoneService = new PhoneServiceImpl();
        ContactService contactService = new ContactServiceImpl();

        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("""
                     ---Phone---                                                      ---Contact---
                    1 - String addPhone(Phone phone);                               7 - String addContactToPhone(int phoneId, Contact contact);
                    2 - Phone getPhoneById(int phoneId);                            8 - Contact findContactByName(int phoneId, String contactName);
                    3 - Phone updatePhoneNameById(int phoneId, String newName);     9 - Contact findContactByPhoneNumber(int phoneId, String phoneNumber);
                    4 - List<Phone> getAllPhones();                                 10 - List<Contact>sortContactsByName(int phoneId);
                    5 - List<Phone> getAllPhonesByBrand(String brand);              11 - void deleteContactByNameFromPhone(int phoneId, String contactName);
                    6 - void deletePhoneById(int phoneId);
                    """);
            try {
                switch (scanner.nextInt()){
                    case 1:
                        System.out.print("Enter name: ");
                        String scanName = scanner.next();

                        System.out.print("Enter brand: ");
                        String scanBrand = scanner.next();

                        System.out.println(phoneService.addPhone(new Phone(GenerateId.generateId(), scanName, scanBrand)));
                        break;
                    case 2:
                        System.out.print("Enter phone id: ");
                        Long scanPhoneId = scanner.nextLong();

                        System.out.println(phoneService.getPhoneById(scanPhoneId));
                        break;
                    case 3:
                        System.out.print("Enter phone id to update: ");
                        Long scanUpdatePhoneId = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("Enter new phone name: ");
                        String scanUpdatePhoneName = scanner.nextLine();

                        System.out.println(phoneService.updatePhoneNameById(scanUpdatePhoneId, scanUpdatePhoneName));
                        break;
                    case 4:
                        System.out.println(phoneService.getAllPhones());
                        break;
                    case 5:
                        System.out.print("Enter phone brand: ");
                        String scanGetPhoneByBrand = scanner.next();

                        System.out.println(phoneService.getAllPhonesByBrand(scanGetPhoneByBrand));
                        break;
                    case 6:
                        System.out.print("Enter phone id to delete: ");
                        Long scanDeletePhoneId = scanner.nextLong();

                        phoneService.deletePhoneById(scanDeletePhoneId);
                        break;
                    case 7:
                        System.out.print("Enter phone id: ");
                        Long scanAssignPhoneId = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("Enter contact name: ");
                        String scanContactName = scanner.next();

                        System.out.print("Enter phone number: ");
                        String scanPhoneNumber = scanner.next();

                        System.out.println(contactService.addContactToPhone(scanAssignPhoneId, new Contact(scanContactName, scanPhoneNumber)));
                        break;
                    case 8:
                        System.out.print("Enter phone id: ");
                        Long scanFindPhoneId = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("Enter contact name: ");
                        String scanFindContactName = scanner.next();

                        System.out.println(contactService.findContactByName(scanFindPhoneId, scanFindContactName));
                        break;
                    case 9:
                        System.out.print("Enter phone id: ");
                        Long scanFindPhoneId1 = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("Enter phone number: ");
                        String scanFindPhoneNum = scanner.next();

                        System.out.println(contactService.findContactByPhoneNumber(scanFindPhoneId1, scanFindPhoneNum));
                        break;
                    case 10:
                        System.out.print("Enter phone id: ");
                        Long scanSortPhoneId = scanner.nextLong();
                        scanner.nextLine();

                        System.out.println(contactService.sortContactsByName(scanSortPhoneId));
                        break;
                    case 11:
                        System.out.print("Enter phone id: ");
                        Long scanDeleteContactByPhoneId = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("Enter contact name: ");
                        String scanDeleteContactName = scanner.next();

                        contactService.deleteContactByNameFromPhone(scanDeleteContactByPhoneId, scanDeleteContactName);
                        break;
                    case 12:
                        System.out.println("program stop");
                        return;
                    default:
                        System.out.println("Chose the numbers 1-11!!!");
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
}
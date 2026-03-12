package org.example;

import java.time.LocalDate;
import java.util.List;


public class ContactService {
    ContactList contactList = new ContactList();

    public void addContactPerson(String name, String surname, String gender, String phoneNumber, String date){
        Person person = new Person(name,surname,gender,phoneNumber,date);
        contactList.addToContactsList(person);
    }


    public void addContactOrganization(String name,String surname,String phoneNumber){
        Organization contact = new Organization(name,surname,phoneNumber);
        contactList.addToContactsList(contact);
    }

    public void checkContactList(){
        List<Contact> contact = contactList.checkContactsList();

        int n = 1;

        for (Contact contact1 : contact){
            System.out.println(n + " " +contact1.toString());
            n++;
        }
    }

    public void removeFromContacts(int index){
        contactList.removeFromContactsList(index);
    }

    public int countContacts(){
        return contactList.countContacts();
    }

    public Contact getContactByIndex(int index){
        return contactList.getContactByIndex(index);
    }

    public void changeName(int index, String name){
        contactList.editNameFromContactList(index,name);
    }

    public void changeSurname(int index,String surname){
        contactList.editSurnameFromContactList(index,surname);
    }

    public void changePhoneNumber(int index,String phoneNumber){
        contactList.editPhoneNumberFromContactList(index,phoneNumber);
    }

    public void changeGender(int index,String gender){
        contactList.editGender(index,gender);
    }

    public void changeBirthOfDate(int index,String birth){
        contactList.editBirthOfDate(index,birth);
    }

    public void changeOrganizationName(int index,String orgName){
        contactList.editOrganizationName(index,orgName);
    }

    public void changeOrganizationAddress(int index,String address){
        contactList.editOrganizationAddress(index,address);
    }
}


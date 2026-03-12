package org.example;

import java.util.ArrayList;
import java.util.List;

public class ContactList {
    private List<Contact> contactList = new ArrayList<>();


    public void addToContactsList(Contact contact){
        contactList.add(contact);
    }

    public void removeFromContactsList(int index){
        contactList.remove(index - 1);
    }

    public int countContacts(){
        return contactList.size();
    }

    public void editNameFromContactList(int index,String name){
        int i = index - 1;
        Contact contact = contactList.get(i);
        Person p = (Person) contact;
        p.setName(name);

    }

    public void editSurnameFromContactList(int index, String surname){
        int i = index - 1;
        Contact contact = contactList.get(i);
        Person p = (Person) contact;
        p.setSurname(surname);
    }

    public void editPhoneNumberFromContactList(int index,String phoneNumber) {
        int i = index - 1;

        Contact contact = contactList.get(i);

        contact.setPhoneNumber(phoneNumber);
    }

    public void editGender(int index,String gender){
        int i = index - 1;
        Contact contact = contactList.get(i);
        Person p = (Person) contact;
        p.setGender(gender);
    }

    public void editBirthOfDate(int index,String birthOfDate){
        int i = index - 1;
        Contact contact = contactList.get(i);
        Person p = (Person) contact;
        p.setBirthOfDate(birthOfDate);
    }

    public List<Contact> checkContactsList(){
       return contactList;
    }

    public Contact getContactByIndex(int index){
        return contactList.get(index - 1);
    }

    public void editOrganizationName(int index,String orgName){
        int i = index - 1;
        Contact contact = contactList.get(i);
        Organization o = (Organization) contact;
        o.setOrganizationName(orgName);
    }

    public void editOrganizationAddress(int index,String address){
        int i = index - 1;
        Contact contact =contactList.get(i);
        Organization o = (Organization) contact;
        o.setAddress(address);
    }
}

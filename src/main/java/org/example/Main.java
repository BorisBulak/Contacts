package org.example;


import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu();
        ContactService contactService = new ContactService();
        boolean ready = true;



        while (ready){
            String whatTodo = menu.ActionInMenu(scanner);
            switch (whatTodo) {
                case "add" :
                    System.out.println("Enter the type (person, organization): ");
                    String type = scanner.nextLine();
                    switch (type){
                        case "person" :

                            try {
                                System.out.println("Enter name");
                                String name = scanner.nextLine();

                                System.out.println("Enter surname");
                                String surname = scanner.nextLine();

                                System.out.println("Enter gender");
                                String gender = scanner.nextLine();

                                System.out.println("Enter phoneNumber");
                                String phoneNumber = scanner.nextLine();

                                System.out.println("Enter birth of date r/m/d");
                                String date = scanner.nextLine();


                                contactService.addContactPerson(name,surname,gender,phoneNumber,date);

                                System.out.println("added");
                            } catch (Exception e) {
                                System.out.println(e.getMessage());
                                System.out.println("Try again");
                            }

                    break;
                        case "organization" :
                            System.out.println("Enter organization name");
                            String organizationName= scanner.nextLine();
                            System.out.println("Enter address");
                            String address = scanner.nextLine();

                            try {
                                System.out.println("Enter PhoneNumber");
                                String phoneNumber = scanner.nextLine();

                                contactService.addContactOrganization(organizationName,address,phoneNumber);
                                System.out.println("added");
                            }catch (IllegalArgumentException e){
                                System.out.println(e.getMessage());
                                System.out.println("Try again");
                            }
                            break;
                    }
                    break;
                case "list" :
                    contactService.checkContactList();
                    break;
                case "count" :
                    int numOfContacts = contactService.countContacts();
                    System.out.println("Num of contacts : " + numOfContacts);
                    break;
                case "search" :
                    boolean go = true;
                    while (go){
                        String wtd = menu.searchingMenu(scanner);

                        if (wtd.equals("back")){
                            break;
                        }

                        if (wtd.equals("again")){
                            contactService.checkContactList();
                            continue;
                        }

                        try {
                            int contact = Integer.parseInt(wtd);

                            if (contact < 1 || contact > contactService.countContacts()){
                                System.out.println("Bad number");
                                continue;
                            }


                            String contactM = menu.contactMenu(scanner);

                            if (contactM.equals("remove")){
                                contactService.removeFromContacts(contact);
                                System.out.println("Removed");
                            }

                            if (contactM.equals("Menu")){
                                break;
                            }



                            if (contactM.equals("edit")){

                                if (contactService.getContactByIndex(contact) instanceof Person){
                                    System.out.println("new name :");
                                    String newName = scanner.nextLine();
                                    System.out.println("new surname :");
                                    String newSurname = scanner.nextLine();
                                    System.out.println("new gender");
                                    String newGender= scanner.nextLine();
                                    System.out.println("new phoneNumber");
                                    String newPhoneNumber = scanner.nextLine();
                                    System.out.println("Enter new birth of date r/m/d");
                                    String newBirth= scanner.nextLine();
                                    contactService.changeName(contact,newName);
                                    contactService.changeSurname(contact,newSurname);
                                    contactService.changeGender(contact,newGender);
                                    contactService.changePhoneNumber(contact,newPhoneNumber);
                                    contactService.changeBirthOfDate(contact,newBirth);
                                    System.out.println("Changed");
                                }else {
                                    System.out.println("new organization name :");
                                    String newOrganizationName = scanner.nextLine();
                                    System.out.println("new address :");
                                    String newAddress = scanner.nextLine();
                                    System.out.println("new phoneNumber :");
                                    String newPhone = scanner.nextLine();
                                    contactService.changeOrganizationName(contact,newOrganizationName);
                                    contactService.changeOrganizationAddress(contact,newAddress);
                                    contactService.changePhoneNumber(contact,newPhone);
                                    System.out.println("Changed");
                                }

                            }

                        }catch (NumberFormatException e){
                            System.out.println("It need to be number, try again");
                        }
                    }
                    break;
                case "exit":
                    ready = false;
                    break;
            }
        }
    }
}
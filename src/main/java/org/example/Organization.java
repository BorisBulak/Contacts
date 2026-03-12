package org.example;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Organization extends Contact {
    String organizationName;
    String address;

    public Organization(String organizationName, String address,String PhoneNumber){
        super(PhoneNumber);
        setOrganizationName(organizationName);
        this.address = address;
    }

    @Override
    public String getName(){
        return organizationName;
    }

    @Override
    public boolean isValidName(String name){
        Pattern pattern = Pattern.compile("[a-zA-Z]{4,12}");

        Matcher matcher = pattern.matcher(name);

        return matcher.matches();
    }


    public void setOrganizationName(String organizationName) {
        if (isValidName(organizationName)){
            this.organizationName = organizationName;
        }else {
            throw new IllegalArgumentException("Bad name");
        }
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String toString(){
        return organizationName + " " + address + " " + getPhoneNumber();
    }
}

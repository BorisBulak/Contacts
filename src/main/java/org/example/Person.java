package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Person extends Contact {
    private String name;
    private String surname;
    private LocalDate birthOfDate;
    private String gender;


    public Person(String name,String surname,String gender,String phoneNumber,String birthOfDate){
        super(phoneNumber);
        setName(name);
        setSurname(surname);
        setGender(gender);

        setBirthOfDate(birthOfDate);
    }


    public void setName(String name) {


        if (isValidName(name)){
            this.name=name;
        }else {
            throw new IllegalArgumentException("Invalid name");
        }
    }


    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        if (isValidSurname(surname)){
            this.surname = surname;
        }else {
            throw new IllegalArgumentException("Bad surname");
        }
    }

    public LocalDate getBirthOfDate() {
        return birthOfDate;
    }

    public void setBirthOfDate(String birthOfDate) {
        DateTimeFormatter FORMATTER =DateTimeFormatter.ofPattern("yyyy-MM-dd");

        try {
            this.birthOfDate = LocalDate.parse(birthOfDate, FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Bad date format. Use yyyy-MM-dd");
        }
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        if (isValidGender(gender)){
            this.gender = gender;
        }else {
            throw new IllegalArgumentException("Bad gender");
        }
    }

    public String toString(){
        return name + " " + surname + " " + getPhoneNumber() + " " + gender + " " + birthOfDate;
    }
    @Override
    public boolean isValidName(String name){
        Pattern pattern = Pattern.compile("[a-zA-Z]{4,12}");

        Matcher matcher = pattern.matcher(name);

        return matcher.matches();
    }

    public boolean isValidSurname(String surname){
        Pattern pattern = Pattern.compile("[a-zA-Z]{4,12}");

        Matcher matcher = pattern.matcher(surname);

        return matcher.matches();
    }

    public boolean isValidGender(String gender){
        Pattern pattern = Pattern.compile("^[MF]$");

        Matcher matcher = pattern.matcher(gender);

        return matcher.matches();
    }

}
